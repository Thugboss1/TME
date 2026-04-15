// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;

public class EntityRevolvershotHoming extends EntityRevolvershot
{
    public int trackCountdown;
    public double redirectionSpeed;
    public EntityLivingBase targetOverride;
    
    public EntityRevolvershotHoming(final World world) {
        super(world);
        this.trackCountdown = 5;
        this.redirectionSpeed = 0.25;
    }
    
    public EntityRevolvershotHoming(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final BulletHandler.IBullet type) {
        super(world, x, y, z, ax, ay, az, type);
        this.trackCountdown = 5;
        this.redirectionSpeed = 0.25;
    }
    
    public EntityRevolvershotHoming(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final BulletHandler.IBullet type, final ItemStack stack) {
        super(world, living, ax, ay, az, type, stack);
        this.trackCountdown = 5;
        this.redirectionSpeed = 0.25;
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa > this.trackCountdown) {
            final EntityLivingBase target = this.getTarget();
            if (target != null) {
                final Vec3d newMotion = new Vec3d(this.field_70159_w * (1.0 - this.redirectionSpeed) + (target.field_70165_t - this.field_70165_t) * this.redirectionSpeed, this.field_70181_x * (1.0 - this.redirectionSpeed) + (target.field_70163_u + target.field_70131_O / 2.0f - this.field_70163_u) * this.redirectionSpeed, this.field_70179_y * (1.0 - this.redirectionSpeed) + (target.field_70161_v - this.field_70161_v) * this.redirectionSpeed).func_72432_b();
                this.field_70159_w = newMotion.field_72450_a;
                this.field_70181_x = newMotion.field_72448_b;
                this.field_70179_y = newMotion.field_72449_c;
            }
        }
    }
    
    public EntityLivingBase getTarget() {
        if (this.targetOverride != null && !this.targetOverride.field_70128_L) {
            return this.targetOverride;
        }
        final double r = 20.0;
        final AxisAlignedBB aabb = new AxisAlignedBB(this.field_70165_t - r, this.field_70163_u - r, this.field_70161_v - r, this.field_70165_t + r, this.field_70163_u + r, this.field_70161_v + r);
        EntityLivingBase target = null;
        for (final Object o : this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, aabb)) {
            if (o instanceof EntityLivingBase && !o.equals(this.shootingEntity) && (target == null || ((EntityLivingBase)o).func_70068_e((Entity)this) < target.func_70068_e((Entity)this))) {
                target = (EntityLivingBase)o;
            }
        }
        return target;
    }
}
