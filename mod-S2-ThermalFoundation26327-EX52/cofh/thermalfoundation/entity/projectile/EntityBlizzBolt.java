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
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import cofh.thermalfoundation.entity.monster.EntityBlizz;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityBlizzBolt extends EntityThrowable
{
    public static PotionEffect blizzEffect;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("thermalfoundation:blizz_bolt"), (Class)EntityBlizzBolt.class, "thermalfoundation.blizz_bolt", id, (Object)ThermalFoundation.instance, 64, 1, true);
    }
    
    public EntityBlizzBolt(final World world) {
        super(world);
    }
    
    public EntityBlizzBolt(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    public EntityBlizzBolt(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    protected float func_70185_h() {
        return 0.005f;
    }
    
    protected void func_70184_a(final RayTraceResult traceResult) {
        if (ServerHelper.isServerWorld(this.field_70170_p)) {
            if (traceResult.field_72308_g != null) {
                if (traceResult.field_72308_g instanceof EntityBlizz) {
                    traceResult.field_72308_g.func_70097_a(DamageSourceBlizz.causeDamage(this, (Entity)this.func_85052_h()), 0.0f);
                }
                else if (traceResult.field_72308_g.func_70097_a(DamageSourceBlizz.causeDamage(this, (Entity)this.func_85052_h()), traceResult.field_72308_g.func_70045_F() ? 8.0f : 5.0f) && traceResult.field_72308_g instanceof EntityLivingBase) {
                    final EntityLivingBase living = (EntityLivingBase)traceResult.field_72308_g;
                    if (EntityBlizz.effect) {
                        living.func_70690_d(new PotionEffect(EntityBlizzBolt.blizzEffect));
                    }
                }
            }
            else {
                final BlockPos hitPosOffset = traceResult.func_178782_a().func_177972_a(traceResult.field_178784_b);
                if (this.field_70170_p.func_175623_d(hitPosOffset)) {
                    final IBlockState state = this.field_70170_p.func_180495_p(hitPosOffset.func_177972_a(EnumFacing.DOWN));
                    if (state.isSideSolid((IBlockAccess)this.field_70170_p, hitPosOffset.func_177972_a(EnumFacing.DOWN), EnumFacing.UP)) {
                        this.field_70170_p.func_175656_a(hitPosOffset, Blocks.field_150431_aC.func_176223_P());
                    }
                }
            }
            for (int i = 0; i < 8; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.SNOWBALL, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), this.field_70146_Z.nextDouble(), new int[0]);
            }
            this.func_70106_y();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        return 15728880;
    }
    
    static {
        EntityBlizzBolt.blizzEffect = new PotionEffectBlizz(100, 2);
    }
    
    protected static class DamageSourceBlizz extends EntityDamageSource
    {
        public DamageSourceBlizz() {
            this(null);
        }
        
        public DamageSourceBlizz(final Entity source) {
            super("blizz", source);
        }
        
        public static DamageSource causeDamage(final EntityBlizzBolt entityProj, final Entity entitySource) {
            return new EntityDamageSourceIndirect("blizz", (Entity)entityProj, (Entity)((entitySource == null) ? entityProj : entitySource)).func_76349_b();
        }
    }
    
    protected static class PotionEffectBlizz extends PotionEffect
    {
        public PotionEffectBlizz(final Potion potion, final int duration, final int amplifier, final boolean isAmbient) {
            super(potion, duration, amplifier, isAmbient, true);
            this.getCurativeItems().clear();
        }
        
        public PotionEffectBlizz(final int duration, final int amplifier) {
            this(MobEffects.field_76421_d, duration, amplifier, false);
        }
    }
}
