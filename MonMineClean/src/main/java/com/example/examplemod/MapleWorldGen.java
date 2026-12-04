package com.example.examplemod;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;
import java.util.Random;

public class MapleWorldGen implements IWorldGenerator {

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.getDimension() == 0 && random.nextInt(4) == 0) { // В обычном мире (шанс 25% на чанк)
            int x = chunkX * 16 + random.nextInt(16);
            int z = chunkZ * 16 + random.nextInt(16);
            int y = world.getHeight(x, z);
            BlockPos pos = new BlockPos(x, y, z);

            if (world.getBlockState(pos.down()).getBlock() == Blocks.GRASS) {
                spawnMapleTree(world, pos, random);
            }
        }
    }

    public static void spawnMapleTree(World world, BlockPos pos, Random rand) {
        int height = 4 + rand.nextInt(3); // Высота ствола 4-6 блоков
        IBlockState log = ModContent.MAPLE_LOG.getDefaultState();
        IBlockState leaves = ModContent.MAPLE_LEAVES.getDefaultState();

        // Ставим ствол
        for (int i = 0; i < height; i++) {
            world.setBlockState(pos.up(i), log, 2);
        }

        // Ставим пышную осеннюю крону
        for (int dy = height - 2; dy <= height + 1; dy++) {
            int radius = (dy == height + 1) ? 1 : 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius && Math.abs(dz) == radius && rand.nextBoolean()) continue;
                    BlockPos leafPos = pos.add(dx, dy, dz);
                    if (world.isAirBlock(leafPos)) {
                        world.setBlockState(leafPos, leaves, 2);
                    }
                }
            }
        }
    }
}
