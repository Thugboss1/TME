// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import flaxbeard.immersivepetroleum.common.network.ConsumeBoatFuelPacket;
import flaxbeard.immersivepetroleum.common.network.IPPacketHandler;
import flaxbeard.immersivepetroleum.api.energy.FuelHandler;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.Lists;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EntitySelectors;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import javax.vecmath.Vector2f;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import blusunrize.immersiveengineering.common.util.IESounds;
import flaxbeard.immersivepetroleum.ImmersivePetroleum;
import net.minecraft.entity.MoverType;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketSteerBoat;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import flaxbeard.immersivepetroleum.common.items.ItemSpeedboat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.DamageSource;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.item.EntityBoat;

public class EntitySpeedboat extends EntityBoat
{
    private static final DataParameter<Boolean>[] DATA_ID_PADDLE;
    private static final DataParameter<String> TANK_FLUID;
    private static final DataParameter<Integer> TANK_AMOUNT;
    private static final DataParameter<ItemStack> UPGRADE_0;
    private static final DataParameter<ItemStack> UPGRADE_1;
    private static final DataParameter<ItemStack> UPGRADE_2;
    private static final DataParameter<ItemStack> UPGRADE_3;
    private final float[] paddlePositions;
    private float momentum;
    private float outOfControlTicks;
    private float deltaRotation;
    private int lerpSteps;
    private double boatPitch;
    private double lerpY;
    private double lerpZ;
    private double boatYaw;
    private double lerpXRot;
    public boolean field_184480_az;
    public boolean field_184459_aA;
    private boolean forwardInputDown;
    private boolean backInputDown;
    public boolean isBoosting;
    private double waterLevel;
    private float boatGlide;
    private EntityBoat.Status status;
    private EntityBoat.Status previousStatus;
    private double lastYd;
    private float lastMoving;
    public float propellerRotation;
    public boolean inLava;
    public boolean isFireproof;
    public boolean hasIcebreaker;
    public boolean hasTank;
    public boolean hasRudders;
    public boolean hasPaddles;
    
    public EntitySpeedboat(final World worldIn) {
        super(worldIn);
        this.propellerRotation = 0.0f;
        this.inLava = false;
        this.isFireproof = false;
        this.hasIcebreaker = false;
        this.hasTank = false;
        this.hasRudders = false;
        this.hasPaddles = false;
        this.paddlePositions = new float[2];
        this.field_70156_m = true;
        this.func_70105_a(1.375f, 0.5625f);
    }
    
    public EntitySpeedboat(final World worldIn, final double x, final double y, final double z) {
        this(worldIn);
        this.func_70107_b(x, y, z);
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
    }
    
