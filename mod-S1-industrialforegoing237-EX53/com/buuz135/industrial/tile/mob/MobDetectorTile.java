// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.mob;

import java.util.List;
import net.minecraft.entity.EntityLiving;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class MobDetectorTile extends WorkingAreaElectricMachine
{
    private int redstoneSignal;
    
    public MobDetectorTile() {
        super(MobDetectorTile.class.getName().hashCode());
        this.redstoneSignal = 0;
    }
    
    @Override
    public float work() {
        final List<EntityLiving> living = this.field_145850_b.func_72872_a((Class)EntityLiving.class, this.getWorkingArea());
        this.redstoneSignal = ((living.size() > 15) ? 15 : living.size());
        this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        return 1.0f;
    }
    
    public int getRedstoneSignal() {
        return this.redstoneSignal;
    }
}
