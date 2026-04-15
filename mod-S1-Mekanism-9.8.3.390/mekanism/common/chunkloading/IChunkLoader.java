// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.chunkloading;

import net.minecraft.util.math.ChunkPos;
import java.util.Set;
import mekanism.common.tile.component.TileComponentChunkLoader;

public interface IChunkLoader
{
    TileComponentChunkLoader getChunkLoader();
    
    Set<ChunkPos> getChunkSet();
}
