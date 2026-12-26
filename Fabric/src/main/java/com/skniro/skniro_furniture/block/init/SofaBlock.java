package com.skniro.skniro_furniture.block.init;

import com.mojang.serialization.MapCodec;
import com.skniro.skniro_furniture.entity.MapleEntityType;
import com.skniro.skniro_furniture.entity.furniture.SofaEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SofaBlock extends HorizontalFacingBlock {
    public static final BooleanProperty LEFT = BooleanProperty.of("left");
    public static final BooleanProperty RIGHT = BooleanProperty.of("right");

    public static final MapCodec<SofaBlock> CODEC = createCodec(SofaBlock::new);

    private static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);

    public SofaBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH).with(LEFT,false).with(RIGHT,false));
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    @Override
    public void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        super.neighborUpdate(state, world, pos, sourceBlock, sourcePos, notify);

        if (world.isClient()) return;

        Direction direction = state.get(FACING);
        boolean leftConnected = isLeftConnected(world, pos, direction);
        boolean rightConnected = isRightConnected(world, pos, direction);

        BlockState newState = state.with(LEFT, leftConnected).with(RIGHT, rightConnected);
        if (!newState.equals(state)) {
            world.setBlockState(pos, newState, Block.NOTIFY_LISTENERS);
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World level, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if(!level.isClient()) {
            Entity entity = null;
            List<SofaEntity> entities = level.getEntitiesByType(MapleEntityType.SOFA_ENTITY, new Box(pos), chair -> true);
            if(entities.isEmpty()) {
                entity = MapleEntityType.SOFA_ENTITY.spawn(((ServerWorld) level), pos, SpawnReason.TRIGGERED);
            } else {
                entity = entities.get(0);
            }
            player.startRiding(entity);
        }
        return ActionResult.SUCCESS;
    }


    @Override
    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.isOf(newState.getBlock())) {
            for (SofaEntity seat : world.getEntitiesByType(MapleEntityType.SOFA_ENTITY, new Box(pos), chair -> true)) {
                seat.removeAllPassengers();
                seat.discard();
            }
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }

    public static boolean isSofa(BlockState state) {
        return state.getBlock() instanceof SofaBlock;
    }

    @Override
    public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
        super.onPlaced(world, pos, state, placer, itemStack);
        neighborUpdate(state, world, pos, null, null, false);
    }

    private boolean isLeftConnected(World world, BlockPos pos, Direction facing) {
        BlockState neighborState = world.getBlockState(pos.offset(facing.rotateYCounterclockwise()));
        return neighborState.getBlock() == this && neighborState.get(FACING) == facing;
    }

    private boolean isRightConnected(World world, BlockPos pos, Direction facing) {
        BlockState neighborState = world.getBlockState(pos.offset(facing.rotateYClockwise()));
        return neighborState.getBlock() == this && neighborState.get(FACING) == facing;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        Direction facing = context.getHorizontalPlayerFacing().getOpposite();

        return this.getDefaultState().with(FACING, facing);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, LEFT, RIGHT);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
}
