// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.util.math.Vec3d;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBaron;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIAttackRangedDarkBlood extends EntityAIBase
{
    protected final EntityVampireBaron entity;
    private int attackTime;
    private int attackCooldown;
    private int seeTime;
    private int maxAttackDistance;
    private float directDamage;
    private float indirectDamage;
    
    public EntityAIAttackRangedDarkBlood(final EntityVampireBaron entity, final int cooldown, final int maxDistance, final float damage, final float indirectDamage) {
        this.entity = entity;
        this.func_75248_a(3);
        this.attackCooldown = cooldown;
        this.maxAttackDistance = maxDistance;
        this.directDamage = damage;
        this.indirectDamage = indirectDamage;
    }
    
    public void func_75251_c() {
        this.seeTime = 0;
        this.attackTime = 0;
    }
    
    public boolean func_75250_a() {
        return this.entity.func_70638_az() != null;
    }
    
    public void func_75246_d() {
        if (this.attackTime > 0) {
            --this.attackTime;
        }
        else {
            final EntityLivingBase target = this.entity.func_70638_az();
            if (target != null) {
                final double d0 = this.entity.func_70092_e(target.field_70165_t, target.func_174813_aQ().field_72338_b, target.field_70161_v);
                final boolean canSee = this.entity.func_70635_at().func_75522_a((Entity)target);
                final boolean couldSee = this.seeTime > 0;
                if (canSee != couldSee) {
                    this.seeTime = 0;
                }
                if (canSee) {
                    ++this.seeTime;
                    this.entity.func_70625_a((Entity)target, 19.0f, 10.0f);
                    this.entity.func_70671_ap().func_75651_a((Entity)target, 30.0f, 30.0f);
                }
                else {
                    --this.seeTime;
                }
                if (d0 <= this.maxAttackDistance && this.seeTime >= 20) {
                    this.attack(target);
                    this.attackTime = this.attackCooldown;
                    this.entity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 20));
                }
                else {
                    this.entity.func_70661_as().func_75497_a((Entity)target, 1.0);
                }
            }
        }
    }
    
    protected void attack(final EntityLivingBase target) {
        final Vec3d vec3d = target.func_174791_d().func_72441_c(0.0, (double)(target.field_70131_O * 0.6f), 0.0).func_178788_d(this.entity.func_174824_e(1.0f)).func_72432_b();
        final EntityDarkBloodProjectile projectile = new EntityDarkBloodProjectile(this.entity.func_130014_f_(), this.entity.field_70165_t + vec3d.field_72450_a * 0.30000001192092896, this.entity.field_70163_u + this.entity.func_70047_e() * 0.9f, this.entity.field_70161_v + vec3d.field_72449_c * 0.30000001192092896, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        projectile.field_70235_a = (EntityLivingBase)this.entity;
        projectile.setDamage(this.directDamage, this.indirectDamage);
        if (this.entity.func_70068_e((Entity)target) > 64.0) {
            projectile.setMotionFactor(0.95f);
        }
        else {
            projectile.setMotionFactor(0.75f);
        }
        projectile.setInitialNoClip();
        projectile.excludeShooter();
        this.entity.func_130014_f_().func_72838_d((Entity)projectile);
    }
}
