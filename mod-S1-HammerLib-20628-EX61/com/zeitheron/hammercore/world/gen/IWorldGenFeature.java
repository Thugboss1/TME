// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.gen;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface IWorldGenFeature<T extends IWorldGenFeature> extends IForgeRegistryEntry<T>
{
    int getMaxChances(final World p0, final ChunkPos p1, final Random p2);
    
    int getMinY(final World p0, final BlockPos p1, final Random p2);
    
    int getMaxY(final World p0, final BlockPos p1, final Random p2);
    
    void generate(final World p0, final BlockPos p1, final Random p2);
}
