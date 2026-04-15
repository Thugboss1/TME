// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.chunk;

import java.io.Serializable;
import java.util.Collection;
import net.minecraft.world.World;
import java.util.ArrayList;

public class ChunkPredicate
{
    public final ChunkPredicate parent;
    public final IChunkLoader loader;
    public final ArrayList<LoadableChunk> chunks;
    
    public ChunkPredicate(final ChunkPredicate parent, final IChunkLoader loader) {
        this.chunks = new ArrayList<LoadableChunk>();
        this.parent = parent;
        this.loader = loader;
    }
    
    public final boolean isKeptLoaded(final World world, final int x, final int z) {
        return this.loader.shouldChunkBeLoaded(world, x, z) || (this.parent != null && this.parent.isKeptLoaded(world, x, z));
    }
    
    public final ArrayList<LoadableChunk> getAllForcedChunks() {
        this.chunks.clear();
        this.chunks.addAll(this.loader.getForceLoadedChunks());
        if (this.parent != null) {
            this.chunks.addAll(this.parent.getAllForcedChunks());
        }
        return this.chunks;
    }
    
    public interface IChunkLoader
    {
        default boolean shouldChunkBeLoaded(final World world, final int x, final int z) {
            return false;
        }
        
        ArrayList<LoadableChunk> getForceLoadedChunks();
    }
    
    public static final class LoadableChunk implements Serializable
    {
        public final int dim;
        public final int x;
        public final int z;
        
        public LoadableChunk(final int dim, final int x, final int z) {
            this.dim = dim;
            this.x = x;
            this.z = z;
        }
        
        @Override
        public int hashCode() {
            return (this.x + this.z * 31) * 31 + this.dim;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof LoadableChunk)) {
                return false;
            }
            final LoadableChunk b = (LoadableChunk)obj;
            return b.dim == this.dim && b.x == this.x && b.z == this.z;
        }
    }
}
