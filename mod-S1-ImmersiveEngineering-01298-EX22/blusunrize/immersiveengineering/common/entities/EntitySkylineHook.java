// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Objects;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.CapabilitySkyhookData;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.SkylineHelper;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nonnull;
import java.util.Comparator;
import java.util.Optional;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageSkyhookSync;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import java.util.Collection;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.entity.Entity;

public class EntitySkylineHook extends Entity
{
    public static final double GRAVITY = 10.0;
    private static final double MAX_SPEED = 2.5;
    private static final double LIMIT_SPEED = 0.25;
    public static final double MOVE_SPEED_HOR = 0.25;
    public static final double MOVE_SPEED_VERT = 0.1;
    private ImmersiveNetHandler.Connection connection;
    public double linePos;
    public double horizontalSpeed;
    private double angle;
    public double friction;
    public EnumHand hand;
    private boolean limitSpeed;
    private final Set<BlockPos> ignoreCollisions;
    
    public EntitySkylineHook(final World world) {
        super(world);
        this.friction = 0.99;
        this.ignoreCollisions = new HashSet<BlockPos>();
        this.func_70105_a(0.125f, 0.125f);
    }
    
    public EntitySkylineHook(final World world, final ImmersiveNetHandler.Connection connection, final double linePos, final EnumHand hand, final double horSpeed, final boolean limitSpeed) {
        this(world);
        this.hand = hand;
        this.limitSpeed = limitSpeed;
        this.setConnectionAndPos(connection, linePos, horSpeed);
        final float f1 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * 180.0 / 3.141592653589793) + 90.0f;
        this.field_70125_A = (float)(Math.atan2(f1, this.field_70181_x) * 180.0 / 3.141592653589793) - 90.0f;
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
    }
    
    public void setConnectionAndPos(final ImmersiveNetHandler.Connection c, final double linePos, final double speed) {
        this.linePos = linePos;
        this.horizontalSpeed = speed;
        this.connection = c;
        final Vec3d pos = this.connection.getVecAt(this.linePos).func_178787_e(new Vec3d((Vec3i)this.connection.start));
        this.func_70012_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, this.field_70177_z, this.field_70125_A);
        this.func_70107_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
        if (!this.connection.vertical) {
            this.angle = Math.atan2(this.connection.across.field_72449_c, this.connection.across.field_72450_a);
        }
        this.ignoreCollisions.clear();
        final IImmersiveConnectable iicStart = ApiUtils.toIIC(c.start, this.field_70170_p, false);
        final IImmersiveConnectable iicEnd = ApiUtils.toIIC(c.end, this.field_70170_p, false);
        if (iicStart != null && iicEnd != null) {
            this.ignoreCollisions.addAll(iicStart.getIgnored(iicEnd));
            this.ignoreCollisions.addAll(iicEnd.getIgnored(iicStart));
        }
    }
    
    protected void func_70088_a() {
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double p_70112_1_) {
        double d1 = this.func_174813_aQ().func_72320_b() * 4.0;
        d1 *= 64.0;
        return p_70112_1_ < d1 * d1;
    }
    
    public void func_70071_h_() {
        if (this.field_70173_aa == 1 && this.field_70170_p.field_72995_K) {
            ImmersiveEngineering.proxy.startSkyhookSound(this);
        }
        EntityPlayer player = null;
        final List<Entity> list = this.func_184188_bt();
        if (!list.isEmpty() && list.get(0) instanceof EntityPlayer) {
            player = (EntityPlayer)list.get(0);
        }
        if (this.connection == null || player == null || (this.hand != null && player.func_184586_b(this.hand).func_77973_b() != IEContent.itemSkyhook)) {
            if (!this.field_70170_p.field_72995_K) {
                this.func_70106_y();
            }
            return;
        }
        if (this.field_70173_aa % 5 == 0 && !this.field_70170_p.field_72995_K) {
            this.sendUpdatePacketTo(player);
        }
        boolean moved = false;
        double horSpeedToUse = this.horizontalSpeed;
        double inLineDirection;
        if (this.connection.vertical) {
            inLineDirection = -player.field_191988_bg * Math.sin(Math.toRadians(player.field_70125_A)) * Math.signum(this.connection.across.field_72448_b);
        }
        else {
            final float forward = player.field_191988_bg;
            final double strafing = player.field_70702_br;
            final double playerAngle = Math.toRadians(player.field_70177_z) + 1.5707963267948966;
            final double angleToLine = playerAngle - this.angle;
            inLineDirection = Math.cos(angleToLine) * forward + Math.sin(angleToLine) * strafing;
        }
        if (inLineDirection != 0.0) {
            final double slope = this.connection.getSlopeAt(this.linePos);
            final double slopeInDirection = Math.signum(inLineDirection) * slope;
            double speed = 0.1;
            double slopeFactor = 1.0;
            if (!this.connection.vertical) {
                final double lambda = Math.atan(slopeInDirection) / 1.5707963267948966;
                speed = lambda * 0.1 + (1.0 - lambda) * 0.25;
                slopeFactor = 1.0 / Math.sqrt(1.0 + slope * slope);
            }
            if (slopeInDirection > -0.1) {
                this.horizontalSpeed = (3.0 * this.horizontalSpeed + inLineDirection * speed * slopeFactor) / 4.0;
                moved = true;
            }
        }
        BlockPos switchingAtPos = null;
        if (!moved) {
            double deltaVHor;
            if (this.connection.vertical) {
                deltaVHor = -10.0 * Math.signum(this.connection.across.field_72448_b);
            }
            else {
                final double param = (this.linePos * this.connection.horizontalLength - this.connection.catOffsetX) / this.connection.catA;
                final double pos = Math.exp(param);
                final double neg = 1.0 / pos;
                final double cosh = (pos + neg) / 2.0;
                final double sinh = (pos - neg) / 2.0;
                final double vSquared = this.horizontalSpeed * this.horizontalSpeed * cosh * cosh * 20.0 * 20.0;
                deltaVHor = -sinh / (cosh * cosh) * (10.0 + vSquared / (this.connection.catA * cosh));
            }
            this.horizontalSpeed += deltaVHor / 400.0;
        }
        if (this.limitSpeed) {
            final double totSpeed = this.getSpeed();
            final double max = this.limitSpeed ? 0.25 : 2.5;
            if (totSpeed > max) {
                this.horizontalSpeed *= max / totSpeed;
            }
        }
        if (this.horizontalSpeed > 0.0) {
            final double distToEnd = this.connection.horizontalLength * (1.0 - this.linePos);
            if (this.horizontalSpeed > distToEnd) {
                switchingAtPos = this.connection.end;
                horSpeedToUse = distToEnd;
            }
        }
        else {
            final double distToStart = -this.connection.horizontalLength * this.linePos;
            if (this.horizontalSpeed < distToStart) {
                switchingAtPos = this.connection.start;
                horSpeedToUse = distToStart;
            }
        }
        this.horizontalSpeed *= this.friction;
        this.linePos += horSpeedToUse / this.connection.horizontalLength;
        final Vec3d pos2 = this.connection.getVecAt(this.linePos);
        final double posXTemp = pos2.field_72450_a + this.connection.start.func_177958_n();
        final double posYTemp = pos2.field_72448_b + this.connection.start.func_177956_o();
        final double posZTemp = pos2.field_72449_c + this.connection.start.func_177952_p();
        this.field_70159_w = posXTemp - this.field_70165_t;
        this.field_70179_y = posZTemp - this.field_70161_v;
        this.field_70181_x = posYTemp - this.field_70163_u;
        if (!this.isValidPosition(posXTemp, posYTemp, posZTemp, (EntityLivingBase)player)) {
            this.func_70106_y();
            return;
        }
        this.field_70165_t = posXTemp;
        this.field_70163_u = posYTemp;
        this.field_70161_v = posZTemp;
        super.func_70071_h_();
        final float f1 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * 180.0 / 3.141592653589793) + 90.0f;
        this.field_70125_A = (float)(Math.atan2(f1, this.field_70181_x) * 180.0 / 3.141592653589793) - 90.0f;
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
            for (int j = 0; j < 4; ++j) {
                final float f2 = 0.25f;
                this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * f2, this.field_70163_u - this.field_70181_x * f2, this.field_70161_v - this.field_70179_y * f2, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
            }
        }
        final double dx = this.field_70165_t - this.field_70169_q;
        final double dy = this.field_70163_u - this.field_70167_r;
        final double dz = this.field_70161_v - this.field_70166_s;
        final int distTrvl = Math.round(MathHelper.func_76133_a(dx * dx + dy * dy + dz * dz) * 100.0f);
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        if (switchingAtPos != null) {
            this.switchConnection(switchingAtPos, player, horSpeedToUse);
        }
    }
    
    private void sendUpdatePacketTo(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            ImmersiveEngineering.packetHandler.sendTo((IMessage)new MessageSkyhookSync(this), (EntityPlayerMP)player);
        }
    }
    
    public void switchConnection(final BlockPos posForSwitch, final EntityPlayer player, final double lastHorSpeed) {
        Optional<ImmersiveNetHandler.Connection> line = Optional.empty();
        final Set<ImmersiveNetHandler.Connection> possible = ImmersiveNetHandler.INSTANCE.getConnections(this.field_70170_p, posForSwitch);
        if (possible != null) {
            final Vec3d look = player.func_70040_Z();
            line = possible.stream().filter(c -> !c.hasSameConnectors(this.connection)).filter(c -> c.getSubVertices(this.field_70170_p)[0].func_72438_d(this.func_174791_d().func_178786_a((double)c.start.func_177958_n(), (double)c.start.func_177956_o(), (double)c.start.func_177952_p())) < 0.6).max(Comparator.comparingDouble(c -> {
                c.getSubVertices(this.field_70170_p);
                return c.across.func_72432_b().func_72430_b(look);
            }));
        }
        if (line.isPresent()) {
            final ImmersiveNetHandler.Connection newCon = line.get();
            newCon.getSubVertices(this.field_70170_p);
            final double oldSpeedPerHor = getSpeedPerHor(this.connection, posForSwitch.equals((Object)this.connection.start) ? 0.0 : 1.0);
            final double newSpeedPerHor = getSpeedPerHor(newCon, 0.0);
            final double horConversionFactor = oldSpeedPerHor / newSpeedPerHor;
            this.setConnectionAndPos(newCon, Math.abs(this.horizontalSpeed - lastHorSpeed) * horConversionFactor, Math.abs(this.horizontalSpeed) * horConversionFactor);
            this.sendUpdatePacketTo(player);
        }
        else {
            this.func_70106_y();
        }
    }
    
    private static double getSpeedPerHor(final ImmersiveNetHandler.Connection connection, final double pos) {
        if (connection.vertical) {
            return 1.0;
        }
        final double slope = connection.getSlopeAt(pos);
        return Math.sqrt(slope * slope + 1.0);
    }
    
    public boolean isValidPosition(final double x, final double y, final double z, @Nonnull final EntityLivingBase player) {
        final double tolerance = this.connection.vertical ? 5.0 : 10.0;
        final double radius = player.field_70130_N / 2.0f;
        final double height = player.field_70131_O;
        final double yOffset = this.func_70042_X() + player.func_70033_W();
        final AxisAlignedBB playerBB = new AxisAlignedBB(x - radius, y + yOffset, z - radius, x + radius, y + yOffset + height, z + radius);
        final double playerHeight = playerBB.field_72337_e - playerBB.field_72338_b;
        final AxisAlignedBB feet = new AxisAlignedBB(playerBB.field_72340_a, playerBB.field_72338_b, playerBB.field_72339_c, playerBB.field_72336_d, playerBB.field_72338_b + 0.05 * playerHeight, playerBB.field_72334_f);
        final List<AxisAlignedBB> boxes = SkylineHelper.getCollisionBoxes((Entity)player, playerBB, this.field_70170_p, this.ignoreCollisions);
        double totalCollisionVolume = 0.0;
        double totalCollisionArea = 0.0;
        final double playerVolume = this.getVolume(playerBB);
        final double playerArea = playerVolume / playerHeight;
        for (final AxisAlignedBB box : boxes) {
            final AxisAlignedBB intersection = box.func_191500_a(playerBB);
            totalCollisionVolume += this.getVolume(intersection);
            if (totalCollisionVolume * tolerance > playerVolume) {
                return false;
            }
            if (this.connection.vertical || !box.func_72326_a(feet)) {
                continue;
            }
            final AxisAlignedBB feetIntersect = box.func_191500_a(feet);
            totalCollisionArea += (feetIntersect.field_72336_d - feetIntersect.field_72340_a) * (feetIntersect.field_72334_f - feetIntersect.field_72339_c);
            if (totalCollisionArea > 0.5 * playerArea) {
                return false;
            }
        }
        return true;
    }
    
    private double getVolume(final AxisAlignedBB box) {
        return (box.field_72336_d - box.field_72340_a) * (box.field_72337_e - box.field_72338_b) * (box.field_72334_f - box.field_72339_c);
    }
    
    @Nullable
    public Entity func_184179_bs() {
        final List<Entity> list = this.func_184188_bt();
        return list.isEmpty() ? null : list.get(0);
    }
    
    public boolean shouldRiderSit() {
        return false;
    }
    
    public boolean func_82150_aj() {
        return true;
    }
    
    public boolean func_90999_ad() {
        return false;
    }
    
    public boolean func_96092_aw() {
        return false;
    }
    
    public double func_70042_X() {
        return -2.0;
    }
    
    protected void func_70014_b(final NBTTagCompound nbt) {
    }
    
    protected void func_70037_a(final NBTTagCompound nbt) {
    }
    
    public float func_70111_Y() {
        return 0.0f;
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
        this.func_70106_y();
        return true;
    }
    
    public boolean func_184186_bw() {
        return false;
    }
    
    private void handleDismount(final Entity passenger) {
        passenger.func_70634_a(this.field_70165_t, this.field_70163_u + this.func_70042_X() + passenger.func_70033_W(), this.field_70161_v);
        passenger.field_70159_w = this.field_70159_w;
        passenger.field_70181_x = this.field_70181_x;
        passenger.field_70179_y = this.field_70179_y;
        if (this.field_70181_x < 0.0) {
            passenger.field_70143_R = SkylineHelper.fallDistanceFromSpeed(this.field_70181_x);
            passenger.field_70122_E = false;
        }
        if (passenger.hasCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP)) {
            Objects.requireNonNull(passenger.getCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP)).release();
        }
        if (this.hand != null && passenger instanceof EntityPlayer) {
            final ItemStack held = ((EntityPlayer)passenger).func_184586_b(this.hand);
            if (held.func_77973_b() == IEContent.itemSkyhook) {
                ((EntityPlayer)passenger).func_184811_cZ().func_185145_a((Item)IEContent.itemSkyhook, 10);
            }
        }
    }
    
    protected void func_184225_p(final Entity passenger) {
        super.func_184225_p(passenger);
        if (!this.field_70170_p.field_72995_K) {
            ApiUtils.addFutureServerTask(this.field_70170_p, () -> this.handleDismount(passenger));
        }
        else {
            ApiUtils.callFromOtherThread(Minecraft.func_71410_x()::func_152344_a, () -> this.handleDismount(passenger));
        }
    }
    
    public void func_70080_a(final double x, final double y, final double z, final float yaw, final float pitch) {
    }
    
    public ImmersiveNetHandler.Connection getConnection() {
        return this.connection;
    }
    
    public double getSpeed() {
        if (this.connection == null) {
            return 0.0;
        }
        if (this.connection.vertical) {
            return Math.abs(this.horizontalSpeed);
        }
        final double slope = this.connection.getSlopeAt(this.linePos);
        return Math.abs(this.horizontalSpeed) * Math.sqrt(1.0 + slope * slope);
    }
}
