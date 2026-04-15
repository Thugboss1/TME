// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.Set;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.api.energy.wires.WireApi;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityBreakerSwitch extends TileEntityImmersiveConnectable implements IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IAdvancedDirectionalTile, IEBlockInterfaces.IActiveState, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IRedstoneOutput, IOBJModelCallback<IBlockState>
{
    public int rotation;
    public EnumFacing facing;
    public int wires;
    public boolean active;
    public boolean inverted;
    public BlockPos endOfLeftConnection;
    
    public TileEntityBreakerSwitch() {
        this.rotation = 0;
        this.facing = EnumFacing.NORTH;
        this.wires = 0;
        this.active = false;
        this.inverted = false;
        this.endOfLeftConnection = null;
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    protected boolean canTakeMV() {
        return true;
    }
    
    @Override
    protected boolean canTakeHV() {
        return false;
    }
    
    @Override
    public boolean allowEnergyToPass(final ImmersiveNetHandler.Connection con) {
        return this.active;
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        return (cableType.isEnergyWire() || "REDSTONE".equals(cableType.getCategory())) && (!"HV".equals(cableType.getCategory()) || this.canTakeHV()) && this.wires < 2 && (this.limitType == null || WireApi.canMix(cableType, this.limitType));
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        if (this.limitType == null) {
            this.limitType = cableType;
        }
        ++this.wires;
        this.onConnectionChange();
    }
    
    @Override
    public WireType getCableLimiter(final TargetingInfo target) {
        return this.limitType;
    }
    
    @Override
    public void removeCable(final ImmersiveNetHandler.Connection connection) {
        final WireType type = (connection != null) ? connection.cableType : null;
        if (type == null) {
            this.wires = 0;
        }
        else {
            --this.wires;
        }
        if (this.wires <= 0) {
            this.limitType = null;
        }
        this.onConnectionChange();
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("rotation", this.rotation);
        nbt.func_74768_a("wires", this.wires);
        nbt.func_74757_a("active", this.active);
        nbt.func_74757_a("inverted", this.inverted);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.rotation = nbt.func_74762_e("rotation");
        this.wires = nbt.func_74762_e("wires");
        this.active = nbt.func_74767_n("active");
        this.inverted = nbt.func_74767_n("inverted");
        this.onConnectionChange();
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final Matrix4 mat = new Matrix4(this.facing);
        mat.translate(0.5, 0.5, 0.0).rotate(1.5707963267948966 * this.rotation, 0.0, 0.0, 1.0).translate(-0.5, -0.5, 0.0);
        if (this.endOfLeftConnection == null) {
            this.calculateLeftConn(mat);
        }
        final boolean isLeft = con.end.equals((Object)this.endOfLeftConnection) || con.start.equals((Object)this.endOfLeftConnection);
        final Vec3d ret = mat.apply(new Vec3d(isLeft ? 0.25 : 0.75, 0.5, 0.125));
        return ret;
    }
    
    protected void calculateLeftConn(final Matrix4 transform) {
        final Vec3d leftVec = transform.apply(new Vec3d(-1.0, 0.5, 0.5)).func_178786_a(0.0, 0.5, 0.5);
        final EnumFacing dir = EnumFacing.func_176737_a((float)leftVec.field_72450_a, (float)leftVec.field_72448_b, (float)leftVec.field_72449_c);
        int maxDiff = Integer.MIN_VALUE;
        final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
        if (conns != null) {
            for (final ImmersiveNetHandler.Connection c : conns) {
                final Vec3i diff = (Vec3i)(this.field_174879_c.equals((Object)c.start) ? c.end.func_177973_b((Vec3i)this.field_174879_c) : c.start.func_177973_b((Vec3i)this.field_174879_c));
                int val = 0;
                switch (dir.func_176740_k()) {
                    case X: {
                        val = diff.func_177958_n();
                        break;
                    }
                    case Y: {
                        val = diff.func_177956_o();
                        break;
                    }
                    case Z: {
                        val = diff.func_177952_p();
                        break;
                    }
                }
                val *= dir.func_176743_c().func_179524_a();
                if (val > maxDiff) {
                    maxDiff = val;
                    this.endOfLeftConnection = ((this.field_174879_c == c.end) ? c.start : c.end);
                }
            }
        }
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.inverted = !this.inverted;
            ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsSignal." + (this.inverted ? "invertedOn" : "invertedOff"), new Object[0]));
            if (this.wires > 1) {
                ImmersiveNetHandler.INSTANCE.resetCachedIndirectConnections(this.field_145850_b, this.field_174879_c);
            }
            this.notifyNeighbours();
        }
        else {
            this.rotation = (this.rotation + 3) % 4;
            this.onConnectionChange();
        }
        return true;
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (!Utils.isHammer(heldItem)) {
            this.active = !this.active;
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.direSwitch, SoundCategory.BLOCKS, 2.5f, 1.0f);
            if (this.wires > 1) {
                ImmersiveNetHandler.INSTANCE.resetCachedIndirectConnections(this.field_145850_b, this.field_174879_c);
            }
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), (int)(this.active ? 1 : 0), 0);
            this.notifyNeighbours();
        }
        return true;
    }
    
    public void notifyNeighbours() {
        this.func_70296_d();
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(f), this.func_145838_q(), true);
        }
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (super.func_145842_c(id, arg)) {
            return true;
        }
        this.active = (id == 1);
        this.markContainingBlockForUpdate(null);
        return true;
    }
    
    @Override
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return IEProperties.BOOLEANS[0];
    }
    
    @Override
    public boolean getIsActive() {
        return this.active;
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return 0;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    public float[] getBlockBounds() {
        Vec3d start = new Vec3d(0.25, 0.1875, 0.0);
        Vec3d end = new Vec3d(0.75, 0.8125, 0.5);
        final Matrix4 mat = new Matrix4(this.facing);
        mat.translate(0.5, 0.5, 0.0).rotate(1.5707963267948966 * this.rotation, 0.0, 0.0, 1.0).translate(-0.5, -0.5, 0.0);
        start = mat.apply(start);
        end = mat.apply(end);
        return new float[] { (float)start.field_72450_a, (float)start.field_72448_b, (float)start.field_72449_c, (float)end.field_72450_a, (float)end.field_72448_b, (float)end.field_72449_c };
    }
    
    @Override
    public int getWeakRSOutput(final IBlockState state, final EnumFacing side) {
        return (this.active ^ this.inverted) ? 15 : 0;
    }
    
    @Override
    public int getStrongRSOutput(final IBlockState state, final EnumFacing side) {
        return (side.func_176734_d() == this.facing && (this.active ^ this.inverted)) ? 15 : 0;
    }
    
    @Override
    public boolean canConnectRedstone(final IBlockState state, final EnumFacing side) {
        return true;
    }
    
    @Override
    public Optional<TRSRTransformation> applyTransformations(final IBlockState object, final String group, Optional<TRSRTransformation> transform) {
        Matrix4 mat = transform.isPresent() ? new Matrix4(transform.get().getMatrix()) : new Matrix4();
        mat = mat.translate(0.5, 0.0, 0.5).rotate(1.5707963267948966 * this.rotation, 0.0, 1.0, 0.0).translate(-0.5, 0.0, -0.5);
        transform = Optional.of(new TRSRTransformation(mat.toMatrix4f()));
        return transform;
    }
    
    @Override
    public String getCacheKey(final IBlockState object) {
        return this.rotation + "," + this.facing.func_176745_a() + "," + this.active;
    }
    
    @Override
    public void onDirectionalPlacement(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        EnumFacing f = EnumFacing.SOUTH;
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            final float xFromMid = hitX - 0.5f;
            final float zFromMid = hitZ - 0.5f;
            final float max = Math.max(Math.abs(xFromMid), Math.abs(zFromMid));
            if (max == Math.abs(xFromMid)) {
                f = ((xFromMid < 0.0f) ? EnumFacing.WEST : EnumFacing.EAST);
            }
            else {
                f = ((zFromMid < 0.0f) ? EnumFacing.NORTH : EnumFacing.SOUTH);
            }
            if ((side == EnumFacing.UP && f.func_176740_k() == EnumFacing.Axis.Z) || side == EnumFacing.DOWN) {
                f = f.func_176734_d();
            }
        }
        this.rotation = f.func_176736_b();
    }
    
    protected void onConnectionChange() {
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            this.endOfLeftConnection = null;
            ImmersiveEngineering.proxy.clearConnectionModelCache();
            final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
            if (conns != null) {
                for (final ImmersiveNetHandler.Connection c : conns) {
                    c.catenaryVertices = null;
                    this.field_145850_b.func_175704_b(c.end, c.end);
                    final Set<ImmersiveNetHandler.Connection> connsThere = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, c.end);
                    if (connsThere != null) {
                        for (final ImmersiveNetHandler.Connection c2 : connsThere) {
                            if (c2.end.equals((Object)this.field_174879_c)) {
                                c2.catenaryVertices = null;
                            }
                        }
                    }
                }
            }
        }
        if (this.field_145850_b != null) {
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        if (c.end.equals((Object)this.endOfLeftConnection)) {
            this.endOfLeftConnection = newEnd;
        }
        return true;
    }
}
