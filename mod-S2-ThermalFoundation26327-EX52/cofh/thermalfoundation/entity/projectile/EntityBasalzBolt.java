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
import cofh.thermalfoundation.entity.monster.EntityBasalz;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityBasalzBolt extends EntityThrowable
{
    public static PotionEffect basalzEffect;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("thermalfoundation:basalz_bolt"), (Class)EntityBasalzBolt.class, "thermalfoundation.basalz_bolt", id, (Object)ThermalFoundation.instance, 64, 1, true);
    }
    
    public EntityBasalzBolt(final World world) {
        super(world);
    }
    
    public EntityBasalzBolt(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    public EntityBasalzBolt(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    protected float func_70185_h() {
        return 0.005f;
    }
    
    protected void func_70184_a(final RayTraceResult traceResult) {
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            if (traceResult.field_72308_g != null) {
                if (traceResult.field_72308_g instanceof EntityBasalz) {
                    traceResult.field_72308_g.func_70097_a(DamageSourceBasalz.causeDamage(this, (Entity)this.func_85052_h()), 0.0f);
                }
                else if (traceResult.field_72308_g.func_70097_a(DamageSourceBasalz.causeDamage(this, (Entity)this.func_85052_h()), 5.0f) && traceResult.field_72308_g instanceof EntityLivingBase) {
                    final EntityLivingBase living = (EntityLivingBase)traceResult.field_72308_g;
                    if (EntityBasalz.effect) {
                        living.func_70690_d(new PotionEffect(EntityBasalzBolt.basalzEffect));
                    }
                }
            }
            for (int i = 0; i < 8; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), new int[0]);
            }
            this.func_70106_y();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        return 15728880;
    }
    
    static {
        EntityBasalzBolt.basalzEffect = new PotionEffectBasalz(100, 2);
    }
    
    protected static class DamageSourceBasalz extends EntityDamageSource
    {
        public DamageSourceBasalz() {
            this(null);
        }
        
        public DamageSourceBasalz(final Entity source) {
            super("basalz", source);
        }
        
        public static DamageSource causeDamage(final EntityBasalzBolt entityProj, final Entity entitySource) {
            return new EntityDamageSourceIndirect("basalz", (Entity)entityProj, (Entity)((entitySource == null) ? entityProj : entitySource)).func_76349_b();
        }
    }
    
    protected static class PotionEffectBasalz extends PotionEffect
    {
        public PotionEffectBasalz(final Potion potionIn, final int durationIn, final int amplifierIn, final boolean ambientIn, final boolean showParticlesIn) {
            super(potionIn, durationIn, amplifierIn, ambientIn, showParticlesIn);
            this.getCurativeItems().clear();
        }
        
        public PotionEffectBasalz(final int duration, final int amplifier) {
            this(MobEffects.field_76437_t, duration, amplifier, false, true);
        }
    }
}
