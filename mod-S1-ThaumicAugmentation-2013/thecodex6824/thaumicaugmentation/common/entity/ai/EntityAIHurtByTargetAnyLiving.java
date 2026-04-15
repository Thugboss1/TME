// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;

public class EntityAIHurtByTargetAnyLiving extends EntityAITargetAnyLiving
{
    protected int revengeTimerOld;
    
    public EntityAIHurtByTargetAnyLiving(final EntityLiving living, final boolean checkSight) {
        super(living, checkSight);
    }
    
    public boolean func_75250_a() {
        final int timer = this.entity.func_142015_aE();
        final EntityLivingBase revenge = this.entity.func_70643_av();
        return timer != this.revengeTimerOld && revenge != null && this.isSuitableTarget(revenge, false);
    }
    
    @Override
    public void func_75249_e() {
        super.func_75249_e();
        this.entity.func_70624_b(this.entity.func_70643_av());
        this.target = this.entity.func_70638_az();
        this.revengeTimerOld = this.entity.func_142015_aE();
    }
}
