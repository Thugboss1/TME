// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntitySelectors;
import java.lang.reflect.Array;
import net.minecraft.entity.MoverType;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketSteerBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import ic2.core.util.ReflectionUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.entity.item.EntityBoat;

public abstract class EntityIC2Boat extends EntityBoat
{
    private static Method method_tickLerp;
    private static Field field_paddlePositions;
    private static Field field_previousStatus;
    private static Field field_status;
    private static Field field_outOfControlTicks;
    private static Field field_momentum;
    private static Field field_lastYd;
    private static Field field_waterLevel;
    private static Field field_boatGlide;
    private static Field field_deltaRotation;
    private static Field field_rightInputDown;
    private static Field field_leftInputDown;
    private static Field field_forwardInputDown;
    private static Field field_backInputDown;
    
    public static void init() {
        EntityIC2Boat.method_tickLerp = getMethod("tickLerp", "func_184447_s", (Class<?>[])new Class[0]);
        EntityIC2Boat.field_paddlePositions = getField("paddlePositions", "field_184470_f");
        EntityIC2Boat.field_previousStatus = getField("previousStatus", "field_184471_aG");
        EntityIC2Boat.field_status = getField("status", "field_184469_aF");
        EntityIC2Boat.field_outOfControlTicks = getField("outOfControlTicks", "field_184474_h");
        EntityIC2Boat.field_momentum = getField("momentum", "field_184472_g");
        EntityIC2Boat.field_lastYd = getField("lastYd", "field_184473_aH");
        EntityIC2Boat.field_waterLevel = getField("waterLevel", "field_184465_aD");
        EntityIC2Boat.field_boatGlide = getField("boatGlide", "field_184467_aE");
        EntityIC2Boat.field_deltaRotation = getField("deltaRotation", "field_184475_as");
        EntityIC2Boat.field_rightInputDown = getField("rightInputDown", "field_184459_aA");
        EntityIC2Boat.field_leftInputDown = getField("leftInputDown", "field_184480_az");
        EntityIC2Boat.field_forwardInputDown = getField("forwardInputDown", "field_184461_aB");
        EntityIC2Boat.field_backInputDown = getField("backInputDown", "field_184463_aC");
    }
    
    private static Field getField(final String deobfName, final String srgName) {
        return ReflectionUtil.getField(EntityBoat.class, srgName, deobfName);
    }
    
    private static Method getMethod(final String deobfName, final String srgName, final Class<?>... parameterTypes) {
        return ReflectionUtil.getMethod(EntityBoat.class, new String[] { srgName, deobfName }, parameterTypes);
    }
    
    public EntityIC2Boat(final World world) {
        super(world);
    }
    
