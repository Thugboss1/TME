// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.entity.projectile;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import cofh.redstonearsenal.init.RAProps;
import net.minecraft.block.material.Material;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChangeGameState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.monster.EntityEnderman;
import cofh.core.util.helpers.DamageHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.redstonearsenal.RedstoneArsenal;
import net.minecraft.util.ResourceLocation;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityArrow;

public class EntityArrowFlux extends EntityArrow
{
    private static DataParameter<Boolean> EMPOWERED;
    public static final int MAX_TICKS = 100;
    public static final float MIN_VELOCITY = 0.5f;
    public static final double DAMAGE = 2.0;
    public static final double DAMAGE_EMPOWERED = 4.0;
    public static final float EXPLOSION_STRENGTH = 4.0f;
    protected boolean empowered;
    
    public static void initialize(final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("redstonearsenal:flux_arrow"), (Class)EntityArrowFlux.class, "redstonearsenal.flux_arrow", id, (Object)RedstoneArsenal.instance, 64, 1, true);
    }
    
    public EntityArrowFlux(final World world) {
        this(world, false);
    }
    
    public EntityArrowFlux(final World world, final boolean empowered) {
        super(world);
        this.empowered = false;
        this.empowered = empowered;
        this.func_70239_b(empowered ? 4.0 : 2.0);
        this.func_189654_d(true);
    }
    
    public EntityArrowFlux(final World world, final double x, final double y, final double z, final boolean empowered) {
        super(world, x, y, z);
        this.empowered = false;
        this.empowered = empowered;
        this.func_70239_b(empowered ? 4.0 : 2.0);
        this.func_189654_d(true);
    }
    
    public EntityArrowFlux(final World world, final EntityLivingBase shooter, final boolean empowered) {
        super(world, shooter);
        this.empowered = false;
        this.empowered = empowered;
        this.func_70239_b(empowered ? 4.0 : 2.0);
        this.func_189654_d(true);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityArrowFlux.EMPOWERED, (Object)false);
    }
    
    protected void func_184549_a(final RayTraceResult traceResult) {
        final Entity entity = traceResult.field_72308_g;
        if (entity != null) {
            int i = MathHelper.func_76143_f(MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y) * this.field_70255_ao);
            if (this.func_70241_g()) {
                i += this.field_70146_Z.nextInt(i / 2 + 2);
            }
            DamageSource damagesource;
            if (this.field_70250_c == null) {
                damagesource = (DamageSource)DamageHelper.FLUX;
            }
            else {
                damagesource = DamageHelper.causeEntityFluxDamage("arrow", this.field_70250_c);
            }
            if (this.func_70027_ad() && !(entity instanceof EntityEnderman)) {
                entity.func_70015_d(5);
            }
            if (entity.func_70097_a(damagesource, (float)i)) {
                if (entity instanceof EntityLivingBase) {
                    final EntityLivingBase entitylivingbase = (EntityLivingBase)entity;
                    if (this.field_70256_ap > 0) {
                        final float f1 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                        if (f1 > 0.0f) {
                            entitylivingbase.func_70024_g(this.field_70159_w * this.field_70256_ap * 0.6000000238418579 / f1, 0.1, this.field_70179_y * this.field_70256_ap * 0.6000000238418579 / f1);
                        }
                    }
                    if (this.field_70250_c instanceof EntityLivingBase) {
                        EnchantmentHelper.func_151384_a(entitylivingbase, this.field_70250_c);
                        EnchantmentHelper.func_151385_b((EntityLivingBase)this.field_70250_c, (Entity)entitylivingbase);
                    }
                    this.func_184548_a(entitylivingbase);
                    if (this.field_70250_c != null && entitylivingbase != this.field_70250_c && entitylivingbase instanceof EntityPlayer && this.field_70250_c instanceof EntityPlayerMP) {
                        ((EntityPlayerMP)this.field_70250_c).field_71135_a.func_147359_a((Packet)new SPacketChangeGameState(6, 0.0f));
                    }
                }
                this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
                if (!(entity instanceof EntityEnderman)) {
                    this.func_70106_y();
                }
            }
            else {
                this.field_70159_w *= -0.10000000149011612;
                this.field_70181_x *= -0.10000000149011612;
                this.field_70179_y *= -0.10000000149011612;
                this.field_70177_z += 180.0f;
                this.field_70126_B += 180.0f;
                this.field_70257_an = 0;
                if (!this.field_70170_p.field_72995_K && this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y < 0.0010000000474974513) {
                    if (this.field_70251_a == EntityArrow.PickupStatus.ALLOWED) {
                        this.func_70099_a(this.func_184550_j(), 0.1f);
                    }
                    this.func_70106_y();
                }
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
        if (!this.field_70170_p.field_72995_K && this.empowered) {
            this.field_70170_p.func_72876_a(this.field_70250_c, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0f + (this.func_70241_g() ? (2.0f + this.field_70146_Z.nextFloat()) : 0.0f), RAProps.explosionsDestroyBlocks);
        }
        this.func_70106_y();
    }
    
    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K) {
            this.func_70052_a(6, this.func_184202_aL());
        }
        this.func_70030_z();
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final float f = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
            this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)f) * 57.29577951308232);
            this.field_70126_B = this.field_70177_z;
            this.field_70127_C = this.field_70125_A;
        }
        final BlockPos blockpos = new BlockPos(this.field_145791_d, this.field_145792_e, this.field_145789_f);
        final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
        if (iblockstate.func_185904_a() != Material.field_151579_a) {
            final AxisAlignedBB axisalignedbb = iblockstate.func_185890_d((IBlockAccess)this.field_70170_p, blockpos);
            if (axisalignedbb != Block.field_185506_k && axisalignedbb.func_186670_a(blockpos).func_72318_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v))) {
                this.field_70254_i = true;
            }
        }
        if (this.field_70249_b > 0) {
            --this.field_70249_b;
        }
        if (this.field_70254_i) {
            this.func_70106_y();
        }
        else {
            this.field_184552_b = 0;
            ++this.field_70257_an;
            Vec3d vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult traceResult = this.field_70170_p.func_147447_a(vec3d1, vec3d2, false, true, false);
            vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            if (traceResult != null) {
                vec3d2 = new Vec3d(traceResult.field_72307_f.field_72450_a, traceResult.field_72307_f.field_72448_b, traceResult.field_72307_f.field_72449_c);
            }
            final Entity entity = this.func_184551_a(vec3d1, vec3d2);
            if (entity != null) {
                traceResult = new RayTraceResult(entity);
            }
            if (traceResult != null && traceResult.field_72308_g instanceof EntityPlayer) {
                final EntityPlayer entityplayer = (EntityPlayer)traceResult.field_72308_g;
                if (this.field_70250_c instanceof EntityPlayer && !((EntityPlayer)this.field_70250_c).func_96122_a(entityplayer)) {
                    traceResult = null;
                }
            }
            if (traceResult != null) {
                this.func_184549_a(traceResult);
            }
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
            this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)f2) * 57.29577951308232);
            while (this.field_70125_A - this.field_70127_C < -180.0f) {
                this.field_70127_C -= 360.0f;
            }
            while (this.field_70125_A - this.field_70127_C >= 180.0f) {
                this.field_70127_C += 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70126_B -= 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70126_B += 360.0f;
            }
            this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
            this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
            if (this.func_70090_H()) {
                for (int i = 0; i < 4; ++i) {
                    this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * 0.25, this.field_70163_u - this.field_70181_x * 0.25, this.field_70161_v - this.field_70179_y * 0.25, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                }
                this.field_70159_w *= 0.6;
                this.field_70181_x *= 0.6;
                this.field_70179_y *= 0.6;
            }
            if (this.func_70026_G()) {
                this.func_70066_B();
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_145775_I();
        }
        if (this.field_70170_p.field_72995_K) {
            this.spawnParticles(this.empowered ? 8 : 2);
        }
        if (this.field_70257_an >= 100) {
            if (!this.field_70170_p.field_72995_K && this.empowered) {
                this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0f + (this.func_70241_g() ? (2.0f + this.field_70146_Z.nextFloat()) : 0.0f), RAProps.explosionsDestroyBlocks);
            }
            this.func_70106_y();
        }
    }
    
    public void spawnParticles(final int particleCount) {
        if (particleCount > 0) {
            for (int i = 0; i < particleCount; ++i) {
                this.func_130014_f_().func_175688_a(EnumParticleTypes.REDSTONE, this.field_70165_t + (this.field_70146_Z.nextDouble() - 0.5) * this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * this.field_70131_O, this.field_70161_v + (this.field_70146_Z.nextDouble() - 0.5) * this.field_70130_N, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public void func_184547_a(final Entity shooter, final float pitch, final float yaw, final float roll, final float velocity, final float inaccuracy) {
        super.func_184547_a(shooter, pitch, yaw, roll, Math.max(0.5f, velocity), inaccuracy);
    }
    
    protected ItemStack func_184550_j() {
        return ItemStack.field_190927_a;
    }
    
    @Nullable
    protected Entity func_184551_a(final Vec3d start, final Vec3d end) {
        return ServerHelper.isClientWorld(this.field_70170_p) ? null : super.func_184551_a(start, end);
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.empowered = nbt.func_74767_n("Empowered");
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74757_a("Empowered", this.empowered);
    }
    
    static {
        EntityArrowFlux.EMPOWERED = (DataParameter<Boolean>)EntityDataManager.func_187226_a((Class)EntityArrowFlux.class, DataSerializers.field_187198_h);
    }
}
