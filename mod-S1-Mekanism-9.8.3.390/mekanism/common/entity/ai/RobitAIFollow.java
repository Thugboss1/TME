// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity.ai;

import net.minecraft.entity.Entity;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.EntityPlayer;

public class RobitAIFollow extends RobitAIBase
{
    private EntityPlayer theOwner;
    private float maxDist;
    private float minDist;
    
    public RobitAIFollow(final EntityRobit entityRobit, final float speed, final float min, final float max) {
        super(entityRobit, speed);
        this.minDist = min;
        this.maxDist = max;
    }
    
    public boolean func_75250_a() {
        final EntityPlayer player = this.theRobit.getOwner();
        if (player == null) {
            return false;
        }
        if (this.theRobit.field_70170_p.field_73011_w.getDimension() != player.field_70170_p.field_73011_w.getDimension()) {
            return false;
        }
        if (!this.theRobit.getFollowing()) {
            this.theRobit.func_70671_ap().func_75651_a((Entity)player, 6.0f, (float)(this.theRobit.func_70646_bf() / 10));
            return false;
        }
        if (this.theRobit.func_70068_e((Entity)player) < this.minDist * this.minDist) {
            return false;
        }
        if (this.theRobit.getEnergy() == 0.0) {
            return false;
        }
        this.theOwner = player;
        return true;
    }
    
    public boolean func_75253_b() {
        return !this.thePathfinder.func_75500_f() && this.theRobit.func_70068_e((Entity)this.theOwner) > this.maxDist * this.maxDist && this.theRobit.getFollowing() && this.theRobit.getEnergy() > 0.0 && this.theOwner.field_70170_p.field_73011_w.getDimension() == this.theRobit.field_70170_p.field_73011_w.getDimension();
    }
    
    @Override
    public void func_75251_c() {
        this.theOwner = null;
        super.func_75251_c();
    }
    
    public void func_75246_d() {
        if (this.theRobit.getFollowing()) {
            this.updateTask((Entity)this.theOwner);
        }
    }
}
