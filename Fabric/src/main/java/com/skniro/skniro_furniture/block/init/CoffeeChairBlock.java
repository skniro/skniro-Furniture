package com.skniro.skniro_furniture.block.init;

import com.mojang.serialization.MapCodec;
import com.skniro.skniro_furniture.block.entity.CoffeeChairBlockEntity;
import com.skniro.skniro_furniture.entity.MapleEntityType;
import com.skniro.skniro_furniture.entity.furniture.ChairEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class CoffeeChairBlock extends HorizontalFacingBlock implements BlockEntityProvider, BannerDecoratedBlock {
    private static final VoxelShape SHAPE = Block.createCuboidShape(2.0, 0.0, 2.0, 14.0, 8.0, 14.0);
    public static final MapCodec<CoffeeChairBlock> CODEC = createCodec(CoffeeChairBlock::new);
    private static final DyeColor[] COLORS_LONGEST_FIRST = Arrays.stream(DyeColor.values())
            .sorted((a, b) -> Integer.compare(b.getName().length(), a.getName().length()))
            .toArray(DyeColor[]::new);

    @Nullable
    private DyeColor cachedColor;

    public CoffeeChairBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    public DyeColor getColor() {
        if (this.cachedColor == null) {
            Identifier id = Registries.BLOCK.getId(this);
            String path = id.getPath();
            DyeColor resolved = DyeColor.WHITE;
            for (DyeColor candidate : COLORS_LONGEST_FIRST) {
                if (path.endsWith("_coffee_chair_" + candidate.getName())) {
                    resolved = candidate;
                    break;
                }
            }
            this.cachedColor = resolved;
        }
        return this.cachedColor;
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new CoffeeChairBlockEntity(pos, state);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemActionResult result = BannerDecorationHelper.onUseWithItem(stack, world, pos, state, player, hand);
        return result != ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
                ? result
                : super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }

    @Override
    protected ActionResult onUse(BlockState state, World level, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (player.shouldCancelInteraction()
                && BannerDecorationHelper.clearIfDecorated(level, pos, this.getDecorationPositions(level, pos, state))) {
            return ActionResult.SUCCESS;
        }
        if (!level.isClient()) {
            Entity entity;
            List<ChairEntity> entities = level.getEntitiesByType(MapleEntityType.CHAIR_ENTITY, new Box(pos), chair -> true);
            if (entities.isEmpty()) {
                entity = MapleEntityType.CHAIR_ENTITY.spawn(((ServerWorld) level), pos, SpawnReason.TRIGGERED);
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
            for (ChairEntity seat : world.getEntitiesByType(MapleEntityType.CHAIR_ENTITY, new Box(pos), chair -> true)) {
                seat.removeAllPassengers();
                seat.discard();
            }
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }

    @Override
    public List<BlockPos> getDecorationPositions(World world, BlockPos pos, BlockState state) {
        return List.of(pos);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
