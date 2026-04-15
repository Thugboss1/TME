// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.entities;

import net.minecraft.entity.Entity;
import com.verdantartifice.thaumicwonders.common.misc.FluxExplosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityTNTPrimed;

public class EntityHexamitePrimed extends EntityTNTPrimed
{
    public EntityHexamitePrimed(final World worldIn) {
        super(worldIn);
    }
    
    public EntityHexamitePrimed(final World worldIn, final double x, final double y, final double z, final EntityLivingBase igniter) {
        super(worldIn, x, y, z, igniter);
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (!this.func_189652_ae()) {
            this.field_70181_x -= 0.04;
        }
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.98;
        this.field_70181_x *= 0.98;
        this.field_70179_y *= 0.98;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.7;
            this.field_70179_y *= 0.7;
            this.field_70181_x *= -0.5;
        }
        this.func_184534_a(this.func_184536_l() - 1);
        if (this.func_184536_l() <= 0) {
            this.func_70106_y();
            if (!this.field_70170_p.field_72995_K) {
                this.func_70515_d();
            }
        }
        else {
            this.func_70072_I();
            this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    protected void func_70515_d() {
        FluxExplosion.create(this.field_70170_p, (Entity)this, this.field_70165_t, this.field_70163_u + this.field_70131_O / 16.0f, this.field_70161_v, 6.0f, true, true, false);
    }
}
