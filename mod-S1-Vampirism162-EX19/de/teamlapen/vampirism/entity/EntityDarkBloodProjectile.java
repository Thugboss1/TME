// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import java.util.Iterator;
import java.util.List;
import com.google.common.base.Predicates;
import net.minecraft.util.EntitySelectors;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.minions.vampire.EntityVampireMinionBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityFireball;

public class EntityDarkBloodProjectile extends EntityFireball
{
    protected float directDamage;
    protected float indirecDamage;
    private boolean initialNoClip;
    private float motionFactor;
    private boolean excludeShooter;
    
    public EntityDarkBloodProjectile(final World worldIn) {
        super(worldIn);
        this.directDamage = 4.0f;
        this.indirecDamage = 2.0f;
        this.initialNoClip = false;
        this.motionFactor = 0.97f;
        this.excludeShooter = false;
    }
    
    public EntityDarkBloodProjectile(final World worldIn, final EntityLivingBase shooter, final double accelX, final double accelY, final double accelZ) {
        super(worldIn, shooter, accelX, accelY, accelZ);
        this.directDamage = 4.0f;
        this.indirecDamage = 2.0f;
        this.initialNoClip = false;
        this.motionFactor = 0.97f;
        this.excludeShooter = false;
    }
    
    public EntityDarkBloodProjectile(final World worldIn, final double x, final double y, final double z, final double accelX, final double accelY, final double accelZ) {
        super(worldIn, x, y, z, accelX, accelY, accelZ);
        this.directDamage = 4.0f;
        this.indirecDamage = 2.0f;
        this.initialNoClip = false;
        this.motionFactor = 0.97f;
        this.excludeShooter = false;
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return false;
    }
    
    public void excludeShooter() {
        this.excludeShooter = true;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            final Vec3d center = this.func_174791_d();
            VampLib.proxy.getParticleHandler().spawnParticles(this.field_70170_p, ModParticles.GENERIC_PARTICLE, center.field_72450_a, center.field_72448_b, center.field_72449_c, 2, this.getRadius(), this.field_70146_Z, 148, 4, 10489872, 0.0);
            if (this.field_70173_aa % 3 == 0) {
                Vec3d border = this.func_174791_d();
                final Vec3d motion = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                border = border.func_178787_e(motion.func_186678_a(-0.1));
                VampLib.proxy.getParticleHandler().spawnParticle(this.field_70170_p, ModParticles.GENERIC_PARTICLE, border.field_72450_a, border.field_72448_b, border.field_72449_c, 132, 12, 12587024, 0.4);
            }
        }
        else if (this.field_70173_aa > 300) {
            this.func_70106_y();
        }
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.directDamage = compound.func_74760_g("direct_damage");
        this.indirecDamage = compound.func_74760_g("indirect_damage");
    }
    
    public void setDamage(final float direct, final float indirect) {
        this.directDamage = direct;
        this.indirecDamage = indirect;
    }
    
    public void setInitialNoClip() {
        this.initialNoClip = true;
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74776_a("direct_damage", this.directDamage);
        compound.func_74776_a("indirect_damage", this.indirecDamage);
    }
    
    protected float func_82341_c() {
        return this.motionFactor;
    }
    
    public void setMotionFactor(final float factor) {
        this.motionFactor = factor;
    }
    
    protected EnumParticleTypes func_184563_j() {
        return EnumParticleTypes.SUSPENDED;
    }
    
    protected double getRadius() {
        return 0.5;
    }
    
    protected boolean func_184564_k() {
        return false;
    }
    
    protected void func_70227_a(final RayTraceResult result) {
        if (!this.field_70170_p.field_72995_K) {
            if (this.initialNoClip && this.field_70173_aa > 20) {
                if (result.field_72313_a == RayTraceResult.Type.BLOCK) {
                    return;
                }
                if (result.field_72313_a == RayTraceResult.Type.ENTITY && result.field_72308_g instanceof EntityVampireMinionBase && this.field_70235_a != null && this.field_70235_a.equals((Object)((EntityVampireMinionBase)result.field_72308_g).getLord())) {
                    return;
                }
            }
            if (result.field_72308_g != null) {
                result.field_72308_g.func_70097_a(DamageSource.func_76354_b((Entity)this, (Entity)this.field_70235_a), this.directDamage);
                if (result.field_72308_g instanceof EntityLivingBase && this.field_70146_Z.nextInt(3) == 0) {
                    ((EntityLivingBase)result.field_72308_g).func_70690_d(new PotionEffect(MobEffects.field_76440_q, 100));
                    ((EntityLivingBase)result.field_72308_g).func_70653_a((Entity)this, 1.0f, -this.field_70159_w, -this.field_70179_y);
                    ((EntityLivingBase)result.field_72308_g).func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 1));
                }
            }
            final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_186662_g(2.0), Predicates.and(EntitySelectors.field_94557_a, EntitySelectors.field_180132_d));
            for (final Entity e : list) {
                if (this.excludeShooter && e == this.field_70235_a) {
                    continue;
                }
                if (!(e instanceof EntityLivingBase) || e.func_70068_e((Entity)this) >= 4.0) {
                    continue;
                }
                final EntityLivingBase entity = (EntityLivingBase)e;
                entity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 1));
                if (entity == result.field_72308_g) {
                    continue;
                }
                entity.func_70097_a(DamageSource.func_76354_b((Entity)this, (Entity)this.field_70235_a), this.indirecDamage);
            }
            final Vec3d center = result.field_72307_f;
            VampLib.proxy.getParticleHandler().spawnParticles(this.field_70170_p, ModParticles.GENERIC_PARTICLE, center.field_72450_a, center.field_72448_b, center.field_72449_c, 40, 2.0, this.field_70146_Z, 145, 7, 10489872, 0.2);
            VampLib.proxy.getParticleHandler().spawnParticles(this.field_70170_p, ModParticles.GENERIC_PARTICLE, center.field_72450_a, center.field_72448_b, center.field_72449_c, 15, 2.0, this.field_70146_Z, 150, 10, 7341317, 0.0);
            this.func_70106_y();
        }
    }
}
