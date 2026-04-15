// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world;

import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.world.gen.IWorldGenFeature;
import com.zeitheron.hammercore.world.gen.WorldRetroGen;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.fml.common.IWorldGenerator;

public class WorldGenHammerCore implements IWorldGenerator
{
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        final ChunkPos cp = new ChunkPos(chunkX, chunkZ);
        final Chunk c = world.func_72964_e(chunkX, chunkZ);
        WorldRetroGen.generateChunk(c);
        for (final IWorldGenFeature feature : WorldGenRegistry.listFeatures()) {
            for (int i = 0; i < random.nextInt(feature.getMaxChances(world, cp, random)); ++i) {
                final int genX = random.nextInt(16) + chunkX * 16;
                final int genZ = random.nextInt(16) + chunkZ * 16;
                BlockPos pos = new BlockPos(genX, 0, genZ);
                final int minY = feature.getMinY(world, pos, random);
                final int yDelta = feature.getMaxY(world, pos, random) - minY;
                pos = new BlockPos(genX, random.nextInt(yDelta) + minY, genZ);
                feature.generate(world, pos, random);
            }
        }
    }
}
