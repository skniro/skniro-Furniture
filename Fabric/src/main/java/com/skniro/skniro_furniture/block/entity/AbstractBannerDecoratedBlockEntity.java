package com.skniro.skniro_furniture.block.entity;

import com.mojang.datafixers.util.Pair;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BannerBlockEntity;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Base block entity for furniture blocks that store a player-applied banner decoration in NBT.
 */
public abstract class AbstractBannerDecoratedBlockEntity extends BlockEntity {
    public static final String BASE_KEY = "Base";
    public static final String PATTERNS_KEY = BannerBlockEntity.PATTERNS_KEY;
    public static final String CUSTOM_NAME_KEY = "CustomName";

    @Nullable
    private Text customName;
    @Nullable
    private DyeColor baseColor;
    @Nullable
    private NbtList patternListNbt;
    @Nullable
    private List<Pair<RegistryEntry<BannerPattern>, DyeColor>> cachedPatterns;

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

    public NbtList getPatternListNbt() {
        return this.patternListNbt != null ? this.patternListNbt.copy() : new NbtList();
    }

    public List<Pair<RegistryEntry<BannerPattern>, DyeColor>> getPatterns() {
        if (!this.hasDecoration()) {
            return List.of();
        }
        if (this.cachedPatterns == null) {
            this.cachedPatterns = BannerBlockEntity.getPatternsFromNbt(
                    this.getBaseColor(),
                    this.patternListNbt != null ? this.patternListNbt : new NbtList()
            );
        }
        return this.cachedPatterns;
    }

    public boolean hasDecoration() {
        return this.baseColor != null || this.patternListNbt != null;
    }

    public void setDecoration(@Nullable DyeColor baseColor, @Nullable NbtList patternListNbt) {
        this.baseColor = baseColor;
        this.patternListNbt = patternListNbt != null ? patternListNbt.copy() : (baseColor != null ? new NbtList() : null);
        this.cachedPatterns = null;
        this.syncChanges();
    }

    public void setDecoration(@Nullable DyeColor baseColor, @Nullable NbtList patternListNbt, @Nullable Text customName) {
        this.customName = customName;
        this.setDecoration(baseColor, patternListNbt);
    }

    @Nullable
    public Text getCustomName() {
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
        this.markDirty();
        if (this.world != null && !this.world.isClient) {
            BlockState state = this.getCachedState();
            this.world.updateListeners(this.pos, state, state, Block.NOTIFY_ALL);
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        if (this.baseColor != null) {
            nbt.putInt(BASE_KEY, this.baseColor.getId());
        }
        if (this.patternListNbt != null) {
            nbt.put(PATTERNS_KEY, this.patternListNbt.copy());
        }
        if (this.customName != null) {
            nbt.putString(CUSTOM_NAME_KEY, Text.Serializer.toJson(this.customName));
        }
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        this.cachedPatterns = null;
        if (nbt.contains(BASE_KEY, NbtElement.NUMBER_TYPE)) {
            this.baseColor = DyeColor.byId(nbt.getInt(BASE_KEY));
        } else {
            this.baseColor = null;
        }
        if (nbt.contains(PATTERNS_KEY, NbtElement.LIST_TYPE)) {
            this.patternListNbt = nbt.getList(PATTERNS_KEY, NbtElement.COMPOUND_TYPE).copy();
            if (this.baseColor == null) {
                this.baseColor = this.getFallbackBaseColor();
            }
        } else {
            this.patternListNbt = this.baseColor != null ? new NbtList() : null;
        }
        if (nbt.contains(CUSTOM_NAME_KEY, NbtElement.STRING_TYPE)) {
            this.customName = Text.Serializer.fromJson(nbt.getString(CUSTOM_NAME_KEY));
        } else {
            this.customName = null;
        }
    }

    @Nullable
    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt() {
        return this.createNbt();
    }
}
