package com.skniro.skniro_furniture.block.renderer.state;

import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MirrorBlockEntityRendererState extends BlockEntityRenderState {
    public Direction facing = Direction.NORTH;
    public Vec3 cameraPos = Vec3.ZERO;
    public boolean shouldRenderReflection = false;
    public float tickProgress = 1.0F;
    @Nullable
    public Identifier renderedTextureId = null;
    public final List<ReflectedEntity> reflectedEntities = new ArrayList<>();
    public final List<MovingBlockRenderState> reflectedBlocks = new ArrayList<>();
    public final List<ReflectedBlockEntity> reflectedBlockEntities = new ArrayList<>();

    public record ReflectedEntity(Vec3 position, EntityRenderState renderState) {
    }

    public record ReflectedBlockEntity(BlockPos pos, BlockEntityRenderState renderState) {
    }
}
