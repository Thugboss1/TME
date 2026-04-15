// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities.item;

import biomesoplenty.api.enums.BOPWoods;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.init.Items;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.EnumHand;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.Lists;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.SoundEvents;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.MoverType;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketSteerBoat;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntityDamageSourceIndirect;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.item.EntityBoat;

public class EntityBOPBoat extends EntityBoat
{
    private static final DataParameter<Integer> TIME_SINCE_HIT;
    private static final DataParameter<Integer> FORWARD_DIRECTION;
    private static final DataParameter<Float> DAMAGE_TAKEN;
    private static final DataParameter<Integer> BOAT_TYPE;
    private static final DataParameter<Boolean>[] DATA_ID_PADDLE;
    private final float[] paddlePositions;
    private float momentum;
    private float outOfControlTicks;
    private float deltaRotation;
    private int lerpSteps;
    private double lerpX;
    private double lerpY;
    private double lerpZ;
    private double lerpYaw;
    private double lerpPitch;
    private boolean leftInputDown;
    private boolean rightInputDown;
    private boolean forwardInputDown;
    private boolean backInputDown;
    private double waterLevel;
    private float boatGlide;
    private Status status;
    private Status previousStatus;
    private double lastYd;
    
    public EntityBOPBoat(final World worldIn) {
        super(worldIn);
        this.paddlePositions = new float[2];
        this.field_70156_m = true;
        this.func_70105_a(1.375f, 0.5625f);
    }
    
