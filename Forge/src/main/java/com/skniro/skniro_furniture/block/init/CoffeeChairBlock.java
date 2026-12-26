package com.skniro.skniro_furniture.block.init;

import com.skniro.skniro_furniture.block.entity.CoffeeChairBlockEntity;
import com.skniro.skniro_furniture.entity.MapleEntityType;
import com.skniro.skniro_furniture.entity.furniture.ChairEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class CoffeeChairBlock extends HorizontalDirectionalBlock implements EntityBlock, BannerDecoratedBlock {
    private static final VoxelShape SHAPE = Block.box(2.0, 0.0, 2.0, 14.0, 8.0, 14.0);
    private static final DyeColor[] COLORS_LONGEST_FIRST = Arrays.stream(DyeColor.values())
            .sorted((a, b) -> Integer.compare(b.getName().length(), a.getName().length()))
            .toArray(DyeColor[]::new);

    @Nullable
    private DyeColor cachedColor;

    public CoffeeChairBlock(Properties settings) {
        super(settings);
    }

    public DyeColor getColor() {
        if (this.cachedColor == null) {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(this);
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
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CoffeeChairBlockEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (BannerDecorationHelper.onUseWithBanner(stack, level, pos, state, player).consumesAction()) {
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (player.isShiftKeyDown()
                && BannerDecorationHelper.clearIfDecorated(level, pos, this.getDecorationPositions(level, pos, state))) {
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (!level.isClientSide()) {
            Entity entity;
            List<ChairEntity> entities = level.getEntities(MapleEntityType.CHAIR_ENTITY.get(), new AABB(pos), chair -> true);
            if (entities.isEmpty()) {
                entity = MapleEntityType.CHAIR_ENTITY.get().spawn(((ServerLevel) level), pos, MobSpawnType.TRIGGERED);
            } else {
                entity = entities.get(0);
            }
            player.startRiding(entity);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock())) {
            for (ChairEntity seat : world.getEntities(MapleEntityType.CHAIR_ENTITY.get(), new AABB(pos), chair -> true)) {
                seat.ejectPassengers();
                seat.discard();
            }
        }
        super.onRemove(state, world, pos, newState, moved);
    }

    @Override
    public List<BlockPos> getDecorationPositions(Level world, BlockPos pos, BlockState state) {
        return List.of(pos);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
