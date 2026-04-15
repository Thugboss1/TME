// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityFlying;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIFlyToTarget extends EntityAIBase
{
    protected EntityFlying entity;
    protected float speed;
    protected boolean rotate;
    
    public EntityAIFlyToTarget(final EntityFlying flying, final float flySpeed, boolean updateRotation) {
        this.entity = flying;
        this.func_75248_a(1);
        this.speed = flySpeed;
        updateRotation = this.rotate;
    }
    
    public boolean func_75250_a() {
        return this.entity.func_70638_az() != null && !this.entity.func_70638_az().field_70128_L;
    }
    
    public boolean func_75253_b() {
        return this.func_75250_a();
    }
    
    public void func_75246_d() {
        final EntityLivingBase target = this.entity.func_70638_az();
        final double x = target.field_70165_t - this.entity.field_70165_t;
        final double y = target.field_70163_u + target.func_70047_e() - this.entity.field_70163_u;
        final double z = target.field_70161_v - this.entity.field_70161_v;
        final EntityFlying entity = this.entity;
        entity.field_70159_w += (Math.signum(x) * 0.5 - this.entity.field_70159_w) * this.speed;
        final EntityFlying entity2 = this.entity;
        entity2.field_70181_x += (Math.signum(y) * 0.7 - this.entity.field_70181_x) * this.speed;
        final EntityFlying entity3 = this.entity;
        entity3.field_70179_y += (Math.signum(z) * 0.5 - this.entity.field_70179_y) * this.speed;
        this.entity.field_70133_I = true;
        this.entity.field_191988_bg = 0.15f;
        if (this.rotate) {
            final float yaw = (float)Math.toDegrees(Math.atan2(this.entity.field_70179_y, this.entity.field_70159_w)) - 90.0f;
            final EntityFlying entity4 = this.entity;
            entity4.field_70177_z += MathHelper.func_76142_g(yaw - this.entity.field_70177_z);
        }
    }
}