    public void func_70071_h_() {
        final World world = this.func_130014_f_();
        try {
            EntityIC2Boat.field_previousStatus.set(this, EntityIC2Boat.field_status.get(this));
            final EntityBoat.Status status = this.getBoatStatus();
            EntityIC2Boat.field_status.set(this, status);
            if (status != EntityBoat.Status.UNDER_WATER && status != EntityBoat.Status.UNDER_FLOWING_WATER) {
                EntityIC2Boat.field_outOfControlTicks.setFloat(this, 0.0f);
            }
            else {
                EntityIC2Boat.field_outOfControlTicks.setFloat(this, EntityIC2Boat.field_outOfControlTicks.getFloat(this) + 1.0f);
            }
            if (!world.field_72995_K && EntityIC2Boat.field_outOfControlTicks.getFloat(this) >= 60.0f) {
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
            this.doEntityUpdate(world);
            EntityIC2Boat.method_tickLerp.invoke(this, new Object[0]);
            if (this.func_184186_bw()) {
                if (this.func_184188_bt().isEmpty() || !(this.func_184188_bt().get(0) instanceof EntityPlayer)) {
                    this.func_184445_a(false, false);
                }
                this.updateMotion();
                if (world.field_72995_K) {
                    this.controlBoat();
                    world.func_184135_a((Packet)new CPacketSteerBoat(this.func_184457_a(0), this.func_184457_a(1)));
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
                    final double paddlePosition = Array.getFloat(EntityIC2Boat.field_paddlePositions.get(this), i);
                    if (!this.func_174814_R() && paddlePosition % 6.283185307179586 <= 0.7853981633974483 && (paddlePosition + 0.4) % 6.283185307179586 >= 0.7853981633974483) {
                        final SoundEvent soundevent = this.func_193047_k();
                        if (soundevent != null) {
                            final Vec3d look = this.func_70676_i(1.0f);
                            world.func_184148_a((EntityPlayer)null, this.field_70165_t + ((i == 1) ? (-look.field_72449_c) : look.field_72449_c), this.field_70163_u, this.field_70161_v + ((i == 1) ? look.field_72450_a : (-look.field_72450_a)), soundevent, this.func_184176_by(), 1.0f, 0.8f + 0.4f * this.field_70146_Z.nextFloat());
                        }
                    }
                    Array.setFloat(EntityIC2Boat.field_paddlePositions.get(this), i, (float)(paddlePosition + 0.04));
                }
                else {
                    Array.setFloat(EntityIC2Boat.field_paddlePositions.get(this), i, 0.0f);
                }
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Error reflecting boat in update", e);
        }
        this.func_145775_I();
        final List<Entity> list = world.func_175674_a((Entity)this, this.func_174813_aQ().func_72314_b(0.2, -0.01, 0.2), EntitySelectors.func_188442_a((Entity)this));
        if (!list.isEmpty()) {
            final boolean flag = !world.field_72995_K && !(this.func_184179_bs() instanceof EntityPlayer);
            for (final Entity entity : list) {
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
    
    private void doEntityUpdate(final World world) {
        if (!world.field_72995_K) {
            this.func_70052_a(6, this.func_184202_aL());
        }
        this.func_70030_z();
    }
    
    private void updateMotion() {
        double generalHeightChangingValue = this.func_189652_ae() ? 0.0 : -0.04;
        double heightChange = 0.0;
        float momentum = 0.05f;
        try {
            final EntityBoat.Status status = (EntityBoat.Status)EntityIC2Boat.field_status.get(this);
            if (EntityIC2Boat.field_previousStatus.get(this) == EntityBoat.Status.IN_AIR && status != EntityBoat.Status.IN_AIR && status != EntityBoat.Status.ON_LAND) {
                EntityIC2Boat.field_waterLevel.setDouble(this, this.func_174813_aQ().field_72338_b + this.field_70131_O);
                this.func_70107_b(this.field_70165_t, this.func_184451_k() - this.field_70131_O + 0.101, this.field_70161_v);
                this.field_70181_x = 0.0;
                EntityIC2Boat.field_lastYd.setDouble(this, 0.0);
                EntityIC2Boat.field_status.set(this, EntityBoat.Status.IN_WATER);
            }
            else {
                switch (status) {
                    case IN_AIR: {
                        momentum = 0.9f;
                        break;
                    }
                    case IN_WATER: {
                        heightChange = (EntityIC2Boat.field_waterLevel.getDouble(this) - this.func_174813_aQ().field_72338_b) / this.field_70131_O;
                        momentum = 0.9f;
                        break;
                    }
                    case ON_LAND: {
                        momentum = EntityIC2Boat.field_boatGlide.getFloat(this);
                        if (this.func_184179_bs() instanceof EntityPlayer) {
                            EntityIC2Boat.field_boatGlide.setFloat(this, momentum / 2.0f);
                            break;
                        }
                        break;
                    }
                    case UNDER_FLOWING_WATER: {
                        generalHeightChangingValue = -7.0E-4;
                        momentum = 0.9f;
                        break;
                    }
                    case UNDER_WATER: {
                        heightChange = 0.01;
                        momentum = 0.45f;
                        break;
                    }
                }
                this.field_70159_w *= momentum;
                this.field_70179_y *= momentum;
                EntityIC2Boat.field_deltaRotation.setFloat(this, EntityIC2Boat.field_deltaRotation.getFloat(this) * momentum);
                this.field_70181_x += generalHeightChangingValue;
                if (heightChange > 0.0) {
                    this.field_70181_x += heightChange * 0.061538461538461535;
                    this.field_70181_x *= 0.75;
                }
            }
            EntityIC2Boat.field_momentum.setFloat(this, momentum);
        }
        catch (final Exception e) {
            throw new RuntimeException("Error reflecting boat in updateMotion", e);
        }
    }
    
    public float func_184451_k() {
        final AxisAlignedBB boundingBox = this.func_174813_aQ();
        final int minX = (int)Math.floor(boundingBox.field_72340_a);
        final int maxX = (int)Math.ceil(boundingBox.field_72336_d);
        final int minZ = (int)Math.floor(boundingBox.field_72339_c);
        final int maxZ = (int)Math.ceil(boundingBox.field_72334_f);
        final BlockPos.PooledMutableBlockPos blockPosPool = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            final World world = this.func_130014_f_();
            final int maxY = (int)Math.ceil(boundingBox.field_72337_e - EntityIC2Boat.field_lastYd.getDouble(this));
            int y = (int)Math.floor(boundingBox.field_72337_e);
        Label_0206_Outer:
            while (y < maxY) {
                float waterHeight = 0.0f;
                int x = minX;
            Label_0206:
                while (true) {
                    while (x < maxX) {
                        for (int z = minZ; z < maxZ; ++z) {
                            blockPosPool.func_181079_c(x, y, z);
                            final IBlockState block = world.func_180495_p((BlockPos)blockPosPool);
                            if (this.isWater(block)) {
                                waterHeight = Math.max(waterHeight, getBlockLiquidHeight(block, (IBlockAccess)world, (BlockPos)blockPosPool));
                            }
                            if (waterHeight >= 1.0f) {
                                break Label_0206;
                            }
                        }
                        ++x;
                        continue Label_0206_Outer;
                        ++y;
                        continue Label_0206_Outer;
                    }
                    if (waterHeight < 1.0f) {
                        return blockPosPool.func_177956_o() + waterHeight;
                    }
                    continue Label_0206;
                }
            }
            return (float)(maxY + 1);
        }
        catch (final Exception e) {
            throw new RuntimeException("Error reflecting boat in getWaterLevelAbove", e);
        }
        finally {
            blockPosPool.func_185344_t();
        }
    }
    
    private EntityBoat.Status getBoatStatus() {
        final EntityBoat.Status isUnderWater = this.getUnderwaterStatus();
        try {
            if (isUnderWater != null) {
                EntityIC2Boat.field_waterLevel.setDouble(this, this.func_174813_aQ().field_72337_e);
                return isUnderWater;
            }
            if (this.checkInWater()) {
                return EntityBoat.Status.IN_WATER;
            }
            final float glideSpeed = this.func_184441_l();
            if (glideSpeed > 0.0f) {
                EntityIC2Boat.field_boatGlide.setFloat(this, glideSpeed);
                return EntityBoat.Status.ON_LAND;
            }
            return EntityBoat.Status.IN_AIR;
        }
        catch (final Exception e) {
            throw new RuntimeException("Error reflecting boat in getBoatStatus", e);
        }
    }
    
    private boolean checkInWater() {
        final World world = this.func_130014_f_();
        final AxisAlignedBB boundingBox = this.func_174813_aQ();
        boolean isInWater = false;
        final BlockPos.PooledMutableBlockPos blockPosPool = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            double waterLevel = Double.MIN_VALUE;
            for (int x = (int)Math.floor(boundingBox.field_72340_a); x < Math.ceil(boundingBox.field_72336_d); ++x) {
                for (int y = (int)Math.floor(boundingBox.field_72338_b); y < Math.ceil(boundingBox.field_72338_b + 0.001); ++y) {
                    for (int z = (int)Math.floor(boundingBox.field_72339_c); z < Math.ceil(boundingBox.field_72334_f); ++z) {
                        blockPosPool.func_181079_c(x, y, z);
                        final IBlockState block = world.func_180495_p((BlockPos)blockPosPool);
                        if (this.isWater(block)) {
                            final float waterHeight = getLiquidHeight(block, (IBlockAccess)world, (BlockPos)blockPosPool);
                            waterLevel = Math.max(waterHeight, waterLevel);
                            isInWater |= (boundingBox.field_72338_b < waterHeight);
                        }
                    }
                }
            }
            EntityIC2Boat.field_waterLevel.setDouble(this, waterLevel);
        }
        catch (final Exception e) {
            throw new RuntimeException("Error reflecting boat in checkInWater", e);
        }
        finally {
            blockPosPool.func_185344_t();
        }
        return isInWater;
    }
    
    @Nullable
    private EntityBoat.Status getUnderwaterStatus() {
        final World world = this.func_130014_f_();
        final AxisAlignedBB boundingBox = this.func_174813_aQ();
        final double boatTop = boundingBox.field_72337_e + 0.001;
        final BlockPos.PooledMutableBlockPos blockPosPool = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            for (int x = (int)Math.floor(boundingBox.field_72340_a); x < Math.ceil(boundingBox.field_72336_d); ++x) {
                for (int y = (int)Math.floor(boundingBox.field_72337_e); y < Math.ceil(boatTop); ++y) {
                    for (int z = (int)Math.floor(boundingBox.field_72339_c); z < Math.ceil(boundingBox.field_72334_f); ++z) {
                        blockPosPool.func_181079_c(x, y, z);
                        final IBlockState block = world.func_180495_p((BlockPos)blockPosPool);
                        if (this.isWater(block) && boatTop < getLiquidHeight(block, (IBlockAccess)world, (BlockPos)blockPosPool)) {
                            return ((int)block.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0) ? EntityBoat.Status.UNDER_FLOWING_WATER : EntityBoat.Status.UNDER_WATER;
                        }
                    }
                }
            }
        }
        finally {
            blockPosPool.func_185344_t();
        }
        return null;
    }
    
    public static float getLiquidHeight(final IBlockState block, final IBlockAccess world, final BlockPos pos) {
        return pos.func_177956_o() + getBlockLiquidHeight(block, world, pos);
    }
    
    public static float getBlockLiquidHeight(final IBlockState block, final IBlockAccess world, final BlockPos pos) {
        final int liquidHeight = (int)block.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        return ((liquidHeight & 0x7) == 0x0 && world.func_180495_p(pos.func_177984_a()).func_185904_a() == block.func_185904_a()) ? 1.0f : (1.0f - BlockLiquid.func_149801_b(liquidHeight));
    }
    
    private void controlBoat() {
        if (this.func_184207_aI()) {
            float speed = 0.0f;
            try {
                final boolean left = EntityIC2Boat.field_leftInputDown.getBoolean(this);
                final boolean right = EntityIC2Boat.field_rightInputDown.getBoolean(this);
                final boolean forward = EntityIC2Boat.field_forwardInputDown.getBoolean(this);
                final boolean backward = EntityIC2Boat.field_backInputDown.getBoolean(this);
                if (left) {
                    EntityIC2Boat.field_deltaRotation.setFloat(this, EntityIC2Boat.field_deltaRotation.getFloat(this) - 1.0f);
                }
                if (right) {
                    EntityIC2Boat.field_deltaRotation.setFloat(this, EntityIC2Boat.field_deltaRotation.getFloat(this) + 1.0f);
                }
                if (right != left && !forward && !backward) {
                    speed += 0.005f;
                }
                this.field_70177_z += EntityIC2Boat.field_deltaRotation.getFloat(this);
                if (forward) {
                    speed += 0.04f;
                }
                if (backward) {
                    speed -= 0.005f;
                }
                this.field_70159_w += MathHelper.func_76126_a(-this.field_70177_z * 3.1415927f / 180.0f) * speed * this.getAccelerationFactor();
                this.field_70179_y += MathHelper.func_76134_b(this.field_70177_z * 3.1415927f / 180.0f) * speed * this.getAccelerationFactor();
                this.func_184445_a((right && !left) || forward, (left && !right) || forward);
            }
            catch (final Exception e) {
                throw new RuntimeException("Error reflecting boat in controlBoat", e);
            }
        }
    }
    
    protected void func_184231_a(final double y, final boolean onGround, final IBlockState state, final BlockPos pos) {
        final boolean expectDeath = this.field_70143_R > 3.0f && !this.field_70128_L;
        super.func_184231_a(y, onGround, state, pos);
        if (expectDeath && this.field_70128_L && this.func_130014_f_().func_82736_K().func_82766_b("doEntityDrops")) {
            super.func_70099_a(this.getBrokenItem(), 0.0f);
        }
    }
    
    public EntityItem func_70099_a(final ItemStack stack, final float offsetY) {
        if (stack.func_77973_b() == Items.field_151124_az) {
            return super.func_70099_a(this.getItem(), offsetY);
        }
        return null;
    }
    
    public ItemStack getPickedResult(final RayTraceResult target) {
        return this.getItem();
    }
    
    protected abstract ItemStack getItem();
    
    protected ItemStack getBrokenItem() {
        return this.getItem();
    }
    
    public abstract String getTexture();
    
    protected double getAccelerationFactor() {
        return 1.0;
    }
    
    protected double getTopSpeed() {
        return 0.35;
    }
    
    protected boolean isWater(final IBlockState block) {
        return block.func_185904_a() == Material.field_151586_h;
    }
}
