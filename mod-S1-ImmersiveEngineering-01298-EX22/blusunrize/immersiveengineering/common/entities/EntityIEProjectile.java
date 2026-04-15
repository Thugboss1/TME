// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.block.Block;
import net.minecraft.entity.projectile.EntityArrow;

public abstract class EntityIEProjectile extends EntityArrow
{
    protected int blockX;
    protected int blockY;
    protected int blockZ;
    protected Block inBlock;
    protected int inMeta;
    public boolean field_70254_i;
    public int field_70252_j;
    public int field_70257_an;
    private int tickLimit;
    private static final DataParameter<String> dataMarker_shooter;
    
    public EntityIEProjectile(final World world) {
        super(world);
        this.blockX = -1;
        this.blockY = -1;
        this.blockZ = -1;
        this.tickLimit = 40;
        this.func_70105_a(0.125f, 0.125f);
        this.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    public EntityIEProjectile(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az) {
        super(world);
        this.blockX = -1;
        this.blockY = -1;
        this.blockZ = -1;
        this.tickLimit = 40;
        this.func_70105_a(0.125f, 0.125f);
        this.func_70012_b(x, y, z, this.field_70177_z, this.field_70125_A);
        this.func_70107_b(x, y, z);
        this.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    public EntityIEProjectile(final World world, final EntityLivingBase living, final double ax, final double ay, final double az) {
        super(world);
        this.blockX = -1;
        this.blockY = -1;
        this.blockZ = -1;
        this.tickLimit = 40;
        this.func_70105_a(0.125f, 0.125f);
        this.func_70012_b(living.field_70165_t, living.field_70163_u + living.func_70047_e(), living.field_70161_v, living.field_70177_z, living.field_70125_A);
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        this.field_70159_w = ax;
        this.field_70181_x = ay;
        this.field_70179_y = az;
        this.field_70250_c = (Entity)living;
        this.setShooterSynced();
        this.func_70186_c(this.field_70159_w, this.field_70181_x, this.field_70179_y, 3.0f, 1.0f);
        this.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityIEProjectile.dataMarker_shooter, (Object)"");
    }
    
    public void setTickLimit(final int limit) {
        this.tickLimit = limit;
    }
    
    public void setShooterSynced() {
        this.field_70180_af.func_187227_b((DataParameter)EntityIEProjectile.dataMarker_shooter, (Object)this.field_70250_c.func_70005_c_());
    }
    
    public EntityLivingBase getShooterSynced() {
        final String s = (String)this.field_70180_af.func_187225_a((DataParameter)EntityIEProjectile.dataMarker_shooter);
        if (s != null) {
            return (EntityLivingBase)this.field_70170_p.func_72924_a(s);
        }
        return null;
    }
    
    public Entity getShooter() {
        return this.field_70250_c;
    }
    
    protected ItemStack func_184550_j() {
        return ItemStack.field_190927_a;
    }
    
    public void func_70071_h_() {
        if (this.getShooter() == null && this.field_70170_p.field_72995_K) {
            this.field_70250_c = (Entity)this.getShooterSynced();
        }
        this.func_70030_z();
        final BlockPos blockpos = new BlockPos(this.blockX, this.blockY, this.blockZ);
        final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
        final Block block = iblockstate.func_177230_c();
        if (iblockstate.func_185904_a() != Material.field_151579_a) {
            final AxisAlignedBB axisalignedbb = block.func_180646_a(iblockstate, (IBlockAccess)this.field_70170_p, blockpos);
            if (axisalignedbb != null && axisalignedbb.func_72318_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v))) {
                this.field_70254_i = true;
            }
        }
        if (this.field_70254_i) {
            final int j = block.func_176201_c(iblockstate);
            if (block == this.inBlock && j == this.inMeta) {
                ++this.field_70252_j;
                if (this.field_70252_j >= this.getMaxTicksInGround()) {
                    this.func_70106_y();
                }
            }
            else {
                this.field_70254_i = false;
                this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70252_j = 0;
                this.field_70257_an = 0;
            }
        }
        else {
            ++this.field_70257_an;
            if (this.field_70257_an >= this.tickLimit) {
                this.func_70106_y();
                return;
            }
            Vec3d currentPos = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d nextPos = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult mop = this.field_70170_p.func_147447_a(currentPos, nextPos, false, true, false);
            currentPos = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            if (mop != null) {
                nextPos = new Vec3d(mop.field_72307_f.field_72450_a, mop.field_72307_f.field_72448_b, mop.field_72307_f.field_72449_c);
            }
            else {
                nextPos = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            }
            if (mop == null || mop.field_72308_g == null) {
                Entity entity = null;
                final List list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0), e -> e.func_70067_L());
                double d0 = 0.0;
                for (int i = 0; i < list.size(); ++i) {
                    final Entity entity2 = list.get(i);
                    if (entity2.func_70067_L() && (!entity2.func_70028_i(this.field_70250_c) || this.field_70257_an > 5)) {
                        final float f = 0.3f;
                        final AxisAlignedBB axisalignedbb2 = entity2.func_174813_aQ().func_72314_b((double)f, (double)f, (double)f);
                        final RayTraceResult movingobjectposition1 = axisalignedbb2.func_72327_a(currentPos, nextPos);
                        if (movingobjectposition1 != null) {
                            final double d2 = currentPos.func_72438_d(movingobjectposition1.field_72307_f);
                            if (d2 < d0 || d0 == 0.0) {
                                entity = entity2;
                                d0 = d2;
                            }
                        }
                    }
                }
                if (entity != null) {
                    mop = new RayTraceResult(entity);
                }
            }
            if (mop != null) {
                if (!this.func_70027_ad() && this.canIgnite() && mop.field_72308_g != null && mop.field_72308_g.func_70027_ad()) {
                    this.func_70015_d(3);
                }
                if (mop.field_72308_g != null) {
                    boolean allowHit = true;
                    if (this.field_70250_c instanceof EntityPlayer && mop.field_72308_g instanceof EntityPlayer) {
                        allowHit = (((EntityPlayer)this.field_70250_c).func_96122_a((EntityPlayer)mop.field_72308_g) || this.allowFriendlyFire((EntityPlayer)mop.field_72308_g));
                    }
                    if (allowHit) {
                        this.onImpact(mop);
                    }
                    this.func_70106_y();
                }
                else if (mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                    this.onImpact(mop);
                    this.blockX = mop.func_178782_a().func_177958_n();
                    this.blockY = mop.func_178782_a().func_177956_o();
                    this.blockZ = mop.func_178782_a().func_177952_p();
                    final IBlockState state = this.field_70170_p.func_180495_p(mop.func_178782_a());
                    this.inBlock = state.func_177230_c();
                    this.inMeta = this.inBlock.func_176201_c(state);
                    this.field_70159_w = mop.field_72307_f.field_72450_a - this.field_70165_t;
                    this.field_70181_x = mop.field_72307_f.field_72448_b - this.field_70163_u;
                    this.field_70179_y = mop.field_72307_f.field_72449_c - this.field_70161_v;
                    final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
                    this.field_70165_t -= this.field_70159_w / f2 * 0.05000000074505806;
                    this.field_70163_u -= this.field_70181_x / f2 * 0.05000000074505806;
                    this.field_70161_v -= this.field_70179_y / f2 * 0.05000000074505806;
                    this.field_70254_i = true;
                    if (this.inBlock.func_149688_o(state) != Material.field_151579_a) {
                        this.inBlock.func_180634_a(this.field_70170_p, mop.func_178782_a(), state, (Entity)this);
                    }
                }
            }
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            final float motion = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / 3.141592653589793);
            this.field_70125_A = (float)(Math.atan2(this.field_70181_x, motion) * 180.0 / 3.141592653589793);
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
            float movementDecay = this.getMotionDecayFactor();
            if (this.func_70090_H()) {
                for (int k = 0; k < 4; ++k) {
                    final float f3 = 0.25f;
                    this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * f3, this.field_70163_u - this.field_70181_x * f3, this.field_70161_v - this.field_70179_y * f3, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                }
                movementDecay *= 0.8f;
            }
            this.field_70159_w *= movementDecay;
            this.field_70181_x *= movementDecay;
            this.field_70179_y *= movementDecay;
            this.field_70181_x -= this.getGravity();
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_145775_I();
        }
    }
    
    public void func_70100_b_(final EntityPlayer p_70100_1_) {
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double p_70112_1_) {
        double d1 = this.func_174813_aQ().func_72320_b() * 4.0;
        d1 *= 64.0;
        return p_70112_1_ < d1 * d1;
    }
    
    public double getGravity() {
        return 0.05000000074505806;
    }
    
    public boolean canIgnite() {
        return false;
    }
    
    public int getMaxTicksInGround() {
        return 100;
    }
    
    public abstract void onImpact(final RayTraceResult p0);
    
    protected abstract boolean allowFriendlyFire(final EntityPlayer p0);
    
    protected float getMotionDecayFactor() {
        return 0.99f;
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74777_a("xTile", (short)this.blockX);
        nbt.func_74777_a("yTile", (short)this.blockY);
        nbt.func_74777_a("zTile", (short)this.blockZ);
        nbt.func_74774_a("inTile", (byte)Block.func_149682_b(this.inBlock));
        nbt.func_74774_a("inMeta", (byte)this.inMeta);
        nbt.func_74774_a("inGround", (byte)(byte)(this.field_70254_i ? 1 : 0));
        if (this.field_70250_c != null) {
            nbt.func_74778_a("shootingEntity", this.field_70250_c.func_70005_c_());
        }
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.blockX = nbt.func_74765_d("xTile");
        this.blockY = nbt.func_74765_d("yTile");
        this.blockZ = nbt.func_74765_d("zTile");
        this.inBlock = Block.func_149729_e(nbt.func_74771_c("inTile") & 0xFF);
        this.field_70254_i = (nbt.func_74771_c("inGround") == 1);
        if (this.field_70170_p != null) {
            this.field_70250_c = (Entity)this.field_70170_p.func_72924_a(nbt.func_74779_i("shootingEntity"));
        }
    }
    
    public boolean func_70097_a(final DamageSource p_70097_1_, final float p_70097_2_) {
        return false;
    }
    
    static {
        dataMarker_shooter = EntityDataManager.func_187226_a((Class)EntityIEProjectile.class, DataSerializers.field_187194_d);
    }
}
