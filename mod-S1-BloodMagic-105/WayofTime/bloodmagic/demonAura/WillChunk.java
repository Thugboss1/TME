// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.demonAura;

import net.minecraft.world.chunk.Chunk;
import java.lang.ref.WeakReference;
import WayofTime.bloodmagic.soul.DemonWillHolder;

public class WillChunk
{
    PosXY loc;
    private short base;
    private DemonWillHolder currentWill;
    private WeakReference<Chunk> chunkRef;
    
    public WillChunk(final PosXY loc) {
        this.currentWill = new DemonWillHolder();
        this.loc = loc;
    }
    
    public WillChunk(final Chunk chunk, final short base, final DemonWillHolder currentWill) {
        this.currentWill = new DemonWillHolder();
        this.loc = new PosXY(chunk.field_76635_g, chunk.field_76647_h);
        this.chunkRef = new WeakReference<Chunk>(chunk);
        this.base = base;
        this.currentWill = currentWill;
    }
    
    public boolean isModified() {
        return this.chunkRef != null && this.chunkRef.get() != null && this.chunkRef.get().func_76601_a(false);
    }
    
    public PosXY getLoc() {
        return this.loc;
    }
    
    public void setLoc(final PosXY loc) {
        this.loc = loc;
    }
    
    public short getBase() {
        return this.base;
    }
    
    public void setBase(final short base) {
        this.base = base;
    }
    
    public DemonWillHolder getCurrentWill() {
        return this.currentWill;
    }
    
    public void setCurrentWill(final DemonWillHolder currentWill) {
        this.currentWill = currentWill;
    }
    
    public WeakReference<Chunk> getChunkRef() {
        return this.chunkRef;
    }
    
    public void setChunkRef(final WeakReference<Chunk> chunkRef) {
        this.chunkRef = chunkRef;
    }
}
