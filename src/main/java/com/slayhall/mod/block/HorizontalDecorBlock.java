package com.slayhall.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

public class HorizontalDecorBlock extends HorizontalDirectionalBlock {
    private static final DustParticleOptions HEART_GLOW =
            new DustParticleOptions(new Vector3f(1.0F, 0.45F, 0.05F), 1.1F);

    private final VoxelShape shape;
    private final boolean emitSparks;

    public HorizontalDecorBlock(Properties properties, VoxelShape shape, boolean emitSparks) {
        super(properties);
        this.shape = shape;
        this.emitSparks = emitSparks;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shape;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (emitSparks && random.nextInt(3) == 0) {
            level.addParticle(HEART_GLOW,
                    pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 1.1D,
                    pos.getY() + 1.1D + random.nextDouble() * 0.9D,
                    pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 1.1D,
                    0.0D, 0.03D, 0.0D);
        }
    }
}
