// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity.ai;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.item.EntityItem;

public class RobitAIPickup extends RobitAIBase
{
    private EntityItem closest;
    
    public RobitAIPickup(final EntityRobit entityRobit, final float speed) {
        super(entityRobit, speed);
    }
    
    public boolean func_75250_a() {
        if (!this.theRobit.getDropPickup()) {
            return false;
        }
        if (this.closest != null && this.closest.func_70068_e((Entity)this.closest) > 100.0 && this.thePathfinder.func_75488_a(this.closest.field_70165_t, this.closest.field_70163_u, this.closest.field_70161_v) != null) {
            return true;
        }
        final List<EntityItem> items = this.theRobit.field_70170_p.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.theRobit.field_70165_t - 10.0, this.theRobit.field_70163_u - 10.0, this.theRobit.field_70161_v - 10.0, this.theRobit.field_70165_t + 10.0, this.theRobit.field_70163_u + 10.0, this.theRobit.field_70161_v + 10.0));
        final Iterator<EntityItem> iter = items.iterator();
        double closestDistance = -1.0;
        while (iter.hasNext()) {
            final EntityItem entity = iter.next();
            final double distance = this.theRobit.func_70032_d((Entity)entity);
            if (distance <= 10.0 && (closestDistance == -1.0 || distance < closestDistance) && this.thePathfinder.func_75488_a(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v) != null) {
                this.closest = entity;
                closestDistance = distance;
            }
        }
        return this.closest != null && !this.closest.field_70128_L;
    }
    
    public boolean func_75253_b() {
        return !this.closest.field_70128_L && !this.thePathfinder.func_75500_f() && this.theRobit.func_70068_e((Entity)this.closest) > 100.0 && this.theRobit.getDropPickup() && this.theRobit.getEnergy() > 0.0 && this.closest.field_70170_p.field_73011_w.getDimension() == this.theRobit.field_70170_p.field_73011_w.getDimension();
    }
    
    public void func_75246_d() {
        if (this.theRobit.getDropPickup()) {
            this.updateTask((Entity)this.closest);
        }
    }
}
