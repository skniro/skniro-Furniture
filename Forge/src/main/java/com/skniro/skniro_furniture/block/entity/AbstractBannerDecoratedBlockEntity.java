package com.skniro.skniro_furniture.block.entity;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class AbstractBannerDecoratedBlockEntity extends BlockEntity {
    public static final String BASE_KEY = "Base";
    public static final String PATTERNS_KEY = BannerBlockEntity.TAG_PATTERNS;
    public static final String CUSTOM_NAME_KEY = "CustomName";

    @Nullable
    private Component customName;
    @Nullable
    private DyeColor baseColor;
    @Nullable
    private ListTag patternListNbt;
    @Nullable
    private List<Pair<Holder<BannerPattern>, DyeColor>> cachedPatterns;

    protected AbstractBannerDecoratedBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public DyeColor getFallbackBaseColor() {
        return DyeColor.WHITE;
    }

    public DyeColor getBaseColor() {
        return this.baseColor != null ? this.baseColor : this.getFallbackBaseColor();
    }

    @Nullable
    public DyeColor getStoredBaseColor() {
        return this.baseColor;
    }

    public ListTag getPatternListNbt() {
        return this.patternListNbt != null ? this.patternListNbt.copy() : new ListTag();
    }

    public List<Pair<Holder<BannerPattern>, DyeColor>> getPatterns() {
        if (!this.hasDecoration()) {
            return List.of();
        }
        if (this.cachedPatterns == null) {
            this.cachedPatterns = BannerBlockEntity.createPatterns(
                    this.getBaseColor(),
                    this.patternListNbt != null ? this.patternListNbt : new ListTag()
            );
        }
        return this.cachedPatterns;
    }

    public boolean hasDecoration() {
        return this.baseColor != null || this.patternListNbt != null;
    }

    public void setDecoration(@Nullable DyeColor baseColor, @Nullable ListTag patternListNbt) {
        this.baseColor = baseColor;
        this.patternListNbt = patternListNbt != null ? patternListNbt.copy() : (baseColor != null ? new ListTag() : null);
        this.cachedPatterns = null;
        this.syncChanges();
    }

    public void setDecoration(@Nullable DyeColor baseColor, @Nullable ListTag patternListNbt, @Nullable Component customName) {
        this.customName = customName;
        this.setDecoration(baseColor, patternListNbt);
    }

    @Nullable
    public Component getCustomName() {
        return this.customName;
    }

    public void copyDecorationFrom(AbstractBannerDecoratedBlockEntity other) {
        this.customName = other.customName;
        this.baseColor = other.baseColor;
        this.patternListNbt = other.patternListNbt != null ? other.patternListNbt.copy() : null;
        this.cachedPatterns = null;
        this.syncChanges();
    }

    private void syncChanges() {
        this.setChanged();
        if (this.level != null && !this.level.isClientSide) {
            BlockState state = this.getBlockState();
            this.level.sendBlockUpdated(this.worldPosition, state, state, Block.UPDATE_ALL);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if (this.baseColor != null) {
            nbt.putInt(BASE_KEY, this.baseColor.getId());
        }
        if (this.patternListNbt != null) {
            nbt.put(PATTERNS_KEY, this.patternListNbt.copy());
        }
        if (this.customName != null) {
            nbt.putString(CUSTOM_NAME_KEY, Component.Serializer.toJson(this.customName));
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.cachedPatterns = null;
        if (nbt.contains(BASE_KEY, Tag.TAG_ANY_NUMERIC)) {
            this.baseColor = DyeColor.byId(nbt.getInt(BASE_KEY));
        } else {
            this.baseColor = null;
        }
        if (nbt.contains(PATTERNS_KEY, Tag.TAG_LIST)) {
            this.patternListNbt = nbt.getList(PATTERNS_KEY, Tag.TAG_COMPOUND).copy();
            if (this.baseColor == null) {
                this.baseColor = this.getFallbackBaseColor();
            }
        } else {
            this.patternListNbt = this.baseColor != null ? new ListTag() : null;
        }
        if (nbt.contains(CUSTOM_NAME_KEY, Tag.TAG_STRING)) {
            this.customName = Component.Serializer.fromJson(nbt.getString(CUSTOM_NAME_KEY));
        } else {
            this.customName = null;
        }
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }
}
