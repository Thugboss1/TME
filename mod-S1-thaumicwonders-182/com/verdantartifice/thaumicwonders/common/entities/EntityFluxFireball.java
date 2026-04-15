// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.entities;

import net.minecraft.entity.Entity;
import com.verdantartifice.thaumicwonders.common.misc.FluxExplosion;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityFireball;

public class EntityFluxFireball extends EntityFireball
{
    public EntityFluxFireball(final World world) {
        super(world);
        this.func_70105_a(1.0f, 1.0f);
    }
    
    public EntityFluxFireball(final World world, final double x, final double y, final double z, final double accelX, final double accelY, final double accelZ) {
        super(world, x, y, z, accelX, accelY, accelZ);
        this.func_70105_a(1.0f, 1.0f);
    }
    
    public EntityFluxFireball(final World world, final EntityLivingBase shooter, final double accelX, final double accelY, final double accelZ) {
        super(world, shooter, accelX, accelY, accelZ);
        this.func_70105_a(1.0f, 1.0f);
    }
    
    protected void func_70227_a(final RayTraceResult result) {
        if (!this.field_70170_p.field_72995_K) {
            if (result.field_72308_g != null) {
                if (this.field_70235_a != null) {
                    if (result.field_72308_g.func_70097_a(DamageSource.func_76358_a(this.field_70235_a), (float)this.field_70235_a.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e()) && result.field_72308_g.func_70089_S()) {
                        this.func_174815_a(this.field_70235_a, result.field_72308_g);
                    }
                }
                else {
                    result.field_72308_g.func_70097_a(DamageSource.field_76376_m, 5.0f);
                }
            }
            FluxExplosion.create(this.field_70170_p, (Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0f, false, true, true);
            this.func_70106_y();
        }
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return false;
    }
}
