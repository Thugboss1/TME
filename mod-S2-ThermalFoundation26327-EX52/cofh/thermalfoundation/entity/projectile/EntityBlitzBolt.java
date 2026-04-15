// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.entity.projectile;

import net.minecraft.init.MobEffects;
import net.minecraft.potion.Potion;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import cofh.thermalfoundation.entity.monster.EntityBlitz;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityBlitzBolt extends EntityThrowable
{
    public static PotionEffect blitzEffect;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("thermalfoundation:blitz_bolt"), (Class)EntityBlitzBolt.class, "thermalfoundation.blitz_bolt", id, (Object)ThermalFoundation.instance, 64, 1, true);
    }
    
    public EntityBlitzBolt(final World world) {
        super(world);
    }
    
    public EntityBlitzBolt(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    public EntityBlitzBolt(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    protected float func_70185_h() {
        return 0.005f;
    }
    
    protected void func_70184_a(final RayTraceResult traceResult) {
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            if (traceResult.field_72308_g != null) {
                if (traceResult.field_72308_g instanceof EntityBlitz) {
                    traceResult.field_72308_g.func_70097_a(DamageSourceBlitz.causeDamage(this, (Entity)this.func_85052_h()), 0.0f);
                }
                else if (traceResult.field_72308_g.func_70097_a(DamageSourceBlitz.causeDamage(this, (Entity)this.func_85052_h()), 5.0f) && traceResult.field_72308_g instanceof EntityLivingBase) {
                    final EntityLivingBase living = (EntityLivingBase)traceResult.field_72308_g;
                    if (EntityBlitz.effect) {
                        living.func_70690_d(new PotionEffect(EntityBlitzBolt.blitzEffect));
                    }
                }
            }
            for (int i = 0; i < 8; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.CLOUD, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), new int[0]);
            }
            this.func_70106_y();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        return 15728880;
    }
    
    static {
        EntityBlitzBolt.blitzEffect = new PotionEffectBlitz(100, 2);
    }
    
    protected static class DamageSourceBlitz extends EntityDamageSource
    {
        public DamageSourceBlitz() {
            this(null);
        }
        
        public DamageSourceBlitz(final Entity source) {
            super("blitz", source);
        }
        
        public static DamageSource causeDamage(final EntityBlitzBolt entityProj, final Entity entitySource) {
            return new EntityDamageSourceIndirect("blitz", (Entity)entityProj, (Entity)((entitySource == null) ? entityProj : entitySource)).func_76349_b();
        }
    }
    
    protected static class PotionEffectBlitz extends PotionEffect
    {
        public PotionEffectBlitz(final Potion potion, final int duration, final int amplifier, final boolean isAmbient) {
            super(potion, duration, amplifier, isAmbient, true);
            this.getCurativeItems().clear();
        }
        
        public PotionEffectBlitz(final int duration, final int amplifier) {
            this(MobEffects.field_76440_q, duration, amplifier, false);
        }
    }
}
