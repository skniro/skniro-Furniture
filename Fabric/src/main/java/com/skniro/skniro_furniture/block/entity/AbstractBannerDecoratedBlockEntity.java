package com.skniro.skniro_furniture.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

/** Shared banner decoration state for furniture that can be recoloured and decorated with banner patterns. */
public abstract class AbstractBannerDecoratedBlockEntity extends BlockEntity {
    private static final Logger LOGGER = LogUtils.getLogger();
    private BannerPatternsComponent patterns = BannerPatternsComponent.DEFAULT;
    @Nullable
    private Text customName;
    @Nullable
    private DyeColor baseColorOverride;

    protected AbstractBannerDecoratedBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    protected abstract DyeColor getDefaultColor();

    public BannerPatternsComponent getPatterns() {
        return this.patterns;
    }

    public DyeColor getBaseColor() {
        return this.baseColorOverride != null ? this.baseColorOverride : this.getDefaultColor();
    }

    public boolean isDecorated() {
        return this.baseColorOverride != null || !this.patterns.equals(BannerPatternsComponent.DEFAULT);
    }

    public void setBaseColor(@Nullable DyeColor color) {
        this.baseColorOverride = color;
        this.markUpdated();
    }

    public void setPatterns(BannerPatternsComponent patterns) {
        this.patterns = patterns;
        this.markUpdated();
    }

    public void setDecorations(@Nullable DyeColor color, BannerPatternsComponent patterns) {
        this.baseColorOverride = color;
        this.patterns = patterns;
        this.markUpdated();
    }

    public void clearDecorations() {
        this.baseColorOverride = null;
        this.patterns = BannerPatternsComponent.DEFAULT;
        this.markUpdated();
    }

    public void copyDecorationFrom(AbstractBannerDecoratedBlockEntity other) {
        this.baseColorOverride = other.baseColorOverride;
        this.patterns = other.patterns;
        this.customName = other.customName;
        this.markUpdated();
    }

    public void markUpdated() {
        this.markDirty();
        this.refreshComponents();
        if (this.world != null && !this.world.isClient()) {
            this.world.updateListeners(this.pos, this.getCachedState(), this.getCachedState(), Block.NOTIFY_ALL);
        }
    }

    private void refreshComponents() {
        ComponentMap.Builder builder = ComponentMap.builder();
        builder.addAll(this.getComponents().filtered(type ->
                type != DataComponentTypes.BASE_COLOR
                        && type != DataComponentTypes.BANNER_PATTERNS
                        && type != DataComponentTypes.CUSTOM_NAME));
        if (this.baseColorOverride != null) {
            builder.add(DataComponentTypes.BASE_COLOR, this.baseColorOverride);
        }
        if (!this.patterns.equals(BannerPatternsComponent.DEFAULT)) {
            builder.add(DataComponentTypes.BANNER_PATTERNS, this.patterns);
        }
        if (this.customName != null) {
            builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
        }
        this.setComponents(builder.build());
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.readNbt(nbt, registries);
        if (nbt.contains("CustomName", NbtElement.STRING_TYPE)) {
            this.customName = tryParseCustomName(nbt.getString("CustomName"), registries);
        } else {
            this.customName = null;
        }
        if (nbt.contains("patterns")) {
            BannerPatternsComponent.CODEC.parse(registries.getOps(NbtOps.INSTANCE), nbt.get("patterns"))
                    .resultOrPartial(err -> LOGGER.error("Failed to parse banner patterns: '{}'", err))
                    .ifPresentOrElse(p -> this.patterns = p, () -> this.patterns = BannerPatternsComponent.DEFAULT);
        } else {
            this.patterns = BannerPatternsComponent.DEFAULT;
        }
        if (nbt.contains("base_color")) {
            DyeColor.CODEC.parse(NbtOps.INSTANCE, nbt.get("base_color"))
                    .result()
                    .ifPresentOrElse(c -> this.baseColorOverride = c, () -> this.baseColorOverride = null);
        } else {
            this.baseColorOverride = null;
        }
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
        return this.createNbt(registries);
    }

    @Override
    public BlockEntityUpdateS2CPacket toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.writeNbt(nbt, registries);
        if (!this.patterns.equals(BannerPatternsComponent.DEFAULT)) {
            nbt.put("patterns", BannerPatternsComponent.CODEC.encodeStart(registries.getOps(NbtOps.INSTANCE), this.patterns).getOrThrow());
        }
        if (this.baseColorOverride != null) {
            nbt.put("base_color", DyeColor.CODEC.encodeStart(NbtOps.INSTANCE, this.baseColorOverride).getOrThrow());
        }
        if (this.customName != null) {
            nbt.putString("CustomName", Text.Serialization.toJsonString(this.customName, registries));
        }
    }

    @Override
    protected void readComponents(BlockEntity.ComponentsAccess components) {
        super.readComponents(components);
        this.baseColorOverride = components.get(DataComponentTypes.BASE_COLOR);
        this.patterns = components.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT);
        this.customName = components.get(DataComponentTypes.CUSTOM_NAME);
    }

    @Override
    protected void addComponents(ComponentMap.Builder componentMapBuilder) {
        super.addComponents(componentMapBuilder);
        if (this.baseColorOverride != null) {
            componentMapBuilder.add(DataComponentTypes.BASE_COLOR, this.baseColorOverride);
        }
        if (!this.patterns.equals(BannerPatternsComponent.DEFAULT)) {
            componentMapBuilder.add(DataComponentTypes.BANNER_PATTERNS, this.patterns);
        }
        if (this.customName != null) {
            componentMapBuilder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
        }
    }

    @Override
    public void removeFromCopiedStackNbt(NbtCompound nbt) {
        super.removeFromCopiedStackNbt(nbt);
        nbt.remove("base_color");
        nbt.remove("patterns");
        nbt.remove("CustomName");
    }
}
