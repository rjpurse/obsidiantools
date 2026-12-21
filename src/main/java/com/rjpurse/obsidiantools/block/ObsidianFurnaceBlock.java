package com.rjpurse.obsidiantools.block;

import com.rjpurse.obsidiantools.blockentity.ObsidianBlockEntities;
import com.rjpurse.obsidiantools.blockentity.ObsidianFurnaceBlockEntity;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ObsidianFurnaceBlock extends AbstractFurnaceBlock {
    public ObsidianFurnaceBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ObsidianFurnaceBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> blockEntityType
    ) {
        return level.isClientSide
                ? null
                : createTickerHelper(
                        blockEntityType,
                        ObsidianBlockEntities.OBSIDIAN_FURNACE.get(),
                        ObsidianFurnaceBlockEntity::serverTick
                );
    }

    @Override
    protected void openContainer(Level level, BlockPos pos, Player player) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof ObsidianFurnaceBlockEntity) {
            player.openMenu((MenuProvider) blockEntity);
            player.awardStat(Stats.INTERACT_WITH_FURNACE);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(LIT)) {
            double x = (double) pos.getX() + 0.5D;
            double y = (double) pos.getY();
            double z = (double) pos.getZ() + 0.5D;
            if (random.nextDouble() < 0.1D) {
                level.playLocalSound(
                        x, y, z,
                        SoundEvents.FURNACE_FIRE_CRACKLE,
                        SoundSource.BLOCKS,
                        1.0F, 1.0F, false
                );
            }

            Direction facing = state.getValue(FACING);
            Direction.Axis axis = facing.getAxis();
            double offset = 0.52D;
            double spread = random.nextDouble() * 0.6D - 0.3D;
            double px = axis == Direction.Axis.X ? (double) facing.getStepX() * offset : spread;
            double py = random.nextDouble() * 6.0D / 16.0D;
            double pz = axis == Direction.Axis.Z ? (double) facing.getStepZ() * offset : spread;
            level.addParticle(ParticleTypes.SMOKE, x + px, y + py, z + pz, 0.0D, 0.0D, 0.0D);
            level.addParticle(ParticleTypes.FLAME, x + px, y + py, z + pz, 0.0D, 0.0D, 0.0D);
        }
    }
}