    protected void func_70088_a() {
        for (final DataParameter<Boolean> dataparameter : EntitySpeedboat.DATA_ID_PADDLE) {
            this.field_70180_af.func_187214_a((DataParameter)dataparameter, (Object)false);
        }
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.TANK_FLUID, (Object)"");
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.TANK_AMOUNT, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.UPGRADE_0, (Object)ItemStack.field_190927_a);
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.UPGRADE_1, (Object)ItemStack.field_190927_a);
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.UPGRADE_2, (Object)ItemStack.field_190927_a);
        this.field_70180_af.func_187214_a((DataParameter)EntitySpeedboat.UPGRADE_3, (Object)ItemStack.field_190927_a);
        super.func_70088_a();
    }
    
    @Nullable
    public AxisAlignedBB func_70114_g(final Entity entityIn) {
        return entityIn.func_174813_aQ();
    }
    
    @Nullable
    public AxisAlignedBB func_70046_E() {
        return this.func_174813_aQ();
    }
    
    public boolean func_70104_M() {
        return true;
    }
    
    public double func_70042_X() {
        return this.inLava ? 0.14375000596046447 : -0.1;
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        if (this.func_180431_b(source)) {
            return false;
        }
        if (this.field_70170_p.field_72995_K || this.field_70128_L) {
            return true;
        }
        if (source instanceof EntityDamageSourceIndirect && source.func_76364_f() != null && this.func_184196_w(source.func_76364_f())) {
            return false;
        }
        this.func_70269_c(-this.func_70267_i());
        this.func_70265_b(10);
        this.func_70266_a(this.func_70271_g() + amount * 10.0f);
        this.func_70018_K();
        final boolean flag = source.func_76364_f() instanceof EntityPlayer && ((EntityPlayer)source.func_76364_f()).field_71075_bZ.field_75098_d;
        final boolean flag2 = source.func_76364_f() instanceof EntityPlayer;
        if (flag || (this.func_70271_g() > 40.0f && (!this.isFireproof || flag2)) || this.func_70271_g() > 240.0f) {
            if (!flag && this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
                final ItemSpeedboat item = (ItemSpeedboat)this.func_184455_j();
                final ItemStack stack = new ItemStack((Item)item, 1, 0);
                final NonNullList<ItemStack> contained = item.getContainedItems(stack);
                final NonNullList<ItemStack> upgrades = this.getUpgrades();
                for (int i = 0; i < contained.size() && i < upgrades.size(); ++i) {
                    contained.set(i, upgrades.get(i));
                }
                stack.func_77982_d(new NBTTagCompound());
                item.setContainedItems(stack, contained);
                this.writeTank(stack.func_77978_p(), true);
                this.func_70099_a(stack, 0.0f);
            }
            this.func_70106_y();
        }
        return true;
    }
    
    public void readTank(final NBTTagCompound nbt) {
        final FluidTank tank = new FluidTank(this.getMaxFuel());
        if (nbt != null) {
            tank.readFromNBT(nbt.func_74775_l("tank"));
        }
        this.setContainedFluid(tank.getFluid());
    }
    
    public void writeTank(final NBTTagCompound nbt, final boolean toItem) {
        final FluidTank tank = new FluidTank(this.getMaxFuel());
        final FluidStack fs = this.getContainedFluid();
        tank.setFluid(fs);
        final boolean write = tank.getFluidAmount() > 0;
        final NBTTagCompound tankTag = tank.writeToNBT(new NBTTagCompound());
        if (!toItem || write) {
            nbt.func_74782_a("tank", (NBTBase)tankTag);
        }
    }
    
    public Item func_184455_j() {
        return IPContent.itemSpeedboat;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70057_ab() {
        this.func_70269_c(-this.func_70267_i());
        this.func_70265_b(10);
        this.func_70266_a(this.func_70271_g() * 11.0f);
    }
    
    public boolean func_70067_L() {
        return !this.field_70128_L;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180426_a(final double x, final double y, final double z, final float yaw, final float pitch, final int posRotationIncrements, final boolean teleport) {
        this.boatPitch = x;
        this.lerpY = y;
        this.lerpZ = z;
        this.boatYaw = yaw;
        this.lerpXRot = pitch;
        this.lerpSteps = 10;
    }
    
    public EnumFacing func_184172_bi() {
        return this.func_174811_aO().func_176746_e();
    }
    
    public static DataParameter<Byte> getFlags() {
        return (DataParameter<Byte>)EntitySpeedboat.field_184240_ax;
    }
    
    public void func_70071_h_() {
        this.previousStatus = this.status;
        this.status = this.getBoatStatus();
        if (this.status != EntityBoat.Status.UNDER_WATER && this.status != EntityBoat.Status.UNDER_FLOWING_WATER) {
            this.outOfControlTicks = 0.0f;
        }
        else {
            ++this.outOfControlTicks;
        }
        if (!this.field_70170_p.field_72995_K && this.outOfControlTicks >= 60.0f) {
            this.func_184226_ay();
        }
        if (this.func_70268_h() > 0) {
            this.func_70265_b(this.func_70268_h() - 1);
        }
        if (this.func_70271_g() > 0.0f) {
            this.func_70266_a(this.func_70271_g() - 1.0f);
        }
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (!this.field_70170_p.field_72995_K) {
            this.func_70052_a(6, this.func_184202_aL());
        }
        this.func_70030_z();
        this.tickLerp();
        if (this.func_184186_bw()) {
            if (this.func_184188_bt().size() == 0 || !(this.func_184188_bt().get(0) instanceof EntityPlayer)) {
                this.func_184445_a(false, false);
            }
            this.updateMotion();
            if (this.field_70170_p.field_72995_K) {
                this.controlBoat();
                this.field_70170_p.func_184135_a((Packet)new CPacketSteerBoat(this.func_184457_a(0), this.func_184457_a(1)));
            }
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        }
        else {
            this.field_70159_w = 0.0;
            this.field_70181_x = 0.0;
            this.field_70179_y = 0.0;
        }
        if (this.field_70170_p.field_72995_K) {
            if (!this.isEmergency()) {
                final float moving = (this.forwardInputDown || this.backInputDown) ? (this.isBoosting ? 0.9f : 0.7f) : 0.5f;
                if (this.lastMoving != moving) {
                    ImmersivePetroleum.proxy.handleEntitySound(IESounds.dieselGenerator, (Entity)this, false, 0.5f, 0.5f);
                }
                ImmersivePetroleum.proxy.handleEntitySound(IESounds.dieselGenerator, (Entity)this, this.func_184207_aI() && this.getContainedFluid() != null && this.getContainedFluid().amount > 0, (this.forwardInputDown || this.backInputDown) ? 0.5f : 0.3f, moving);
                this.lastMoving = moving;
                if (this.forwardInputDown && this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                    if (this.inLava) {
                        if (this.field_70170_p.field_73012_v.nextInt(3) == 0) {
                            final float xO = MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                            final float zO = MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                            final float yO = 0.4f + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                            this.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, this.field_70165_t - xO * 1.5f, this.field_70163_u + yO, this.field_70161_v - zO * 1.5f, -2.0 * this.field_70159_w, 0.0, -2.0 * this.field_70179_y, new int[] { 5 });
                        }
                    }
                    else {
                        final float xO = MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                        final float zO = MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                        final float yO = 0.1f + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                        this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - xO * 1.5f, this.field_70163_u + yO, this.field_70161_v - zO * 1.5f, 0.0, 0.0, 0.0, new int[] { 5 });
                    }
                }
                if (this.isBoosting && this.field_70170_p.field_73012_v.nextInt(2) == 0) {
                    final float xO = MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                    final float zO = MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                    final float yO = 0.8f + (this.field_70170_p.field_73012_v.nextFloat() - 0.5f) * 0.3f;
                    this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t - xO * 1.3f, this.field_70163_u + yO, this.field_70161_v - zO * 1.3f, 0.0, 0.0, 0.0, new int[] { 5 });
                }
            }
            else {
                ImmersivePetroleum.proxy.handleEntitySound(IESounds.dieselGenerator, (Entity)this, false, 0.5f, 0.5f);
            }
        }
        if (!this.isEmergency()) {
            if (this.func_184457_a(0)) {
                this.paddlePositions[0] += (float)(this.isBoosting ? 0.02 : 0.01);
            }
            else if (this.func_184457_a(1)) {
                this.paddlePositions[0] -= (float)0.01;
            }
        }
        else {
            for (int i = 0; i <= 1; ++i) {
                if (this.func_184457_a(i)) {
                    this.paddlePositions[i] += (float)0.01;
                }
                else {
                    this.paddlePositions[i] = 0.0f;
                }
            }
        }
        final float xO2 = MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f);
        final float zO2 = MathHelper.func_76134_b(this.field_70177_z * 0.017453292f);
        final Vector2f vec = new Vector2f(xO2, zO2);
        vec.normalize();
        if (this.hasIcebreaker && !this.isEmergency()) {
            final AxisAlignedBB axisalignedbb = this.func_174813_aQ().func_186662_g(0.10000000149011612);
            final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185345_c(axisalignedbb.field_72340_a + 0.001, axisalignedbb.field_72338_b + 0.001, axisalignedbb.field_72339_c + 0.001);
            final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos2 = BlockPos.PooledMutableBlockPos.func_185345_c(axisalignedbb.field_72336_d - 0.001, axisalignedbb.field_72337_e - 0.001, axisalignedbb.field_72334_f - 0.001);
            final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos3 = BlockPos.PooledMutableBlockPos.func_185346_s();
            if (this.field_70170_p.func_175707_a((BlockPos)blockpos$pooledmutableblockpos, (BlockPos)blockpos$pooledmutableblockpos2)) {
                for (int j = blockpos$pooledmutableblockpos.func_177958_n(); j <= blockpos$pooledmutableblockpos2.func_177958_n(); ++j) {
                    for (int k = blockpos$pooledmutableblockpos.func_177956_o(); k <= blockpos$pooledmutableblockpos2.func_177956_o(); ++k) {
                        for (int l = blockpos$pooledmutableblockpos.func_177952_p(); l <= blockpos$pooledmutableblockpos2.func_177952_p(); ++l) {
                            blockpos$pooledmutableblockpos3.func_181079_c(j, k, l);
                            final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos3);
                            final Vector2f vec2 = new Vector2f((float)(j + 0.5f - this.field_70165_t), (float)(l + 0.5f - this.field_70161_v));
                            vec2.normalize();
                            final float sim = vec2.dot(vec);
                            if (iblockstate.func_177230_c() == Blocks.field_150432_aD && sim > 0.3f) {
                                this.field_70170_p.func_175655_b((BlockPos)blockpos$pooledmutableblockpos3, false);
                                this.field_70170_p.func_175656_a((BlockPos)blockpos$pooledmutableblockpos3, Blocks.field_150358_i.func_176223_P());
                            }
                        }
                    }
                }
            }
            blockpos$pooledmutableblockpos.func_185344_t();
            blockpos$pooledmutableblockpos2.func_185344_t();
            blockpos$pooledmutableblockpos3.func_185344_t();
        }
        this.func_145775_I();
        final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72321_a(0.20000000298023224, -0.009999999776482582, 0.20000000298023224), EntitySelectors.func_188442_a((Entity)this));
        if (!list.isEmpty()) {
            final boolean flag = !this.field_70170_p.field_72995_K && !(this.func_184179_bs() instanceof EntityPlayer);
            for (int m = 0; m < list.size(); ++m) {
                final Entity entity = list.get(m);
                if (!this.func_184196_w(entity)) {
                    if (flag && this.func_184188_bt().size() < 2 && !entity.func_184218_aH() && entity.field_70130_N < this.field_70130_N && entity instanceof EntityLivingBase && !(entity instanceof EntityWaterMob) && !(entity instanceof EntityPlayer)) {
                        entity.func_184220_m((Entity)this);
                    }
                    else {
                        this.func_70108_f(entity);
                        if (this.hasIcebreaker && entity instanceof EntityLivingBase && !(entity instanceof EntityPlayer) && this.func_184179_bs() instanceof EntityPlayer) {
                            final Vector2f vec3 = new Vector2f((float)(entity.field_70165_t - this.field_70165_t), (float)(entity.field_70161_v - this.field_70161_v));
                            vec3.normalize();
                            final float sim2 = vec3.dot(vec);
                            if (sim2 > 0.5f) {
                                entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_184179_bs()), 4.0f);
                                final Entity entity2 = entity;
                                entity2.field_70159_w += vec3.x * 0.75f;
                                final Entity entity3 = entity;
                                entity3.field_70179_y += vec3.y * 0.75f;
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void tickLerp() {
        if (this.lerpSteps > 0 && !this.func_184186_bw()) {
            final double d0 = this.field_70165_t + (this.boatPitch - this.field_70165_t) / this.lerpSteps;
            final double d2 = this.field_70163_u + (this.lerpY - this.field_70163_u) / this.lerpSteps;
            final double d3 = this.field_70161_v + (this.lerpZ - this.field_70161_v) / this.lerpSteps;
            final double d4 = MathHelper.func_76138_g(this.boatYaw - this.field_70177_z);
            this.field_70177_z += (float)(d4 / this.lerpSteps);
            this.field_70125_A += (float)((this.lerpXRot - this.field_70125_A) / this.lerpSteps);
            --this.lerpSteps;
            this.func_70107_b(d0, d2, d3);
            this.func_70101_b(this.field_70177_z, this.field_70125_A);
        }
    }
    
    public void func_184445_a(final boolean p_184445_1_, final boolean p_184445_2_) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.DATA_ID_PADDLE[0], (Object)p_184445_1_);
        this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.DATA_ID_PADDLE[1], (Object)p_184445_2_);
    }
    
    @SideOnly(Side.CLIENT)
    public float func_184448_a(final int p_184448_1_, final float limbSwing) {
        if (this.isEmergency()) {
            return this.func_184457_a(p_184448_1_) ? ((float)MathHelper.func_151238_b(this.paddlePositions[p_184448_1_] - 0.01, (double)this.paddlePositions[p_184448_1_], (double)limbSwing)) : 0.0f;
        }
        if (this.func_184457_a(0)) {
            return (float)MathHelper.func_151238_b(this.paddlePositions[p_184448_1_] - (this.isBoosting ? 0.02 : 0.01), (double)this.paddlePositions[p_184448_1_], (double)limbSwing);
        }
        return this.func_184457_a(1) ? ((float)MathHelper.func_151238_b(this.paddlePositions[p_184448_1_] + 0.01, (double)this.paddlePositions[p_184448_1_], (double)limbSwing)) : this.paddlePositions[p_184448_1_];
    }
    
    private EntityBoat.Status getBoatStatus() {
        final EntityBoat.Status entityboat$status = this.getUnderwaterStatus();
        if (entityboat$status != null) {
            this.waterLevel = this.func_174813_aQ().field_72337_e;
            return entityboat$status;
        }
        if (this.checkInWater()) {
            return EntityBoat.Status.IN_WATER;
        }
        final float f = this.func_184441_l();
        if (f > 0.0f) {
            this.boatGlide = f;
            return EntityBoat.Status.ON_LAND;
        }
        return EntityBoat.Status.IN_AIR;
    }
    
    public float func_184451_k() {
        final AxisAlignedBB axisalignedbb = this.func_174813_aQ();
        final int i = MathHelper.func_76128_c(axisalignedbb.field_72340_a);
        final int j = MathHelper.func_76143_f(axisalignedbb.field_72336_d);
        final int k = MathHelper.func_76128_c(axisalignedbb.field_72337_e);
        final int l = MathHelper.func_76143_f(axisalignedbb.field_72337_e - this.lastYd);
        final int i2 = MathHelper.func_76128_c(axisalignedbb.field_72339_c);
        final int j2 = MathHelper.func_76143_f(axisalignedbb.field_72334_f);
        final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            int k2 = k;
        Label_0227_Outer:
            while (k2 < l) {
                float f = 0.0f;
                int l2 = i;
            Label_0227:
                while (true) {
                    while (l2 < j) {
                        for (int i3 = i2; i3 < j2; ++i3) {
                            blockpos$pooledmutableblockpos.func_181079_c(l2, k2, i3);
                            final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                            if (iblockstate.func_185904_a() == Material.field_151586_h || (this.isFireproof && iblockstate.func_185904_a() == Material.field_151587_i)) {
                                f = Math.max(f, BlockLiquid.func_190973_f(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos));
                            }
                            if (f >= 1.0f) {
                                break Label_0227;
                            }
                        }
                        ++l2;
                        continue Label_0227_Outer;
                        ++k2;
                        continue Label_0227_Outer;
                    }
                    if (f < 1.0f) {
                        final float f2 = blockpos$pooledmutableblockpos.func_177956_o() + f;
                        return f2;
                    }
                    continue Label_0227;
                }
            }
            final float f3 = (float)(l + 1);
            return f3;
        }
        finally {
            blockpos$pooledmutableblockpos.func_185344_t();
        }
    }
    
    public float func_184441_l() {
        final AxisAlignedBB axisalignedbb = this.func_174813_aQ();
        final AxisAlignedBB axisalignedbb2 = new AxisAlignedBB(axisalignedbb.field_72340_a, axisalignedbb.field_72338_b - 0.001, axisalignedbb.field_72339_c, axisalignedbb.field_72336_d, axisalignedbb.field_72338_b, axisalignedbb.field_72334_f);
        final int i = MathHelper.func_76128_c(axisalignedbb2.field_72340_a) - 1;
        final int j = MathHelper.func_76143_f(axisalignedbb2.field_72336_d) + 1;
        final int k = MathHelper.func_76128_c(axisalignedbb2.field_72338_b) - 1;
        final int l = MathHelper.func_76143_f(axisalignedbb2.field_72337_e) + 1;
        final int i2 = MathHelper.func_76128_c(axisalignedbb2.field_72339_c) - 1;
        final int j2 = MathHelper.func_76143_f(axisalignedbb2.field_72334_f) + 1;
        final List<AxisAlignedBB> list = Lists.newArrayList();
        float f = 0.0f;
        int k2 = 0;
        final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            for (int l2 = i; l2 < j; ++l2) {
                for (int i3 = i2; i3 < j2; ++i3) {
                    final int j3 = ((l2 == i || l2 == j - 1) + (i3 == i2 || i3 == j2 - 1)) ? 1 : 0;
                    if (j3 != 2) {
                        for (int k3 = k; k3 < l; ++k3) {
                            if (j3 <= 0 || (k3 != k && k3 != l - 1)) {
                                blockpos$pooledmutableblockpos.func_181079_c(l2, k3, i3);
                                final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                                iblockstate.func_185908_a(this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos, axisalignedbb2, (List)list, (Entity)this, false);
                                if (!list.isEmpty()) {
                                    f += iblockstate.func_177230_c().field_149765_K;
                                    ++k2;
                                }
                                list.clear();
                            }
                        }
                    }
                }
            }
        }
        finally {
            blockpos$pooledmutableblockpos.func_185344_t();
        }
        return f / k2;
    }
    
    private boolean checkInWater() {
        final AxisAlignedBB axisalignedbb = this.func_174813_aQ();
        final int i = MathHelper.func_76128_c(axisalignedbb.field_72340_a);
        final int j = MathHelper.func_76143_f(axisalignedbb.field_72336_d);
        final int k = MathHelper.func_76128_c(axisalignedbb.field_72338_b);
        final int l = MathHelper.func_76143_f(axisalignedbb.field_72338_b + 0.001);
        final int i2 = MathHelper.func_76128_c(axisalignedbb.field_72339_c);
        final int j2 = MathHelper.func_76143_f(axisalignedbb.field_72334_f);
        boolean flag = false;
        this.waterLevel = Double.MIN_VALUE;
        final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185346_s();
        this.inLava = false;
        try {
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockpos$pooledmutableblockpos.func_181079_c(k2, l2, i3);
                        final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                        if (iblockstate.func_185904_a() == Material.field_151586_h || (this.isFireproof && iblockstate.func_185904_a() == Material.field_151587_i)) {
                            if (iblockstate.func_185904_a() == Material.field_151587_i) {
                                this.inLava = true;
                            }
                            final float f = BlockLiquid.func_190972_g(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos);
                            this.waterLevel = Math.max(f, this.waterLevel);
                            flag |= (axisalignedbb.field_72338_b < f);
                        }
                    }
                }
            }
        }
        finally {
            blockpos$pooledmutableblockpos.func_185344_t();
        }
        return flag;
    }
    
    @Nullable
    private EntityBoat.Status getUnderwaterStatus() {
        final AxisAlignedBB axisalignedbb = this.func_174813_aQ();
        final double d0 = axisalignedbb.field_72337_e + 0.001;
        final int i = MathHelper.func_76128_c(axisalignedbb.field_72340_a);
        final int j = MathHelper.func_76143_f(axisalignedbb.field_72336_d);
        final int k = MathHelper.func_76128_c(axisalignedbb.field_72337_e);
        final int l = MathHelper.func_76143_f(d0);
        final int i2 = MathHelper.func_76128_c(axisalignedbb.field_72339_c);
        final int j2 = MathHelper.func_76143_f(axisalignedbb.field_72334_f);
        boolean flag = false;
        final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockpos$pooledmutableblockpos.func_181079_c(k2, l2, i3);
                        final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                        if ((iblockstate.func_185904_a() == Material.field_151586_h || (this.isFireproof && iblockstate.func_185904_a() == Material.field_151587_i)) && d0 < BlockLiquid.func_190972_g(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos)) {
                            if ((int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0) {
                                final EntityBoat.Status entityboat$status = EntityBoat.Status.UNDER_FLOWING_WATER;
                                return entityboat$status;
                            }
                            flag = true;
                        }
                    }
                }
            }
        }
        finally {
            blockpos$pooledmutableblockpos.func_185344_t();
        }
        return flag ? EntityBoat.Status.UNDER_WATER : null;
    }
    
    private void updateMotion() {
        final double d0 = -0.03999999910593033;
        double d2 = this.func_189652_ae() ? 0.0 : -0.03999999910593033;
        double d3 = 0.0;
        this.momentum = 0.05f;
        if (this.previousStatus == EntityBoat.Status.IN_AIR && this.status != EntityBoat.Status.IN_AIR && this.status != EntityBoat.Status.ON_LAND) {
            this.waterLevel = this.func_174813_aQ().field_72338_b + this.field_70131_O;
            this.func_70107_b(this.field_70165_t, this.func_184451_k() - this.field_70131_O + 0.101, this.field_70161_v);
            this.field_70181_x = 0.0;
            this.lastYd = 0.0;
            this.status = EntityBoat.Status.IN_WATER;
        }
        else {
            if (this.status == EntityBoat.Status.IN_WATER) {
                d3 = (this.waterLevel - this.func_174813_aQ().field_72338_b) / this.field_70131_O;
                this.momentum = 0.9f;
            }
            else if (this.status == EntityBoat.Status.UNDER_FLOWING_WATER) {
                d2 = -7.0E-4;
                this.momentum = 0.9f;
            }
            else if (this.status == EntityBoat.Status.UNDER_WATER) {
                d3 = 0.009999999776482582;
                this.momentum = 0.45f;
            }
            else if (this.status == EntityBoat.Status.IN_AIR) {
                this.momentum = 0.9f;
            }
            else if (this.status == EntityBoat.Status.ON_LAND) {
                this.momentum = this.boatGlide;
                if (this.func_184179_bs() instanceof EntityPlayer) {
                    this.boatGlide /= 2.0f;
                }
            }
            this.field_70159_w *= this.momentum;
            this.field_70179_y *= this.momentum;
            this.deltaRotation *= this.momentum;
            this.field_70181_x += d2;
            if (d3 > 0.0) {
                final double d4 = 0.65;
                this.field_70181_x += d3 * 0.06153846016296973;
                final double d5 = 0.75;
                this.field_70181_x *= 0.75;
            }
        }
    }
    
    public boolean isEmergency() {
        final FluidStack fluid = this.getContainedFluid();
        int consumeAmount = 0;
        if (fluid != null) {
            consumeAmount = FuelHandler.getBoatFuelUsedPerTick(fluid.getFluid());
            return fluid.amount <= consumeAmount && this.hasPaddles;
        }
        return this.hasPaddles;
    }
    
    private void controlBoat() {
        if (this.func_184207_aI()) {
            float f = 0.0f;
            if (this.isEmergency()) {
                if (this.field_184480_az) {
                    --this.deltaRotation;
                }
                if (this.field_184459_aA) {
                    ++this.deltaRotation;
                }
                if (this.field_184459_aA != this.field_184480_az && !this.forwardInputDown && !this.backInputDown) {
                    f += 0.005f;
                }
                this.field_70177_z += this.deltaRotation;
                if (this.forwardInputDown) {
                    f += 0.04f;
                }
                if (this.backInputDown) {
                    f -= 0.005f;
                }
                this.field_70159_w += MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f) * f;
                this.field_70179_y += MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) * f;
                this.func_184445_a(this.field_184459_aA || this.forwardInputDown, this.field_184480_az || this.forwardInputDown);
            }
            else {
                this.field_70177_z += this.deltaRotation;
                final FluidStack fluid = this.getContainedFluid();
                int consumeAmount = 0;
                if (fluid != null) {
                    consumeAmount = FuelHandler.getBoatFuelUsedPerTick(fluid.getFluid());
                }
                if (fluid != null && fluid.amount >= consumeAmount && (this.forwardInputDown || this.backInputDown)) {
                    int toConsume = consumeAmount;
                    if (this.forwardInputDown) {
                        f += 0.049999997f;
                        if (this.isBoosting && fluid.amount >= 3 * consumeAmount) {
                            f *= (float)1.6;
                            toConsume *= 3;
                        }
                    }
                    if (this.backInputDown) {
                        f -= 0.01f;
                    }
                    fluid.amount = Math.max(0, fluid.amount - toConsume);
                    this.setContainedFluid(fluid);
                    IPPacketHandler.INSTANCE.sendToServer((IMessage)new ConsumeBoatFuelPacket(toConsume));
                    this.func_184445_a(this.forwardInputDown, this.backInputDown);
                }
                else {
                    this.func_184445_a(false, false);
                }
                this.field_70159_w += MathHelper.func_76126_a(-this.field_70177_z * 0.017453292f) * f;
                this.field_70179_y += MathHelper.func_76134_b(this.field_70177_z * 0.017453292f) * f;
                final float speed = (float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                if (this.field_184480_az) {
                    this.deltaRotation += -1.1f * speed * (this.hasRudders ? 1.5f : 1.0f) * (this.isBoosting ? 0.5f : 1.0f) * ((this.backInputDown && !this.forwardInputDown) ? 2.0f : 1.0f);
                    if (this.propellerRotation > -1.0f) {
                        this.propellerRotation -= 0.2f;
                    }
                }
                if (this.field_184459_aA) {
                    this.deltaRotation += 1.1f * speed * (this.hasRudders ? 1.5f : 1.0f) * (this.isBoosting ? 0.5f : 1.0f) * ((this.backInputDown && !this.forwardInputDown) ? 2.0f : 1.0f);
                    if (this.propellerRotation < 1.0f) {
                        this.propellerRotation += 0.2f;
                    }
                }
                if (!this.field_184459_aA && !this.field_184480_az) {
                    this.propellerRotation *= 0.7f;
                }
            }
        }
    }
    
    public void func_184232_k(final Entity passenger) {
        if (this.func_184196_w(passenger)) {
            float f = 0.0f;
            final float f2 = (float)((this.field_70128_L ? 0.009999999776482582 : this.func_70042_X()) + passenger.func_70033_W());
            if (this.func_184188_bt().size() > 1) {
                final int i = this.func_184188_bt().indexOf(passenger);
                if (i == 0) {
                    f = 0.2f;
                }
                else {
                    f = -0.6f;
                }
                if (passenger instanceof EntityAnimal) {
                    f += (float)0.2;
                }
            }
            final Vec3d vec3d = new Vec3d((double)f, 0.0, 0.0).func_178785_b(-this.field_70177_z * 0.017453292f - 1.5707964f);
            passenger.func_70107_b(this.field_70165_t + vec3d.field_72450_a, this.field_70163_u + f2, this.field_70161_v + vec3d.field_72449_c);
            passenger.field_70177_z += this.deltaRotation;
            passenger.func_70034_d(passenger.func_70079_am() + this.deltaRotation);
            this.func_184454_a(passenger);
            if (passenger instanceof EntityAnimal && this.func_184188_bt().size() > 1) {
                final int j = (passenger.func_145782_y() % 2 == 0) ? 90 : 270;
                passenger.func_181013_g(((EntityAnimal)passenger).field_70761_aq + j);
                passenger.func_70034_d(passenger.func_70079_am() + j);
            }
        }
    }
    
    protected void func_184454_a(final Entity entityToUpdate) {
        entityToUpdate.func_181013_g(this.field_70177_z);
        final float f = MathHelper.func_76142_g(entityToUpdate.field_70177_z - this.field_70177_z);
        final float f2 = MathHelper.func_76131_a(f, -105.0f, 105.0f);
        entityToUpdate.field_70126_B += f2 - f;
        entityToUpdate.func_70034_d(entityToUpdate.field_70177_z += f2 - f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_184190_l(final Entity entityToUpdate) {
        this.func_184454_a(entityToUpdate);
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
        compound.func_74778_a("Type", this.func_184453_r().func_184980_a());
        final FluidStack fs = this.getContainedFluid();
        compound.func_74778_a("tank_fluid", (fs == null) ? "" : fs.getFluid().getName());
        compound.func_74768_a("tank_amount", (fs == null) ? 0 : fs.amount);
        final NBTTagList list = new NBTTagList();
        final NonNullList<ItemStack> upgrades = this.getUpgrades();
        for (int i = 0; i < upgrades.size(); ++i) {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (!((ItemStack)upgrades.get(i)).func_190926_b()) {
                ((ItemStack)upgrades.get(i)).func_77955_b(nbt);
            }
            list.func_74742_a((NBTBase)nbt);
        }
        compound.func_74782_a("upgrades", (NBTBase)list);
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        if (compound.func_150297_b("Type", 8)) {
            this.func_184458_a(EntityBoat.Type.func_184981_a(compound.func_74779_i("Type")));
        }
        final String fluidName = compound.func_74779_i("tank_fluid");
        final Fluid f = FluidRegistry.getFluid(fluidName);
        final int amount = compound.func_74762_e("tank_amount");
        this.setContainedFluid((f == null) ? null : new FluidStack(f, amount));
        final NBTTagList list = (NBTTagList)compound.func_74781_a("upgrades");
        final NonNullList<ItemStack> upgrades = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            upgrades.set(i, (Object)new ItemStack(list.func_150305_b(i)));
        }
        this.setUpgrades(upgrades);
    }
    
    public boolean func_184230_a(final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (Utils.isFluidRelatedItemStack(stack)) {
            final FluidTank tank = new FluidTank(this.getMaxFuel()) {
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (!EntitySpeedboat.this.isFluidValid(resource)) {
                        return 0;
                    }
                    return super.fill(resource, doFill);
                }
            };
            final FluidStack fs = this.getContainedFluid();
            tank.setFluid(fs);
            FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)tank);
            this.setContainedFluid(tank.getFluid());
            return true;
        }
        if (!this.field_70170_p.field_72995_K && !player.func_70093_af() && this.outOfControlTicks < 60.0f && !player.func_184215_y((Entity)this)) {
            player.func_184220_m((Entity)this);
            return true;
        }
        return false;
    }
    
    protected void func_184231_a(final double y, final boolean onGroundIn, final IBlockState state, final BlockPos pos) {
        this.lastYd = this.field_70181_x;
        if (!this.func_184218_aH()) {
            if (onGroundIn) {
                if (this.field_70143_R > 3.0f) {
                    if (this.status != EntityBoat.Status.ON_LAND) {
                        this.field_70143_R = 0.0f;
                        return;
                    }
                    this.func_180430_e(this.field_70143_R, 1.0f);
                    if (!this.field_70170_p.field_72995_K && !this.field_70128_L) {
                        this.func_70106_y();
                        if (this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
                            this.func_145778_a(this.func_184455_j(), 1, 0.0f);
                        }
                    }
                }
                this.field_70143_R = 0.0f;
            }
            else if (this.field_70170_p.func_180495_p(new BlockPos((Entity)this).func_177977_b()).func_185904_a() != Material.field_151586_h && y < 0.0) {
                this.field_70143_R -= (float)y;
            }
        }
    }
    
    public boolean func_184457_a(final int p_184457_1_) {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.DATA_ID_PADDLE[p_184457_1_]) && this.func_184179_bs() != null;
    }
    
    protected boolean func_184219_q(final Entity passenger) {
        return this.func_184188_bt().size() < 2;
    }
    
    @Nullable
    public Entity func_184179_bs() {
        final List<Entity> list = this.func_184188_bt();
        return list.isEmpty() ? null : list.get(0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_184442_a(final boolean p_184442_1_, final boolean p_184442_2_, final boolean p_184442_3_, final boolean p_184442_4_) {
        this.field_184480_az = p_184442_1_;
        this.field_184459_aA = p_184442_2_;
        this.forwardInputDown = p_184442_3_;
        this.backInputDown = p_184442_4_;
        this.isBoosting = (!this.isEmergency() && (this.forwardInputDown && Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151470_d()));
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop) {
        if (Utils.isFluidRelatedItemStack(player.func_184586_b(EnumHand.MAIN_HAND))) {
            String s = null;
            final FluidStack stack = this.getContainedFluid();
            if (stack != null && stack.getFluid() != null) {
                s = stack.getFluid().getLocalizedName(stack) + ": " + stack.amount + "mB";
            }
            else {
                s = I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]);
            }
            return new String[] { s };
        }
        return null;
    }
    
    protected boolean isFluidValid(final FluidStack resource) {
        return resource != null && resource.getFluid() != null && FuelHandler.isValidBoatFuel(resource.getFluid());
    }
    
    public int getMaxFuel() {
        return this.hasTank ? 16000 : 8000;
    }
    
    public FluidStack getContainedFluid() {
        final String fluidName = (String)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.TANK_FLUID);
        final Fluid f = FluidRegistry.getFluid(fluidName);
        if (f == null) {
            return null;
        }
        final int amount = (int)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.TANK_AMOUNT);
        if (amount == 0) {
            return null;
        }
        return new FluidStack(f, amount);
    }
    
    public void setContainedFluid(final FluidStack stack) {
        if (stack == null) {
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.TANK_FLUID, (Object)"");
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.TANK_AMOUNT, (Object)0);
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.TANK_FLUID, (Object)((stack.getFluid() == null) ? "" : stack.getFluid().getName()));
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.TANK_AMOUNT, (Object)stack.amount);
        }
    }
    
    public boolean canRiderInteract() {
        return true;
    }
    
    public NonNullList<ItemStack> getUpgrades() {
        final NonNullList<ItemStack> stackList = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        final ItemStack o0 = (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.UPGRADE_0);
        stackList.set(0, (Object)o0);
        final ItemStack o2 = (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.UPGRADE_1);
        stackList.set(1, (Object)o2);
        final ItemStack o3 = (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.UPGRADE_2);
        stackList.set(2, (Object)o3);
        final ItemStack o4 = (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntitySpeedboat.UPGRADE_3);
        stackList.set(3, (Object)o4);
        return stackList;
    }
    
    public void setUpgrades(final NonNullList<ItemStack> nonNullList) {
        if (nonNullList != null && nonNullList.size() >= 4) {
            final ItemStack o0 = (ItemStack)((nonNullList.get(0) == null) ? ItemStack.field_190927_a : nonNullList.get(0));
            final ItemStack o2 = (ItemStack)((nonNullList.get(1) == null) ? ItemStack.field_190927_a : nonNullList.get(1));
            final ItemStack o3 = (ItemStack)((nonNullList.get(2) == null) ? ItemStack.field_190927_a : nonNullList.get(2));
            final ItemStack o4 = (ItemStack)((nonNullList.get(3) == null) ? ItemStack.field_190927_a : nonNullList.get(3));
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.UPGRADE_0, (Object)o0);
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.UPGRADE_1, (Object)o2);
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.UPGRADE_2, (Object)o3);
            this.field_70180_af.func_187227_b((DataParameter)EntitySpeedboat.UPGRADE_3, (Object)o4);
        }
    }
    
    public void func_184206_a(final DataParameter<?> key) {
        if (key == EntitySpeedboat.UPGRADE_0 || key == EntitySpeedboat.UPGRADE_1 || key == EntitySpeedboat.UPGRADE_2 || key == EntitySpeedboat.UPGRADE_3) {
            final NonNullList<ItemStack> upgrades = this.getUpgrades();
            this.isFireproof = false;
            this.hasIcebreaker = false;
            this.field_70178_ae = false;
            for (final ItemStack upgrade : upgrades) {
                if (upgrade != null) {
                    if (upgrade.func_77973_b() == IPContent.itemUpgrades && upgrade.func_77952_i() == 0) {
                        this.isFireproof = true;
                        this.field_70178_ae = true;
                    }
                    else if (upgrade.func_77973_b() == IPContent.itemUpgrades && upgrade.func_77952_i() == 1) {
                        this.hasIcebreaker = true;
                    }
                    else if (upgrade.func_77973_b() == IPContent.itemUpgrades && upgrade.func_77952_i() == 2) {
                        this.hasTank = true;
                    }
                    else if (upgrade.func_77973_b() == IPContent.itemUpgrades && upgrade.func_77952_i() == 3) {
                        this.hasRudders = true;
                    }
                    else {
                        if (upgrade.func_77973_b() != IPContent.itemUpgrades || upgrade.func_77952_i() != 4) {
                            continue;
                        }
                        this.hasPaddles = true;
                    }
                }
            }
        }
        super.func_184206_a((DataParameter)key);
    }
    
    static {
        DATA_ID_PADDLE = new DataParameter[] { EntityDataManager.func_187226_a((Class)EntityBoat.class, DataSerializers.field_187198_h), EntityDataManager.func_187226_a((Class)EntityBoat.class, DataSerializers.field_187198_h) };
        TANK_FLUID = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187194_d);
        TANK_AMOUNT = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187192_b);
        UPGRADE_0 = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187196_f);
        UPGRADE_1 = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187196_f);
        UPGRADE_2 = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187196_f);
        UPGRADE_3 = EntityDataManager.func_187226_a((Class)EntitySpeedboat.class, DataSerializers.field_187196_f);
    }
}
