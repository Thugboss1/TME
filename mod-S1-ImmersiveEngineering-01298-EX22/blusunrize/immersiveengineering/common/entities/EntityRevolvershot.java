// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageBirthdayParty;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityAgeable;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;

public class EntityRevolvershot extends Entity
{
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    private int inData;
    private boolean inGround;
    public EntityLivingBase shootingEntity;
    private int ticksInGround;
    private int ticksInAir;
    private float movementDecay;
    private float gravity;
    private int tickLimit;
    String bulletType;
    public boolean bulletElectro;
    public ItemStack bulletPotion;
    private static final DataParameter<String> dataMarker_shooter;
    
    public EntityRevolvershot(final World world) {
        super(world);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.movementDecay = 0.0f;
        this.gravity = 0.0f;
        this.tickLimit = 40;
        this.bulletElectro = false;
        this.bulletPotion = ItemStack.field_190927_a;
        this.func_70105_a(0.125f, 0.125f);
    }
    
    public EntityRevolvershot(final World world, final double x, final double y, final double z, final double ax, final double ay, final double az, final BulletHandler.IBullet type) {
        super(world);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.movementDecay = 0.0f;
        this.gravity = 0.0f;
        this.tickLimit = 40;
        this.bulletElectro = false;
        this.bulletPotion = ItemStack.field_190927_a;
        this.func_70105_a(0.125f, 0.125f);
        this.func_70012_b(x, y, z, this.field_70177_z, this.field_70125_A);
        this.func_70107_b(x, y, z);
        this.bulletType = BulletHandler.findRegistryName(type);
    }
    
    public EntityRevolvershot(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final BulletHandler.IBullet type, final ItemStack stack) {
        this(world, living, ax, ay, az, BulletHandler.findRegistryName(type), stack);
    }
    
    public EntityRevolvershot(final World world, final EntityLivingBase living, final double ax, final double ay, final double az, final String type, final ItemStack stack) {
        super(world);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.movementDecay = 0.0f;
        this.gravity = 0.0f;
        this.tickLimit = 40;
        this.bulletElectro = false;
        this.bulletPotion = ItemStack.field_190927_a;
        this.shootingEntity = living;
        this.setShooterSynced();
        this.func_70105_a(0.125f, 0.125f);
        this.func_70012_b(living.field_70165_t + ax, living.field_70163_u + living.func_70047_e() + ay, living.field_70161_v + az, living.field_70177_z, living.field_70125_A);
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        this.bulletType = type;
    }
    
    public void setTickLimit(final int limit) {
        this.tickLimit = limit;
    }
    
    public void setMovementDecay(final float f) {
        this.movementDecay = f;
    }
    
