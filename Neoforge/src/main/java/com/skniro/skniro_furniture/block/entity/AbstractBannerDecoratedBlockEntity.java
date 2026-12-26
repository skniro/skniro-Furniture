package com.skniro.skniro_furniture.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public abstract class AbstractBannerDecoratedBlockEntity extends BlockEntity {
    private static final Logger LOGGER = LogUtils.getLogger();
    private BannerPatternLayers patterns = BannerPatternLayers.EMPTY;
    @Nullable
    private Component customName;
    @Nullable
    private DyeColor baseColorOverride;

    protected AbstractBannerDecoratedBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    protected abstract DyeColor getDefaultColor();

    public BannerPatternLayers getPatterns() {
        return this.patterns;
    }

    public DyeColor getBaseColor() {
        return this.baseColorOverride != null ? this.baseColorOverride : this.getDefaultColor();
    }

    public boolean isDecorated() {
        return this.baseColorOverride != null || !this.patterns.equals(BannerPatternLayers.EMPTY);
    }

    public void setBaseColor(@Nullable DyeColor color) {
        this.baseColorOverride = color;
        this.markUpdated();
    }

    public void setPatterns(BannerPatternLayers patterns) {
        this.patterns = patterns;
        this.markUpdated();
    }

    public void setDecorations(@Nullable DyeColor color, BannerPatternLayers patterns) {
        this.baseColorOverride = color;
        this.patterns = patterns;
        this.markUpdated();
    }

    public void clearDecorations() {
        this.baseColorOverride = null;
        this.patterns = BannerPatternLayers.EMPTY;
        this.markUpdated();
    }

    public void copyDecorationFrom(AbstractBannerDecoratedBlockEntity other) {
        this.baseColorOverride = other.baseColorOverride;
        this.patterns = other.patterns;
        this.customName = other.customName;
        this.markUpdated();
    }

    public void markUpdated() {
        this.setChanged();
        this.refreshComponents();
        if (this.level != null && !this.level.isClientSide()) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
        }
    }

    private void refreshComponents() {
        DataComponentMap.Builder builder = DataComponentMap.builder();
        builder.addAll(this.components().filter(type ->
                type != DataComponents.BASE_COLOR
                        && type != DataComponents.BANNER_PATTERNS
                        && type != DataComponents.CUSTOM_NAME));
        if (this.baseColorOverride != null) {
            builder.set(DataComponents.BASE_COLOR, this.baseColorOverride);
        }
        if (!this.patterns.equals(BannerPatternLayers.EMPTY)) {
            builder.set(DataComponents.BANNER_PATTERNS, this.patterns);
        }
        if (this.customName != null) {
            builder.set(DataComponents.CUSTOM_NAME, this.customName);
        }
        this.setComponents(builder.build());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("CustomName", 8)) {
            this.customName = parseCustomNameSafe(tag.getString("CustomName"), registries);
        } else {
            this.customName = null;
        }
        if (tag.contains("patterns")) {
            BannerPatternLayers.CODEC.parse(registries.createSerializationContext(NbtOps.INSTANCE), tag.get("patterns"))
                    .resultOrPartial(err -> LOGGER.error("Failed to parse banner patterns: '{}'", err))
                    .ifPresentOrElse(p -> this.patterns = p, () -> this.patterns = BannerPatternLayers.EMPTY);
        } else {
            this.patterns = BannerPatternLayers.EMPTY;
        }
        if (tag.contains("base_color")) {
            DyeColor.CODEC.parse(NbtOps.INSTANCE, tag.get("base_color"))
                    .result()
                    .ifPresentOrElse(c -> this.baseColorOverride = c, () -> this.baseColorOverride = null);
        } else {
            this.baseColorOverride = null;
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!this.patterns.equals(BannerPatternLayers.EMPTY)) {
            tag.put("patterns", BannerPatternLayers.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), this.patterns).getOrThrow());
        }
        if (this.baseColorOverride != null) {
            tag.put("base_color", DyeColor.CODEC.encodeStart(NbtOps.INSTANCE, this.baseColorOverride).getOrThrow());
        }
        if (this.customName != null) {
            tag.putString("CustomName", Component.Serializer.toJson(this.customName, registries));
        }
    }

    @Override
    protected void applyImplicitComponents(BlockEntity.DataComponentInput getter) {
        super.applyImplicitComponents(getter);
        this.baseColorOverride = getter.get(DataComponents.BASE_COLOR);
        this.patterns = getter.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        this.customName = getter.get(DataComponents.CUSTOM_NAME);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        if (this.baseColorOverride != null) {
            builder.set(DataComponents.BASE_COLOR, this.baseColorOverride);
        }
        if (!this.patterns.equals(BannerPatternLayers.EMPTY)) {
            builder.set(DataComponents.BANNER_PATTERNS, this.patterns);
        }
        if (this.customName != null) {
            builder.set(DataComponents.CUSTOM_NAME, this.customName);
        }
    }

    @Override
    public void removeComponentsFromTag(CompoundTag tag) {
        super.removeComponentsFromTag(tag);
        tag.remove("base_color");
        tag.remove("patterns");
        tag.remove("CustomName");
    }
}
