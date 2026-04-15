// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.entities;

import com.google.common.base.Predicates;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.entity.monster.EntityEnderman;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChangeGameState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.MoverType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.entity.projectile.EntityArrow;

public class EntityMagicArrow extends EntityArrow
{
    private static final Predicate<Entity> ARROW_TARGETS;
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    private int inData;
    private int knockbackStrength;
    private int ticksInGround;
    private int ticksInAir;
    
    public EntityMagicArrow(final World world) {
        super(world);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.func_70239_b(2.0);
        this.field_70178_ae = true;
        this.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    public EntityMagicArrow(final World world, final double x, final double y, final double z) {
        this(world);
        this.func_70107_b(x, y, z);
    }
    
    public EntityMagicArrow(final World world, final EntityLivingBase shooter) {
        this(world, shooter.field_70165_t, shooter.field_70163_u + shooter.func_70047_e() - 0.1, shooter.field_70161_v);
        this.field_70250_c = (Entity)shooter;
    }
    
    public void func_70186_c(double x, double y, double z, final float velocity, final float inaccuracy) {
        final float f = MathHelper.func_76133_a(x * x + y * y + z * z);
        x /= f;
        y /= f;
        z /= f;
        x += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        y += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        z += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * inaccuracy;
        x *= velocity;
        y *= velocity;
        z *= velocity;
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        final float f2 = MathHelper.func_76133_a(x * x + z * z);
        this.field_70177_z = (float)(MathHelper.func_181159_b(x, z) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b(y, (double)f2) * 57.29577951308232);
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
        this.ticksInGround = 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70016_h(final double x, final double y, final double z) {
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final float f = MathHelper.func_76133_a(x * x + z * z);
            this.field_70125_A = (float)(MathHelper.func_181159_b(y, (double)f) * 57.29577951308232);
            this.field_70177_z = (float)(MathHelper.func_181159_b(x, z) * 57.29577951308232);
            this.field_70127_C = this.field_70125_A;
            this.field_70126_B = this.field_70177_z;
            this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
            this.ticksInGround = 0;
        }
    }
    
    public void func_70091_d(final MoverType type, final double x, final double y, final double z) {
        super.func_70091_d(type, x, y, z);
        if (this.field_70254_i) {
            this.xTile = MathHelper.func_76128_c(this.field_70165_t);
            this.yTile = MathHelper.func_76128_c(this.field_70163_u);
            this.zTile = MathHelper.func_76128_c(this.field_70161_v);
        }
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
        final BlockPos blockpos = new BlockPos(this.xTile, this.yTile, this.zTile);
        final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
        final Block block = iblockstate.func_177230_c();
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
            final int j = block.func_176201_c(iblockstate);
            if ((block != this.inTile || j != this.inData) && !this.field_70170_p.func_184143_b(this.func_174813_aQ().func_186662_g(0.05))) {
                this.field_70254_i = false;
                this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
                this.ticksInGround = 0;
                this.ticksInAir = 0;
            }
            else {
                ++this.ticksInGround;
                if (this.ticksInGround >= 1) {
                    if (this.field_70170_p.field_72995_K) {
                        this.createHitParticles();
                    }
                    this.func_70106_y();
                }
            }
            ++this.field_184552_b;
        }
        else {
            this.field_184552_b = 0;
            ++this.ticksInAir;
            Vec3d vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult raytraceresult = this.field_70170_p.func_147447_a(vec3d1, vec3d2, false, true, false);
            vec3d1 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            if (raytraceresult != null) {
                vec3d2 = new Vec3d(raytraceresult.field_72307_f.field_72450_a, raytraceresult.field_72307_f.field_72448_b, raytraceresult.field_72307_f.field_72449_c);
            }
            final Entity entity = this.func_184551_a(vec3d1, vec3d2);
            if (entity != null) {
                raytraceresult = new RayTraceResult(entity);
            }
            if (raytraceresult != null && raytraceresult.field_72308_g instanceof EntityPlayer) {
                final EntityPlayer entityplayer = (EntityPlayer)raytraceresult.field_72308_g;
                if (this.field_70250_c instanceof EntityPlayer && !((EntityPlayer)this.field_70250_c).func_96122_a(entityplayer)) {
                    raytraceresult = null;
                }
            }
            if (raytraceresult != null && !ForgeEventFactory.onProjectileImpact((EntityArrow)this, raytraceresult)) {
                this.func_184549_a(raytraceresult);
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
            float f3 = 0.99f;
            final float f4 = 0.05f;
            if (this.func_70090_H()) {
                for (int i = 0; i < 4; ++i) {
                    final float f5 = 0.25f;
                    this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * 0.25, this.field_70163_u - this.field_70181_x * 0.25, this.field_70161_v - this.field_70179_y * 0.25, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                }
                f3 = 0.6f;
            }
            if (this.func_70026_G()) {
                this.func_70066_B();
            }
            this.field_70159_w *= f3;
            this.field_70181_x *= f3;
            this.field_70179_y *= f3;
            if (!this.func_189652_ae()) {
                this.field_70181_x -= 0.05000000074505806;
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_145775_I();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void createHitParticles() {
        final int p = this.field_70146_Z.nextInt(7) + 9;
        for (int i = 0; i < 9; ++i) {
            final FXGeneric fb = new FXGeneric(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian() * 0.05, this.field_70146_Z.nextGaussian() * 0.05, this.field_70146_Z.nextGaussian() * 0.05);
            fb.func_187114_a(15 + this.field_70146_Z.nextInt(20));
            if (this.func_70241_g()) {
                fb.func_70538_b(1.0f, 0.2f, 0.6f);
            }
            else {
                fb.func_70538_b(1.0f, 0.2f, 0.8f);
            }
            fb.func_82338_g(0.5f);
            fb.setGridSize(64);
            fb.setParticles(264, 8, 1);
            fb.setScale(new float[] { 3.0f, 1.0f });
            fb.setLayer(0);
            fb.setSlowDown(1.0);
            fb.setGravity(0.1f);
            fb.setWind(0.001);
            ParticleEngine.addEffect(this.field_70170_p, (Particle)fb);
        }
    }
    
    protected void func_184549_a(final RayTraceResult raytraceResultIn) {
        final Entity entity = raytraceResultIn.field_72308_g;
        if (entity != null) {
            final float f = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            int i = MathHelper.func_76143_f(f * this.func_70242_d());
            if (this.func_70241_g()) {
                i += this.field_70146_Z.nextInt(i / 3 + 1);
            }
            DamageSource damagesource;
            if (this.field_70250_c == null) {
                damagesource = DamageSource.func_76354_b((Entity)this, (Entity)this);
            }
            else {
                damagesource = DamageSource.func_76354_b((Entity)this, this.field_70250_c);
            }
            if (entity.func_70097_a(damagesource, (float)i)) {
                if (entity instanceof EntityLivingBase) {
                    final EntityLivingBase entitylivingbase = (EntityLivingBase)entity;
                    if (this.knockbackStrength > 0) {
                        final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                        if (f2 > 0.0f) {
                            entitylivingbase.func_70024_g(this.field_70159_w * this.knockbackStrength * 0.6000000238418579 / f2, 0.1, this.field_70179_y * this.knockbackStrength * 0.6000000238418579 / f2);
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
                this.func_184185_a(SoundsTC.zap, 0.75f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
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
                this.ticksInAir = 0;
                if (!this.field_70170_p.field_72995_K && this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y < 0.0010000000474974513) {
                    this.func_70106_y();
                }
            }
        }
        else {
            final BlockPos blockpos = raytraceResultIn.func_178782_a();
            this.xTile = blockpos.func_177958_n();
            this.yTile = blockpos.func_177956_o();
            this.zTile = blockpos.func_177952_p();
            final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
            this.inTile = iblockstate.func_177230_c();
            this.inData = this.inTile.func_176201_c(iblockstate);
            this.field_70159_w = (float)(raytraceResultIn.field_72307_f.field_72450_a - this.field_70165_t);
            this.field_70181_x = (float)(raytraceResultIn.field_72307_f.field_72448_b - this.field_70163_u);
            this.field_70179_y = (float)(raytraceResultIn.field_72307_f.field_72449_c - this.field_70161_v);
            final float f3 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            this.field_70165_t -= this.field_70159_w / f3 * 0.05000000074505806;
            this.field_70163_u -= this.field_70181_x / f3 * 0.05000000074505806;
            this.field_70161_v -= this.field_70179_y / f3 * 0.05000000074505806;
            this.func_184185_a(SoundsTC.zap, 0.75f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
            this.field_70254_i = true;
            this.field_70249_b = 7;
            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                this.inTile.func_180634_a(this.field_70170_p, blockpos, iblockstate, (Entity)this);
            }
        }
    }
    
    @Nullable
    protected Entity func_184551_a(final Vec3d start, final Vec3d end) {
        Entity entity = null;
        final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0), (Predicate)EntityMagicArrow.ARROW_TARGETS);
        double d0 = 0.0;
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity2 = list.get(i);
            if (entity2 != this.field_70250_c || this.ticksInAir >= 5) {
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
    
    public void func_70240_a(final int knockbackStrengthIn) {
        super.func_70240_a(knockbackStrengthIn);
        this.knockbackStrength = knockbackStrengthIn;
    }
    
    protected ItemStack func_184550_j() {
        return ItemStack.field_190927_a;
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        compound.func_74768_a("xTile", this.xTile);
        compound.func_74768_a("yTile", this.yTile);
        compound.func_74768_a("zTile", this.zTile);
        compound.func_74777_a("life", (short)this.ticksInGround);
        final ResourceLocation resourcelocation = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.inTile);
        compound.func_74778_a("inTile", (resourcelocation == null) ? "" : resourcelocation.toString());
        compound.func_74774_a("inData", (byte)this.inData);
        compound.func_74774_a("shake", (byte)this.field_70249_b);
        compound.func_74774_a("inGround", (byte)(byte)(this.field_70254_i ? 1 : 0));
        compound.func_74774_a("pickup", (byte)this.field_70251_a.ordinal());
        compound.func_74780_a("damage", this.func_70242_d());
        compound.func_74757_a("crit", this.func_70241_g());
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        this.xTile = compound.func_74762_e("xTile");
        this.yTile = compound.func_74762_e("yTile");
        this.zTile = compound.func_74762_e("zTile");
        this.ticksInGround = compound.func_74765_d("life");
        if (compound.func_150297_b("inTile", 8)) {
            this.inTile = Block.func_149684_b(compound.func_74779_i("inTile"));
        }
        else {
            this.inTile = Block.func_149729_e(compound.func_74771_c("inTile") & 0xFF);
        }
        this.inData = (compound.func_74771_c("inData") & 0xFF);
        this.field_70249_b = (compound.func_74771_c("shake") & 0xFF);
        this.field_70254_i = (compound.func_74771_c("inGround") == 1);
        if (compound.func_150297_b("damage", 99)) {
            this.func_70239_b(compound.func_74769_h("damage"));
        }
        if (compound.func_150297_b("pickup", 99)) {
            this.field_70251_a = EntityArrow.PickupStatus.func_188795_a((int)compound.func_74771_c("pickup"));
        }
        else if (compound.func_150297_b("player", 99)) {
            this.field_70251_a = (compound.func_74767_n("player") ? EntityArrow.PickupStatus.ALLOWED : EntityArrow.PickupStatus.DISALLOWED);
        }
        this.func_70243_d(compound.func_74767_n("crit"));
    }
    
    static {
        ARROW_TARGETS = Predicates.and(new Predicate[] { EntitySelectors.field_180132_d, EntitySelectors.field_94557_a, (Predicate)new Predicate<Entity>() {
                public boolean apply(@Nullable final Entity p_apply_1_) {
                    return p_apply_1_.func_70067_L();
                }
            } });
    }
}
