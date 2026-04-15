// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBow;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIAttackRangedBow extends EntityAIBase
{
    private final EntityDemonBase entity;
    private final double moveSpeedAmp;
    private final float maxAttackDistance;
    private int attackCooldown;
    private int attackTime;
    private int seeTime;
    private boolean strafingClockwise;
    private boolean strafingBackwards;
    private int strafingTime;
    
    public EntityAIAttackRangedBow(final EntityDemonBase entityDemonBase, final double speedAmplifier, final int delay, final float maxDistance) {
        this.attackTime = -1;
        this.strafingTime = -1;
        this.entity = entityDemonBase;
        this.moveSpeedAmp = speedAmplifier;
        this.attackCooldown = delay;
        this.maxAttackDistance = maxDistance * maxDistance;
        this.func_75248_a(3);
    }
    
    public void setAttackCooldown(final int p_189428_1_) {
        this.attackCooldown = p_189428_1_;
    }
    
    public boolean func_75250_a() {
        return this.entity.func_70638_az() != null && this.isBowInMainhand();
    }
    
    protected boolean isBowInMainhand() {
        return this.entity.func_184614_ca().func_77973_b() instanceof ItemBow;
    }
    
    public boolean continueExecuting() {
        return (this.func_75250_a() || !this.entity.func_70661_as().func_75500_f()) && this.isBowInMainhand();
    }
    
    public void func_75249_e() {
        super.func_75249_e();
    }
    
    public void func_75251_c() {
        super.func_75249_e();
        this.seeTime = 0;
        this.attackTime = -1;
        this.entity.func_184602_cy();
    }
    
    public void func_75246_d() {
        final EntityLivingBase entitylivingbase = this.entity.func_70638_az();
        if (entitylivingbase != null) {
            final double d0 = this.entity.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
            final boolean flag = this.entity.func_70635_at().func_75522_a((Entity)entitylivingbase);
            final boolean flag2 = this.seeTime > 0;
            if (flag != flag2) {
                this.seeTime = 0;
            }
            if (flag) {
                ++this.seeTime;
            }
            else {
                --this.seeTime;
            }
            if (d0 <= this.maxAttackDistance && this.seeTime >= 20) {
                this.entity.func_70661_as().func_75499_g();
                ++this.strafingTime;
            }
            else {
                this.entity.func_70661_as().func_75497_a((Entity)entitylivingbase, this.moveSpeedAmp);
                this.strafingTime = -1;
            }
            if (this.strafingTime >= 20) {
                if (this.entity.func_70681_au().nextFloat() < 0.3) {
                    this.strafingClockwise = !this.strafingClockwise;
                }
                if (this.entity.func_70681_au().nextFloat() < 0.3) {
                    this.strafingBackwards = !this.strafingBackwards;
                }
                this.strafingTime = 0;
            }
            if (this.strafingTime > -1) {
                if (d0 > this.maxAttackDistance * 0.75f) {
                    this.strafingBackwards = false;
                }
                else if (d0 < this.maxAttackDistance * 0.25f) {
                    this.strafingBackwards = true;
                }
                this.entity.func_70605_aq().func_188488_a(this.strafingBackwards ? -0.5f : 0.5f, this.strafingClockwise ? 0.5f : -0.5f);
                this.entity.func_70625_a((Entity)entitylivingbase, 30.0f, 30.0f);
            }
            else {
                this.entity.func_70671_ap().func_75651_a((Entity)entitylivingbase, 30.0f, 30.0f);
            }
            if (this.entity.func_184587_cr()) {
                if (!flag && this.seeTime < -60) {
                    this.entity.func_184602_cy();
                }
                else if (flag) {
                    final int i = this.entity.func_184612_cw();
                    if (i >= 20) {
                        this.entity.func_184602_cy();
                        this.entity.attackEntityWithRangedAttack(entitylivingbase, ItemBow.func_185059_b(i));
                        this.attackTime = this.attackCooldown;
                    }
                }
            }
            else {
                final int attackTime = this.attackTime - 1;
                this.attackTime = attackTime;
                if (attackTime <= 0 && this.seeTime >= -60) {
                    this.entity.func_184598_c(EnumHand.MAIN_HAND);
                }
            }
        }
    }
}
