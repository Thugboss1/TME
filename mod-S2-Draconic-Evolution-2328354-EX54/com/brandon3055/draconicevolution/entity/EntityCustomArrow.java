// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import java.util.Iterator;
import net.minecraft.block.material.Material;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.entity.boss.EntityDragon;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.Explosion;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.handlers.BowHandler;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityArrow;

public class EntityCustomArrow extends EntityArrow
{
    private static final DataParameter<Boolean> IS_ENERGY;
    public BowHandler.BowProperties bowProperties;
    
    public EntityCustomArrow(final World worldIn) {
        super(worldIn);
        this.bowProperties = new BowHandler.BowProperties();
    }
    
    public EntityCustomArrow(final World worldIn, final double x, final double y, final double z) {
        super(worldIn, x, y, z);
        this.bowProperties = new BowHandler.BowProperties();
    }
    
    public EntityCustomArrow(final BowHandler.BowProperties bowProperties, final World worldIn, final EntityLivingBase shooter) {
        super(worldIn, shooter);
        this.bowProperties = new BowHandler.BowProperties();
        this.bowProperties = bowProperties;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityCustomArrow.IS_ENERGY, (Object)false);
    }
    
    public void func_70186_c(double par1, double par3, double par5, final float par7, final float par8) {
        final float f2 = MathHelper.func_76133_a(par1 * par1 + par3 * par3 + par5 * par5);
        par1 /= f2;
        par3 /= f2;
        par5 /= f2;
        par1 += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 7.499999832361937E-4 * par8;
        par3 += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 7.499999832361937E-4 * par8;
        par5 += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 7.499999832361937E-4 * par8;
        par1 *= par7;
        par3 *= par7;
        par5 *= par7;
        this.field_70159_w = par1;
        this.field_70181_x = par3;
        this.field_70179_y = par5;
        final float f3 = MathHelper.func_76133_a(par1 * par1 + par5 * par5);
        final float n = (float)(Math.atan2(par1, par5) * 180.0 / 3.141592653589793);
        this.field_70177_z = n;
        this.field_70126_B = n;
        final float n2 = (float)(Math.atan2(par3, f3) * 180.0 / 3.141592653589793);
        this.field_70125_A = n2;
        this.field_70127_C = n2;
        this.field_70252_j = 0;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            this.bowProperties.energyBolt = (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityCustomArrow.IS_ENERGY);
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityCustomArrow.IS_ENERGY, (Object)this.bowProperties.energyBolt);
        }
    }
    
    protected ItemStack func_184550_j() {
        return new ItemStack(Items.field_151032_g);
    }
    
    public void func_70100_b_(final EntityPlayer entityIn) {
        if (!this.field_70170_p.field_72995_K && this.field_70254_i && this.field_70249_b <= 0) {
            boolean flag = this.field_70251_a == EntityArrow.PickupStatus.ALLOWED || (this.field_70251_a == EntityArrow.PickupStatus.CREATIVE_ONLY && entityIn.field_71075_bZ.field_75098_d);
            if (this.field_70251_a == EntityArrow.PickupStatus.ALLOWED && !entityIn.field_71071_by.func_70441_a(this.func_184550_j())) {
                flag = false;
            }
            if (flag) {
                this.func_184185_a(SoundEvents.field_187638_cR, 0.2f, ((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                entityIn.func_71001_a((Entity)this, 1);
                this.func_70106_y();
            }
        }
    }
    
    @Nullable
    protected Entity func_184551_a(final Vec3d start, final Vec3d end) {
        if (this.field_70170_p.field_72995_K) {
            return null;
        }
        Entity entity = null;
        final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0), EntityCustomArrow.field_184553_f);
        double d0 = 0.0;
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity2 = list.get(i);
            if (entity2 != this.field_70250_c || this.field_70257_an >= 10) {
                final AxisAlignedBB axisalignedbb = entity2.func_174813_aQ().func_186662_g(0.30000001192092896);
                final RayTraceResult raytraceresult = axisalignedbb.func_72327_a(start, end);
                if (raytraceresult != null) {
                    final double d2 = start.func_72436_e(raytraceresult.field_72307_f);
                    if (d2 < d0 || d0 == 0.0) {
                        entity = entity2;
                        d0 = d2;
                    }
                }
            }
        }
        return entity;
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        if (this.bowProperties != null) {
            this.bowProperties.writeToNBT(compound);
        }
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        if (this.bowProperties != null) {
            this.bowProperties.readFromNBT(compound);
        }
    }
    
    protected void func_184549_a(final RayTraceResult traceResult) {
        if (this.bowProperties.explosionPower > 0.0f && !this.field_70170_p.field_72995_K) {
            final Explosion explosion = new Explosion(this.field_70170_p, this, this.field_70169_q, this.field_70167_r, this.field_70166_s, this.bowProperties.explosionPower, false, DEConfig.bowBlockDamage) {
                public EntityLivingBase func_94613_c() {
                    return (EntityCustomArrow.this.field_70250_c instanceof EntityLivingBase) ? EntityCustomArrow.this.field_70250_c : null;
                }
            };
            if (!ForgeEventFactory.onExplosionStart(this.field_70170_p, explosion)) {
                explosion.func_77278_a();
                explosion.func_77279_a(true);
                explosion.func_180342_d();
                for (final EntityPlayer entityplayer : this.field_70170_p.field_73010_i) {
                    if (entityplayer.func_70092_e(this.field_70169_q, this.field_70167_r, this.field_70166_s) < 4096.0) {
                        ((EntityPlayerMP)entityplayer).field_71135_a.func_147359_a((Packet)new SPacketExplosion(this.field_70169_q, this.field_70167_r, this.field_70166_s, this.bowProperties.explosionPower, explosion.func_180343_e(), (Vec3d)explosion.func_77277_b().get(entityplayer)));
                    }
                }
            }
            this.func_70106_y();
        }
        if (this.bowProperties.shockWavePower > 0.0f && !this.field_70170_p.field_72995_K) {
            final Vec3D hitPos = (traceResult.field_72313_a == RayTraceResult.Type.BLOCK) ? Vec3D.getCenter(traceResult.func_178782_a()) : ((traceResult.field_72313_a == RayTraceResult.Type.ENTITY) ? new Vec3D(traceResult.field_72308_g) : new Vec3D((Entity)this));
            BCEffectHandler.spawnFX(DEParticles.ARROW_SHOCKWAVE, this.field_70170_p, hitPos.x, hitPos.y, hitPos.z, 0.0, 0.0, 0.0, 256.0, new int[] { (int)(this.bowProperties.shockWavePower * 100.0f) });
            final double range = (this.bowProperties.shockWavePower + 5.0f) * 1.5;
            final List<Entity> list = this.field_70170_p.func_72872_a((Class)Entity.class, new AxisAlignedBB(hitPos.x, hitPos.y, hitPos.z, hitPos.x, hitPos.y, hitPos.z).func_186662_g(range * 2.0));
            final float damage = 40.0f * this.bowProperties.shockWavePower;
            for (final Entity e : list) {
                if (e instanceof EntityLivingBase) {
                    Entity entity = e;
                    float distanceModifier = 1.0f - entity.func_70032_d((Entity)this) / (float)range;
                    if (e instanceof EntityDragon) {
                        entity = (Entity)((EntityDragon)entity).field_70987_i;
                        distanceModifier = 1.0f - entity.func_70032_d((Entity)this) / (this.bowProperties.shockWavePower * 4.0f);
                    }
                    if (distanceModifier <= 0.0f) {
                        continue;
                    }
                    final DamageSource source = new EntityDamageSourceIndirect("customArrowEnergy", (Entity)this, (Entity)((this.field_70250_c != null) ? this.field_70250_c : this)).func_76349_b().func_94540_d().func_151518_m();
                    entity.func_70097_a(source, distanceModifier * damage);
                }
            }
            this.func_70106_y();
        }
        if (traceResult.field_72308_g != null) {
            if (this.field_70128_L) {
                return;
            }
            final float velocity = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            int actualDamage = MathHelper.func_76123_f(velocity * this.bowProperties.arrowDamage);
            if (this.bowProperties.energyBolt) {
                actualDamage *= (int)1.1f;
            }
            if (this.bowProperties.energyBolt) {
                traceResult.field_72308_g.field_70172_ad = 0;
            }
            if (traceResult.field_72308_g instanceof MultiPartEntityPart && ((MultiPartEntityPart)traceResult.field_72308_g).field_70259_a instanceof EntityDragon && this.bowProperties.energyBolt) {
                ((EntityDragon)((MultiPartEntityPart)traceResult.field_72308_g).field_70259_a).field_70172_ad = 0;
            }
            if (traceResult.field_72308_g.func_70097_a(this.getDamageSource(), (float)actualDamage)) {
                if (traceResult.field_72308_g instanceof EntityLivingBase) {
                    final EntityLivingBase entitylivingbase = (EntityLivingBase)traceResult.field_72308_g;
                    if (!this.field_70170_p.field_72995_K) {
                        entitylivingbase.func_85034_r(entitylivingbase.func_85035_bI() + 1);
                    }
                }
                this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
                this.func_70106_y();
            }
        }
        else {
            final BlockPos blockpos = traceResult.func_178782_a();
            this.field_145791_d = blockpos.func_177958_n();
            this.field_145792_e = blockpos.func_177956_o();
            this.field_145789_f = blockpos.func_177952_p();
            final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
            this.field_145790_g = iblockstate.func_177230_c();
            this.field_70253_h = this.field_145790_g.func_176201_c(iblockstate);
            this.field_70159_w = (float)(traceResult.field_72307_f.field_72450_a - this.field_70165_t);
            this.field_70181_x = (float)(traceResult.field_72307_f.field_72448_b - this.field_70163_u);
            this.field_70179_y = (float)(traceResult.field_72307_f.field_72449_c - this.field_70161_v);
            final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            this.field_70165_t -= this.field_70159_w / f2 * 0.05000000074505806;
            this.field_70163_u -= this.field_70181_x / f2 * 0.05000000074505806;
            this.field_70161_v -= this.field_70179_y / f2 * 0.05000000074505806;
            this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
            this.field_70254_i = true;
            this.field_70249_b = 7;
            this.func_70243_d(false);
            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                this.field_145790_g.func_180634_a(this.field_70170_p, blockpos, iblockstate, (Entity)this);
            }
        }
    }
    
    private DamageSource getDamageSource() {
        if (this.bowProperties.energyBolt) {
            return new EntityDamageSourceIndirect("customArrowEnergy", (Entity)this, (Entity)((this.field_70250_c != null) ? this.field_70250_c : this)).func_76349_b().func_151518_m();
        }
        return DamageSource.func_76353_a((EntityArrow)this, (Entity)((this.field_70250_c != null) ? this.field_70250_c : this));
    }
    
    static {
        IS_ENERGY = EntityDataManager.func_187226_a((Class)EntityCustomArrow.class, DataSerializers.field_187198_h);
    }
}
