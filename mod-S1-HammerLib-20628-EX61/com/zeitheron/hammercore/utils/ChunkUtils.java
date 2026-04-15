// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;

public class ChunkUtils
{
    public static BlockPos getChunkPos(final int chunkX, final int chunkZ, final int offX, final int offY, final int offZ) {
        return new BlockPos(chunkX * 16 + offX, offY, chunkZ * 16 + offZ);
    }
    
    public static BlockPos getChunkPos(final Chunk c, final BlockPos off) {
        return getChunkPos(c.field_76635_g, c.field_76647_h, off.func_177958_n(), off.func_177956_o(), off.func_177952_p());
    }
}
