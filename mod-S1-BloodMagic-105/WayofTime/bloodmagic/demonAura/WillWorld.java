// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.demonAura;

import java.util.concurrent.ConcurrentHashMap;

public class WillWorld
{
    int dim;
    ConcurrentHashMap<PosXY, WillChunk> willChunks;
    
    public WillWorld(final int dim) {
        this.willChunks = new ConcurrentHashMap<PosXY, WillChunk>();
        this.dim = dim;
    }
    
    public WillChunk getWillChunkAt(final int x, final int y) {
        return this.getWillChunkAt(new PosXY(x, y));
    }
    
    public WillChunk getWillChunkAt(final PosXY loc) {
        return this.willChunks.get(loc);
    }
    
    public ConcurrentHashMap<PosXY, WillChunk> getWillChunks() {
        return this.willChunks;
    }
    
    public void setWillChunks(final ConcurrentHashMap<PosXY, WillChunk> willChunks) {
        this.willChunks = willChunks;
    }
}