    public void setGravity(final float f) {
        this.gravity = f;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double p_70112_1_) {
        double d1 = this.func_174813_aQ().func_72320_b() * 4.0;
        d1 *= 64.0;
        return p_70112_1_ < d1 * d1;
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityRevolvershot.dataMarker_shooter, (Object)"");
    }
    
    public void setShooterSynced() {
        this.field_70180_af.func_187227_b((DataParameter)EntityRevolvershot.dataMarker_shooter, (Object)this.shootingEntity.func_70005_c_());
    }
    
    public EntityLivingBase getShooterSynced() {
        return (EntityLivingBase)this.field_70170_p.func_72924_a((String)this.field_70180_af.func_187225_a((DataParameter)EntityRevolvershot.dataMarker_shooter));
    }
    
    public Entity getShooter() {
        return (Entity)this.shootingEntity;
    }
    
    public void func_70071_h_() {
        if (this.getShooter() == null && this.field_70170_p.field_72995_K) {
            this.shootingEntity = this.getShooterSynced();
        }
        if (!this.field_70170_p.field_72995_K && this.shootingEntity != null && this.shootingEntity.field_70128_L) {
            this.func_70106_y();
        }
        else {
            final BlockPos blockpos = new BlockPos(this.xTile, this.yTile, this.zTile);
            final IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
            final Block block = iblockstate.func_177230_c();
            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                final AxisAlignedBB axisalignedbb = iblockstate.func_185890_d((IBlockAccess)this.field_70170_p, blockpos);
                if (axisalignedbb != null && axisalignedbb.func_72318_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v))) {
                    this.inGround = true;
                }
            }
            super.func_70071_h_();
            if (this.inGround) {
                final int j = block.func_176201_c(iblockstate);
                if (block == this.inTile && j == this.inData) {
                    ++this.ticksInGround;
                    if (this.ticksInGround >= 1200) {
                        this.func_70106_y();
                    }
                }
                else {
                    this.inGround = false;
                    this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
                    this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
                    this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
                    this.ticksInGround = 0;
                    this.ticksInAir = 0;
                }
            }
            else {
                ++this.ticksInAir;
            }
            if (this.ticksInAir >= this.tickLimit) {
                this.onExpire();
                this.func_70106_y();
                return;
            }
            Vec3d vec3 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d vec4 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult movingobjectposition = this.field_70170_p.func_72933_a(vec3, vec4);
            vec3 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            vec4 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            if (movingobjectposition != null) {
                vec4 = new Vec3d(movingobjectposition.field_72307_f.field_72450_a, movingobjectposition.field_72307_f.field_72448_b, movingobjectposition.field_72307_f.field_72449_c);
            }
            Entity entity = null;
            final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72317_d(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0));
            double d0 = 0.0;
            for (int i = 0; i < list.size(); ++i) {
                final Entity entity2 = list.get(i);
                if (entity2.func_70067_L() && !entity2.func_70028_i((Entity)this.shootingEntity)) {
                    final float f = 0.3f;
                    final AxisAlignedBB axisalignedbb2 = entity2.func_174813_aQ().func_186662_g((double)f);
                    final RayTraceResult movingobjectposition2 = axisalignedbb2.func_72327_a(vec3, vec4);
                    if (movingobjectposition2 != null) {
                        final double d2 = vec3.func_72438_d(movingobjectposition2.field_72307_f);
                        if (d2 < d0 || d0 == 0.0) {
                            entity = entity2;
                            d0 = d2;
                        }
                    }
                }
            }
            if (entity != null) {
                movingobjectposition = new RayTraceResult(entity);
            }
            if (movingobjectposition != null) {
                this.onImpact(movingobjectposition);
            }
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * 180.0 / 3.141592653589793) + 90.0f;
            this.field_70125_A = (float)(Math.atan2(f2, this.field_70181_x) * 180.0 / 3.141592653589793) - 90.0f;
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
            float decay = this.movementDecay;
            if (this.func_70090_H()) {
                final float f3 = 0.25f;
                for (int k = 0; k < 4; ++k) {
                    this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * f3, this.field_70163_u - this.field_70181_x * f3, this.field_70161_v - this.field_70179_y * f3, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                }
                decay *= (float)0.6;
            }
            if (decay != 0.0f) {
                this.field_70159_w *= decay;
                this.field_70181_x *= decay;
                this.field_70179_y *= decay;
            }
            if (this.gravity != 0.0f) {
                this.field_70181_x -= this.gravity;
            }
            if (this.field_70173_aa % 4 == 0) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
    }
    
    protected void onImpact(final RayTraceResult mop) {
        boolean headshot = false;
        if (mop.field_72308_g instanceof EntityLivingBase) {
            headshot = Utils.isVecInEntityHead((EntityLivingBase)mop.field_72308_g, new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v));
        }
        if (this.bulletType != null) {
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(this.bulletType);
            if (bullet != null) {
                bullet.onHitTarget(this.field_70170_p, mop, this.shootingEntity, this, headshot);
            }
            if (headshot && mop.field_72308_g instanceof EntityAgeable && ((EntityAgeable)mop.field_72308_g).func_70631_g_() && ((EntityLivingBase)mop.field_72308_g).func_110143_aJ() <= 0.0f) {
                if (this.shootingEntity instanceof EntityPlayer) {
                    Utils.unlockIEAdvancement((EntityPlayer)this.shootingEntity, "main/secret_birthdayparty");
                }
                this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, IESounds.birthdayParty, SoundCategory.PLAYERS, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
                ImmersiveEngineering.packetHandler.sendToDimension((IMessage)new MessageBirthdayParty((EntityLivingBase)mop.field_72308_g), this.field_70170_p.field_73011_w.getDimension());
            }
        }
        if (!this.field_70170_p.field_72995_K) {
            this.secondaryImpact(mop);
        }
        if (mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            final IBlockState state = this.field_70170_p.func_180495_p(mop.func_178782_a());
            if (state.func_177230_c().func_149688_o(state) != Material.field_151579_a) {
                state.func_177230_c().func_180634_a(this.field_70170_p, mop.func_178782_a(), state, (Entity)this);
            }
        }
        this.func_70106_y();
    }
    
    public void secondaryImpact(final RayTraceResult mop) {
        if (this.bulletElectro && mop.field_72308_g instanceof EntityLivingBase) {
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(this.bulletType);
            final float percentualDrain = 0.15f / ((bullet == null) ? 1 : bullet.getProjectileCount((this.shootingEntity instanceof EntityPlayer) ? this.shootingEntity : null));
            ((EntityLivingBase)mop.field_72308_g).func_70690_d(new PotionEffect(MobEffects.field_76421_d, 15, 4));
            for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                final ItemStack stack = ((EntityLivingBase)mop.field_72308_g).func_184582_a(slot);
                if (EnergyHelper.isFluxItem(stack) && EnergyHelper.getEnergyStored(stack) > 0) {
                    int actualDrain;
                    for (int drain = (int)Math.max((float)EnergyHelper.getEnergyStored(stack), EnergyHelper.getMaxEnergyStored(stack) * percentualDrain), hasDrained = 0; hasDrained < drain; hasDrained += actualDrain) {
                        actualDrain = EnergyHelper.forceExtractFlux(stack, drain, false);
                        if (actualDrain <= 0) {
                            break;
                        }
                    }
                }
            }
        }
    }
    
    public void onExpire() {
    }
    
    protected float getMotionFactor() {
        return 0.95f;
    }
    
    protected void func_70014_b(final NBTTagCompound nbt) {
        nbt.func_74777_a("xTile", (short)this.xTile);
        nbt.func_74777_a("yTile", (short)this.yTile);
        nbt.func_74777_a("zTile", (short)this.zTile);
        nbt.func_74774_a("inTile", (byte)Block.func_149682_b(this.inTile));
        nbt.func_74768_a("inData", this.inData);
        nbt.func_74774_a("inGround", (byte)(byte)(this.inGround ? 1 : 0));
        nbt.func_74782_a("direction", (NBTBase)this.func_70087_a(new double[] { this.field_70159_w, this.field_70181_x, this.field_70179_y }));
        nbt.func_74778_a("bulletType", this.bulletType);
        if (!this.bulletPotion.func_190926_b()) {
            nbt.func_74782_a("bulletPotion", (NBTBase)this.bulletPotion.func_77955_b(new NBTTagCompound()));
        }
        if (this.shootingEntity != null) {
            nbt.func_74778_a("shootingEntity", this.shootingEntity.func_70005_c_());
        }
    }
    
    protected void func_70037_a(final NBTTagCompound nbt) {
        this.xTile = nbt.func_74765_d("xTile");
        this.yTile = nbt.func_74765_d("yTile");
        this.zTile = nbt.func_74765_d("zTile");
        this.inTile = Block.func_149729_e(nbt.func_74771_c("inTile") & 0xFF);
        this.inData = nbt.func_74762_e("inData");
        this.inGround = (nbt.func_74771_c("inGround") == 1);
        this.bulletType = nbt.func_74779_i("bulletType");
        if (nbt.func_74764_b("bulletPotion")) {
            this.bulletPotion = new ItemStack(nbt.func_74775_l("bulletPotion"));
        }
        if (nbt.func_150297_b("direction", 9)) {
            final NBTTagList nbttaglist = nbt.func_150295_c("direction", 6);
            this.field_70159_w = nbttaglist.func_150308_e(0);
            this.field_70181_x = nbttaglist.func_150308_e(1);
            this.field_70179_y = nbttaglist.func_150308_e(2);
        }
        else {
            this.func_70106_y();
        }
        if (this.field_70170_p != null) {
            this.shootingEntity = (EntityLivingBase)this.field_70170_p.func_72924_a(nbt.func_74779_i("shootingEntity"));
        }
    }
    
    public float func_70111_Y() {
        return 1.0f;
    }
    
    public float func_70013_c() {
        return 1.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        return 15728880;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70097_a(final DamageSource p_70097_1_, final float p_70097_2_) {
        return false;
    }
    
    static {
        dataMarker_shooter = EntityDataManager.func_187226_a((Class)EntityRevolvershot.class, DataSerializers.field_187194_d);
    }
}
