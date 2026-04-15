// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import java.util.Collections;
import net.minecraft.world.biome.Biome;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;

public class ChunkGeneratorFake implements IChunkGenerator
{
    public final World world;
    
    public ChunkGeneratorFake(final World world) {
        this.world = world;
    }
    
    public Chunk func_185932_a(final int x, final int z) {
        return new Chunk(this.world, x, z);
    }
    
    public void func_185931_b(final int x, final int z) {
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        return Collections.emptyList();
    }
    
    public BlockPos func_180513_a(final World worldIn, final String structureName, final BlockPos position, final boolean findUnexplored) {
        return position;
    }
    
    public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
    }
    
    public boolean func_193414_a(final World worldIn, final String structureName, final BlockPos pos) {
        return false;
    }
}
