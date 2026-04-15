// 
// Decompiled by Procyon v0.6.0
// 

package twilightforest.entity.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import twilightforest.entity.EntityTFRedcap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAITFAvoidFrontalAttack extends EntityAIBase
{
    private final EntityLiving me;
    final float speed;
    private final boolean lefty;
    private EntityLivingBase entityTarget;
    private double xPosition;
    private double yPosition;
    private double zPosition;
    private double minDistance;
    private double maxDistance;
    
    public EntityAITFAvoidFrontalAttack(final EntityTFRedcap entityTFRedcap, final float moveSpeed) {
        this.minDistance = 3.0;
        this.maxDistance = 6.0;
        this.me = (EntityLiving)entityTFRedcap;
        this.speed = moveSpeed;
        this.lefty = this.me.field_70170_p.field_73012_v.nextBoolean();
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        final EntityLivingBase attackTarget = this.me.func_70638_az();
        if (attackTarget == null || attackTarget.func_70032_d((Entity)this.me) > this.maxDistance || attackTarget.func_70032_d((Entity)this.me) < this.minDistance || !this.isTargetLookingAtMe(attackTarget)) {
            return false;
        }
        this.entityTarget = attackTarget;
        final Vec3d avoidPos = this.findCirclePoint((Entity)this.me, (Entity)this.entityTarget, 5.0, this.lefty ? 1.0 : -1.0);
        if (avoidPos == null) {
            return false;
        }
        this.xPosition = avoidPos.field_72450_a;
        this.yPosition = avoidPos.field_72448_b;
        this.zPosition = avoidPos.field_72449_c;
        return true;
    }
    
    public void func_75249_e() {
        this.me.func_70661_as().func_75492_a(this.xPosition, this.yPosition, this.zPosition, (double)this.speed);
    }
    
    public boolean func_75253_b() {
        final EntityLivingBase attackTarget = this.me.func_70638_az();
        return attackTarget != null && this.entityTarget.func_70089_S() && !this.me.func_70661_as().func_75500_f() && attackTarget.func_70032_d((Entity)this.me) < this.maxDistance && attackTarget.func_70032_d((Entity)this.me) > this.minDistance && this.isTargetLookingAtMe(attackTarget);
    }
    
    public void func_75246_d() {
        this.me.func_70671_ap().func_75651_a((Entity)this.entityTarget, 30.0f, 30.0f);
    }
    
    public void func_75251_c() {
        this.entityTarget = null;
        this.me.func_70661_as().func_75499_g();
    }
    
    protected Vec3d findCirclePoint(final Entity circler, final Entity toCircle, final double radius, final double rotation) {
        final double vecx = circler.field_70165_t - toCircle.field_70165_t;
        final double vecz = circler.field_70161_v - toCircle.field_70161_v;
        float rangle = (float)Math.atan2(vecz, vecx);
        rangle += (float)rotation;
        final double dx = MathHelper.func_76134_b(rangle) * radius;
        final double dz = MathHelper.func_76126_a(rangle) * radius;
        return new Vec3d(toCircle.field_70165_t + dx, circler.func_174813_aQ().field_72338_b, toCircle.field_70161_v + dz);
    }
    
    public boolean isTargetLookingAtMe(final EntityLivingBase attackTarget) {
        final double dx = this.me.field_70165_t - attackTarget.field_70165_t;
        final double dz = this.me.field_70161_v - attackTarget.field_70161_v;
        final float angle = (float)(Math.atan2(dz, dx) * 180.0 / 3.1415927410125732) - 90.0f;
        final float difference = MathHelper.func_76135_e((attackTarget.field_70177_z - angle) % 360.0f);
        return difference < 60.0f || difference > 300.0f;
    }
}
