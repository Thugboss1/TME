// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.EntityLiving;

public class EntityAIAttackRangedCustomMutex<T extends EntityLiving & IRangedAttackMob> extends EntityAIBase
{
    protected T entity;
    protected EntityLivingBase target;
    protected int rangedAttackTime;
    protected int seeTime;
    protected int attackIntervalMin;
    protected int maxRangedAttackTime;
    protected float attackRadius;
    protected float maxAttackDistance;
    
    public EntityAIAttackRangedCustomMutex(final T attacker, final int maxAttackTime, final float maxAttackDistanceIn, final int mutex) {
        this(attacker, maxAttackTime, maxAttackTime, maxAttackDistanceIn, mutex);
    }
    
    public EntityAIAttackRangedCustomMutex(final T attacker, final int intervalMin, final int maxAttackTime, final float maxAttackDistanceIn, final int mutex) {
        this.entity = attacker;
        this.rangedAttackTime = -1;
        this.attackIntervalMin = intervalMin;
        this.maxRangedAttackTime = maxAttackTime;
        this.attackRadius = maxAttackDistanceIn;
        this.maxAttackDistance = maxAttackDistanceIn * maxAttackDistanceIn;
        this.func_75248_a(mutex);
    }
    
    public boolean func_75250_a() {
        final EntityLivingBase check = this.entity.func_70638_az();
        if (check == null) {
            return false;
        }
        this.target = check;
        return true;
    }
    
    public boolean func_75253_b() {
        return this.func_75250_a();
    }
    
    public void func_75251_c() {
        this.target = null;
        this.seeTime = 0;
        this.rangedAttackTime = -1;
    }
    
    public void func_75246_d() {
        final double dist = this.entity.func_70092_e(this.target.field_70165_t, this.target.func_174813_aQ().field_72338_b, this.target.field_70161_v);
        final boolean sight = this.entity.func_70635_at().func_75522_a((Entity)this.target);
        if (sight) {
            ++this.seeTime;
        }
        else {
            this.seeTime = 0;
        }
        final int rangedAttackTime = this.rangedAttackTime - 1;
        this.rangedAttackTime = rangedAttackTime;
        if (rangedAttackTime == 0) {
            if (sight) {
                final float ratio = MathHelper.func_76133_a(dist) / this.attackRadius;
                final float clampedRatio = MathHelper.func_76131_a(ratio, 0.1f, 1.0f);
                this.entity.func_82196_d(this.target, clampedRatio);
                this.rangedAttackTime = MathHelper.func_76141_d(ratio * (this.maxRangedAttackTime - this.attackIntervalMin) + this.attackIntervalMin);
            }
        }
        else if (this.rangedAttackTime < 0) {
            final float ratio = MathHelper.func_76133_a(dist) / this.attackRadius;
            this.rangedAttackTime = MathHelper.func_76141_d(ratio * (this.maxRangedAttackTime - this.attackIntervalMin) + this.attackIntervalMin);
        }
    }
}