    public EntityBOPBoat(final World worldIn, final double x, final double y, final double z) {
        this(worldIn);
        this.func_70107_b(x, y, z);
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityBOPBoat.TIME_SINCE_HIT, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBOPBoat.FORWARD_DIRECTION, (Object)1);
        this.field_70180_af.func_187214_a((DataParameter)EntityBOPBoat.DAMAGE_TAKEN, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityBOPBoat.BOAT_TYPE, (Object)Type.SACRED_OAK.ordinal());
        for (final DataParameter<Boolean> dataparameter : EntityBOPBoat.DATA_ID_PADDLE) {
            this.field_70180_af.func_187214_a((DataParameter)dataparameter, (Object)false);
        }
    }
    
    @Nullable
    public AxisAlignedBB func_70114_g(final Entity entityIn) {
        return entityIn.func_70104_M() ? entityIn.func_174813_aQ() : null;
    }
    
    @Nullable
    public AxisAlignedBB func_70046_E() {
        return this.func_174813_aQ();
    }
    
    public boolean func_70104_M() {
        return true;
    }
    
    public double func_70042_X() {
        return -0.1;
    }
    
    public boolean func_70097_a(@Nonnull final DamageSource source, final float amount) {
        if (this.func_180431_b(source)) {
            return false;
        }
        if (this.field_70170_p.field_72995_K || this.field_70128_L) {
            return true;
        }
        if (source instanceof EntityDamageSourceIndirect && source.func_76346_g() != null && this.func_184196_w(source.func_76346_g())) {
            return false;
        }
        this.func_70269_c(-this.func_70267_i());
        this.func_70265_b(10);
        this.func_70266_a(this.func_70271_g() + amount * 1.5f * 10.0f);
        this.func_70018_K();
        final boolean flag = source.func_76346_g() instanceof EntityPlayer && ((EntityPlayer)source.func_76346_g()).field_71075_bZ.field_75098_d;
        if (flag || this.func_70271_g() > 40.0f) {
            if (!flag && this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
                this.func_145778_a(this.func_184455_j(), 1, 0.0f);
            }
            this.func_70106_y();
        }
        return true;
    }
    
    public void func_70108_f(final Entity entityIn) {
        if (entityIn instanceof EntityBoat) {
            if (entityIn.func_174813_aQ().field_72338_b < this.func_174813_aQ().field_72337_e) {
                super.func_70108_f(entityIn);
            }
        }
        else if (entityIn.func_174813_aQ().field_72338_b <= this.func_174813_aQ().field_72338_b) {
            super.func_70108_f(entityIn);
        }
    }
    
    public Item func_184455_j() {
        switch (this.getBOPBoatType()) {
            default: {
                return BOPItems.boat_sacred_oak;
            }
            case CHERRY: {
                return BOPItems.boat_cherry;
            }
            case UMBRAN: {
                return BOPItems.boat_umbran;
            }
            case FIR: {
                return BOPItems.boat_fir;
            }
            case ETHEREAL: {
                return BOPItems.boat_ethereal;
            }
            case MAGIC: {
                return BOPItems.boat_magic;
            }
            case MANGROVE: {
                return BOPItems.boat_mangrove;
            }
            case PALM: {
                return BOPItems.boat_palm;
            }
            case REDWOOD: {
                return BOPItems.boat_redwood;
            }
            case WILLOW: {
                return BOPItems.boat_willow;
            }
            case PINE: {
                return BOPItems.boat_pine;
            }
            case HELLBARK: {
                return BOPItems.boat_hellbark;
            }
            case JACARANDA: {
                return BOPItems.boat_jacaranda;
            }
            case MAHOGANY: {
                return BOPItems.boat_mahogany;
            }
            case EBONY: {
                return BOPItems.boat_ebony;
            }
            case EUCALYPTUS: {
                return BOPItems.boat_eucalyptus;
            }
        }
    }
    
    @Nonnull
    public ItemStack getPickedResult(final RayTraceResult target) {
        return new ItemStack(this.func_184455_j());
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
        this.lerpX = x;
        this.lerpY = y;
        this.lerpZ = z;
        this.lerpYaw = yaw;
        this.lerpPitch = pitch;
        this.lerpSteps = 10;
    }
    
    public EnumFacing func_184172_bi() {
        return this.func_174811_aO().func_176746_e();
    }
    
    public void func_70071_h_() {
        this.previousStatus = this.status;
        this.status = this.getBoatStatus();
        if (this.status != Status.UNDER_WATER && this.status != Status.UNDER_FLOWING_WATER) {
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
        super.func_70071_h_();
        this.tickLerp();
        if (this.func_184186_bw()) {
            if (this.func_184188_bt().isEmpty() || !(this.func_184188_bt().get(0) instanceof EntityPlayer)) {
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
        for (int i = 0; i <= 1; ++i) {
            if (this.func_184457_a(i)) {
                if (!this.func_174814_R() && this.paddlePositions[i] % 6.2831855f <= 0.7853981633974483 && (this.paddlePositions[i] + 0.39269909262657166) % 6.283185307179586 >= 0.7853981633974483) {
                    final SoundEvent soundevent = this.func_193047_k();
                    if (soundevent != null) {
                        final Vec3d vec3d = this.func_70676_i(1.0f);
                        final double d0 = (i == 1) ? (-vec3d.field_72449_c) : vec3d.field_72449_c;
                        final double d2 = (i == 1) ? vec3d.field_72450_a : (-vec3d.field_72450_a);
                        this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t + d0, this.field_70163_u, this.field_70161_v + d2, soundevent, this.func_184176_by(), 1.0f, 0.8f + 0.4f * this.field_70146_Z.nextFloat());
                    }
                }
                this.paddlePositions[i] += 0.39269909262657166;
            }
            else {
                this.paddlePositions[i] = 0.0f;
            }
        }
        this.func_145775_I();
        final List<Entity> list = this.field_70170_p.func_175674_a((Entity)this, this.func_174813_aQ().func_72314_b(0.20000000298023224, -0.009999999776482582, 0.20000000298023224), EntitySelectors.func_188442_a((Entity)this));
        if (!list.isEmpty()) {
            final boolean flag = !this.field_70170_p.field_72995_K && !(this.func_184179_bs() instanceof EntityPlayer);
            for (int j = 0; j < list.size(); ++j) {
                final Entity entity = list.get(j);
                if (!entity.func_184196_w((Entity)this)) {
                    if (flag && this.func_184188_bt().size() < 2 && !entity.func_184218_aH() && entity.field_70130_N < this.field_70130_N && entity instanceof EntityLivingBase && !(entity instanceof EntityWaterMob) && !(entity instanceof EntityPlayer)) {
                        entity.func_184220_m((Entity)this);
                    }
                    else {
                        this.func_70108_f(entity);
                    }
                }
            }
        }
    }
    
    @Nullable
    protected SoundEvent func_193047_k() {
        switch (this.getBoatStatus()) {
            case IN_WATER:
            case UNDER_WATER:
            case UNDER_FLOWING_WATER: {
                return SoundEvents.field_193779_I;
            }
            case ON_LAND: {
                return SoundEvents.field_193778_H;
            }
            default: {
                return null;
            }
        }
    }
    
    private void tickLerp() {
        if (this.lerpSteps > 0 && !this.func_184186_bw()) {
            final double d0 = this.field_70165_t + (this.lerpX - this.field_70165_t) / this.lerpSteps;
            final double d2 = this.field_70163_u + (this.lerpY - this.field_70163_u) / this.lerpSteps;
            final double d3 = this.field_70161_v + (this.lerpZ - this.field_70161_v) / this.lerpSteps;
            final double d4 = MathHelper.func_76138_g(this.lerpYaw - this.field_70177_z);
            this.field_70177_z += (float)(d4 / this.lerpSteps);
            this.field_70125_A += (float)((this.lerpPitch - this.field_70125_A) / this.lerpSteps);
            --this.lerpSteps;
            this.func_70107_b(d0, d2, d3);
            this.func_70101_b(this.field_70177_z, this.field_70125_A);
        }
    }
    
    public void func_184445_a(final boolean left, final boolean right) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.DATA_ID_PADDLE[0], (Object)left);
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.DATA_ID_PADDLE[1], (Object)right);
    }
    
    @SideOnly(Side.CLIENT)
    public float func_184448_a(final int side, final float limbSwing) {
        return this.func_184457_a(side) ? ((float)MathHelper.func_151238_b(this.paddlePositions[side] - 0.39269909262657166, (double)this.paddlePositions[side], (double)limbSwing)) : 0.0f;
    }
    
    private Status getBoatStatus() {
        final Status entitybopboat$status = this.getUnderwaterStatus();
        if (entitybopboat$status != null) {
            this.waterLevel = this.func_174813_aQ().field_72337_e;
            return entitybopboat$status;
        }
        if (this.checkInWater()) {
            return Status.IN_WATER;
        }
        final float f = this.func_184441_l();
        if (f > 0.0f) {
            this.boatGlide = f;
            return Status.ON_LAND;
        }
        return Status.IN_AIR;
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
        Label_0207_Outer:
            while (k2 < l) {
                float f = 0.0f;
                int l2 = i;
            Label_0207:
                while (true) {
                    while (l2 < j) {
                        for (int i3 = i2; i3 < j2; ++i3) {
                            blockpos$pooledmutableblockpos.func_181079_c(l2, k2, i3);
                            final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                            if (iblockstate.func_185904_a() == Material.field_151586_h) {
                                f = Math.max(f, BlockLiquid.func_190973_f(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos));
                            }
                            if (f >= 1.0f) {
                                break Label_0207;
                            }
                        }
                        ++l2;
                        continue Label_0207_Outer;
                        ++k2;
                        continue Label_0207_Outer;
                    }
                    if (f < 1.0f) {
                        final float f2 = blockpos$pooledmutableblockpos.func_177956_o() + f;
                        return f2;
                    }
                    continue Label_0207;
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
                                    f += iblockstate.func_177230_c().getSlipperiness(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos, (Entity)this);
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
        try {
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockpos$pooledmutableblockpos.func_181079_c(k2, l2, i3);
                        final IBlockState iblockstate = this.field_70170_p.func_180495_p((BlockPos)blockpos$pooledmutableblockpos);
                        if (iblockstate.func_185904_a() == Material.field_151586_h) {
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
    private Status getUnderwaterStatus() {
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
                        if (iblockstate.func_185904_a() == Material.field_151586_h && d0 < BlockLiquid.func_190972_g(iblockstate, (IBlockAccess)this.field_70170_p, (BlockPos)blockpos$pooledmutableblockpos)) {
                            if ((int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0) {
                                final Status entitybopboat$status = Status.UNDER_FLOWING_WATER;
                                return entitybopboat$status;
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
        return flag ? Status.UNDER_WATER : null;
    }
    
    private void updateMotion() {
        final double d0 = -0.03999999910593033;
        double d2 = this.func_189652_ae() ? 0.0 : -0.03999999910593033;
        double d3 = 0.0;
        this.momentum = 0.05f;
        if (this.previousStatus == Status.IN_AIR && this.status != Status.IN_AIR && this.status != Status.ON_LAND) {
            this.waterLevel = this.func_174813_aQ().field_72338_b + this.field_70131_O;
            this.func_70107_b(this.field_70165_t, this.func_184451_k() - this.field_70131_O + 0.101, this.field_70161_v);
            this.field_70181_x = 0.0;
            this.lastYd = 0.0;
            this.status = Status.IN_WATER;
        }
        else {
            if (this.status == Status.IN_WATER) {
                d3 = (this.waterLevel - this.func_174813_aQ().field_72338_b) / this.field_70131_O;
                this.momentum = 0.9f;
            }
            else if (this.status == Status.UNDER_FLOWING_WATER) {
                d2 = -7.0E-4;
                this.momentum = 0.9f;
            }
            else if (this.status == Status.UNDER_WATER) {
                d3 = 0.009999999776482582;
                this.momentum = 0.45f;
            }
            else if (this.status == Status.IN_AIR) {
                this.momentum = 0.9f;
            }
            else if (this.status == Status.ON_LAND) {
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
    
    private void controlBoat() {
        if (this.func_184207_aI()) {
            float f = 0.0f;
            if (this.leftInputDown) {
                --this.deltaRotation;
            }
            if (this.rightInputDown) {
                ++this.deltaRotation;
            }
            if (this.rightInputDown != this.leftInputDown && !this.forwardInputDown && !this.backInputDown) {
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
            this.func_184445_a((this.rightInputDown && !this.leftInputDown) || this.forwardInputDown, (this.leftInputDown && !this.rightInputDown) || this.forwardInputDown);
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
        compound.func_74778_a("Type", this.getBOPBoatType().getName());
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        if (compound.func_150297_b("Type", 8)) {
            this.setBoatType(Type.getTypeFromString(compound.func_74779_i("Type")));
        }
    }
    
    public boolean func_184230_a(final EntityPlayer player, final EnumHand hand) {
        if (player.func_70093_af()) {
            return false;
        }
        if (!this.field_70170_p.field_72995_K && this.outOfControlTicks < 60.0f) {
            player.func_184220_m((Entity)this);
        }
        return true;
    }
    
    protected void func_184231_a(final double y, final boolean onGroundIn, final IBlockState state, final BlockPos pos) {
        this.lastYd = this.field_70181_x;
        if (!this.func_184218_aH()) {
            if (onGroundIn) {
                if (this.field_70143_R > 3.0f) {
                    if (this.status != Status.ON_LAND) {
                        this.field_70143_R = 0.0f;
                        return;
                    }
                    this.func_180430_e(this.field_70143_R, 1.0f);
                    if (!this.field_70170_p.field_72995_K && !this.field_70128_L) {
                        this.func_70106_y();
                        if (this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
                            for (int i = 0; i < 3; ++i) {
                                this.func_70099_a(new ItemStack(Item.func_150898_a(BOPBlocks.planks_0), 1, this.getBOPBoatType().getMetadata()), 0.0f);
                            }
                            for (int j = 0; j < 2; ++j) {
                                this.func_145778_a(Items.field_151055_y, 1, 0.0f);
                            }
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
    
    public boolean func_184457_a(final int side) {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityBOPBoat.DATA_ID_PADDLE[side]) && this.func_184179_bs() != null;
    }
    
    public void func_70266_a(final float damageTaken) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.DAMAGE_TAKEN, (Object)damageTaken);
    }
    
    public float func_70271_g() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityBOPBoat.DAMAGE_TAKEN);
    }
    
    public void func_70265_b(final int timeSinceHit) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.TIME_SINCE_HIT, (Object)timeSinceHit);
    }
    
    public int func_70268_h() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityBOPBoat.TIME_SINCE_HIT);
    }
    
    public void func_70269_c(final int forwardDirection) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.FORWARD_DIRECTION, (Object)forwardDirection);
    }
    
    public int func_70267_i() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityBOPBoat.FORWARD_DIRECTION);
    }
    
    public void setBoatType(final Type boatType) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.BOAT_TYPE, (Object)boatType.ordinal());
    }
    
    public void setBoatType(final int boatType) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBOPBoat.BOAT_TYPE, (Object)boatType);
    }
    
    public Type getBOPBoatType() {
        return Type.byId((int)this.field_70180_af.func_187225_a((DataParameter)EntityBOPBoat.BOAT_TYPE));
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
        this.leftInputDown = p_184442_1_;
        this.rightInputDown = p_184442_2_;
        this.forwardInputDown = p_184442_3_;
        this.backInputDown = p_184442_4_;
    }
    
    protected void func_184200_o(final Entity passenger) {
        super.func_184200_o(passenger);
        if (this.func_184186_bw() && this.lerpSteps > 0) {
            this.lerpSteps = 0;
            this.field_70165_t = this.lerpX;
            this.field_70163_u = this.lerpY;
            this.field_70161_v = this.lerpZ;
            this.field_70177_z = (float)this.lerpYaw;
            this.field_70125_A = (float)this.lerpPitch;
        }
    }
    
    static {
        TIME_SINCE_HIT = EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187192_b);
        FORWARD_DIRECTION = EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187192_b);
        DAMAGE_TAKEN = EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187193_c);
        BOAT_TYPE = EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187192_b);
        DATA_ID_PADDLE = new DataParameter[] { EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187198_h), EntityDataManager.func_187226_a((Class)EntityBOPBoat.class, DataSerializers.field_187198_h) };
    }
    
    public enum Status
    {
        IN_WATER, 
        UNDER_WATER, 
        UNDER_FLOWING_WATER, 
        ON_LAND, 
        IN_AIR;
    }
    
    public enum Type
    {
        SACRED_OAK(BOPWoods.SACRED_OAK.ordinal(), "sacred_oak"), 
        CHERRY(BOPWoods.CHERRY.ordinal(), "cherry"), 
        UMBRAN(BOPWoods.UMBRAN.ordinal(), "umbran"), 
        FIR(BOPWoods.FIR.ordinal(), "fir"), 
        ETHEREAL(BOPWoods.ETHEREAL.ordinal(), "ethereal"), 
        MAGIC(BOPWoods.MAGIC.ordinal(), "magic"), 
        MANGROVE(BOPWoods.MAGIC.ordinal(), "mangrove"), 
        PALM(BOPWoods.MAGIC.ordinal(), "palm"), 
        REDWOOD(BOPWoods.MAGIC.ordinal(), "redwood"), 
        WILLOW(BOPWoods.MAGIC.ordinal(), "willow"), 
        PINE(BOPWoods.MAGIC.ordinal(), "pine"), 
        HELLBARK(BOPWoods.MAGIC.ordinal(), "hellbark"), 
        JACARANDA(BOPWoods.MAGIC.ordinal(), "jacaranda"), 
        MAHOGANY(BOPWoods.MAGIC.ordinal(), "mahogany"), 
        EBONY(BOPWoods.MAGIC.ordinal(), "ebony"), 
        EUCALYPTUS(BOPWoods.MAGIC.ordinal(), "eucalyptus");
        
        private final String name;
        private final int metadata;
        
        private Type(final int metadataIn, final String nameIn) {
            this.name = nameIn;
            this.metadata = metadataIn;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public static Type byId(int id) {
            if (id < 0 || id >= values().length) {
                id = 0;
            }
            return values()[id];
        }
        
        public static Type getTypeFromString(final String nameIn) {
            for (int i = 0; i < values().length; ++i) {
                if (values()[i].getName().equals(nameIn)) {
                    return values()[i];
                }
            }
            return values()[0];
        }
    }
}
