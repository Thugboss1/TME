// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile;

import com.zeitheron.hammercore.net.props.NetPropertyAbstract;
import com.zeitheron.hammercore.cfg.tickslip.TickSlipConfig;
import java.util.Random;
import net.minecraft.util.ITickable;

public abstract class TileSyncableTickable extends TileSyncable implements ITickable
{
    public int changes;
    public int ticksExisted;
    protected boolean positionedRandom;
    
    public TileSyncableTickable() {
        this.changes = 0;
        this.ticksExisted = 0;
        this.positionedRandom = false;
        this.rand = null;
    }
    
    @Override
    public Random getRNG() {
        if (this.rand == null) {
            this.rand = new Random((this.positionedRandom && this.field_145850_b != null && this.field_174879_c != null) ? (this.field_145850_b.func_72905_C() + this.field_174879_c.func_177986_g() + this.field_145850_b.field_73011_w.getDimension() * 3L - this.getClass().getName().hashCode()) : this.field_145850_b.field_73012_v.nextLong());
        }
        return this.rand;
    }
    
    public final void func_73660_a() {
        this.getLocation();
        if (this.rand == null) {
            this.rand = new Random(this.positionedRandom ? (this.field_145850_b.func_72905_C() + this.field_174879_c.func_177986_g() + this.field_145850_b.field_73011_w.getDimension() * 3L) : this.field_145850_b.field_73012_v.nextLong());
        }
        ++this.ticksExisted;
        this.tickPrevValues();
        if (this.ticksExisted % TickSlipConfig.getTickRate(this.func_145838_q()) == 0) {
            this.tick();
        }
        if (this.changes > 0) {
            this.changes = 0;
            this.sync();
        }
    }
    
    public void tickPrevValues() {
    }
    
    public void tick() {
    }
    
    @Override
    public void notifyOfChange(final NetPropertyAbstract prop) {
        ++this.changes;
    }
    
    @Override
    public void sendChangesToNearby() {
        ++this.changes;
    }
}
