package com.slayhall.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

public class CeilingSpotlightBlock extends Block {
    public static final IntegerProperty COLOR = IntegerProperty.create("color", 0, 2);
    private static final VoxelShape SHAPE = Block.box(4.0D, 7.0D, 4.0D, 12.0D, 16.0D, 12.0D);

    private static final DustParticleOptions BEAM_WHITE =
            new DustParticleOptions(new Vector3f(0.95F, 0.97F, 1.0F), 1.4F);
    private static final DustParticleOptions BEAM_ORANGE =
            new DustParticleOptions(new Vector3f(1.0F, 0.52F, 0.08F), 1.4F);
    private static final DustParticleOptions BEAM_RED =
            new DustParticleOptions(new Vector3f(1.0F, 0.16F, 0.12F), 1.4F);

    public CeilingSpotlightBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(COLOR, 1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(COLOR);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            int next = (state.getValue(COLOR) + 1) % 3;
            level.setBlock(pos, state.setValue(COLOR, next), 3);
            level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.7F, 1.2F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        int c = state.getValue(COLOR);
        DustParticleOptions dust = (c == 0) ? BEAM_WHITE : (c == 1 ? BEAM_ORANGE : BEAM_RED);

        double cx = pos.getX() + 0.5D;
        double cz = pos.getZ() + 0.5D;
        // Downward stage light cone
        for (int i = 1; i <= 10; i++) {
            double spread = i * 0.09D;
            double px = cx + (random.nextDouble() - 0.5D) * spread;
            double py = pos.getY() + 0.4D - i * 0.75D;
            double pz = cz + (random.nextDouble() - 0.5D) * spread;
            level.addParticle(dust, px, py, pz, 0.0D, -0.02D, 0.0D);
        }
    }
}
