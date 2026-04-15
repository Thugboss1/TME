// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.chunk;

import net.minecraft.world.World;
import java.util.ArrayList;
import com.zeitheron.hammercore.api.IProcess;

public enum ChunkLoaderHC implements ChunkPredicate.IChunkLoader, IProcess
{
    INSTANCE;
    
    private final ArrayList<ChunkPredicate.LoadableChunk> chunks;
    private final ArrayList<Long> chunkTimers;
    
    private ChunkLoaderHC() {
        this.chunks = new ArrayList<ChunkPredicate.LoadableChunk>();
        this.chunkTimers = new ArrayList<Long>();
    }
    
    public void registerChunkWithTimeout(final ChunkPredicate.LoadableChunk chunk, final long timer) {
        this.chunks.add(chunk);
        this.chunkTimers.add(timer);
    }
    
    @Override
    public void update() {
        for (int i = 0; i < this.chunks.size(); ++i) {
            long ticksLeft = this.chunkTimers.get(i);
            if (ticksLeft != -1L && ticksLeft > 0L) {
                --ticksLeft;
                this.chunkTimers.set(i, ticksLeft);
            }
            if (ticksLeft == 0L) {
                this.chunks.remove(i);
                this.chunkTimers.remove(i);
            }
        }
    }
    
    @Override
    public boolean isAlive() {
        this.chunks.clear();
        this.chunkTimers.clear();
        return true;
    }
    
    @Override
    public boolean shouldChunkBeLoaded(final World world, final int x, final int z) {
        return false;
    }
    
    @Override
    public ArrayList<ChunkPredicate.LoadableChunk> getForceLoadedChunks() {
        return this.chunks;
    }
}
