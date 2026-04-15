// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.fml.common.IWorldGenerator;

public interface IWorldGeneratorCompat extends IWorldGenerator
{
    default void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        this.gen(random, chunkX, chunkZ, world, chunkGenerator, chunkProvider);
    }
    
    void gen(final Random p0, final int p1, final int p2, final World p3, final Object p4, final IChunkProvider p5);
}
