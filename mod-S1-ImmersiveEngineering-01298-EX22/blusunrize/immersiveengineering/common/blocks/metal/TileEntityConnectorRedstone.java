// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.api.energy.wires.redstone.RedstoneWireNetwork;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.wires.redstone.IRedstoneConnector;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityConnectorRedstone extends TileEntityImmersiveConnectable implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IRedstoneOutput, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IBlockOverlayText, IOBJModelCallback<IBlockState>, IRedstoneConnector
{
    public EnumFacing facing;
    public int ioMode;
    public int redstoneChannel;
    public boolean rsDirty;
    protected RedstoneWireNetwork wireNetwork;
    private boolean refreshWireNetwork;
    private int outputClient;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    
    public TileEntityConnectorRedstone() {
        this.facing = EnumFacing.DOWN;
        this.ioMode = 0;
        this.redstoneChannel = 0;
        this.rsDirty = false;
        this.wireNetwork = new RedstoneWireNetwork().add(this);
        this.refreshWireNetwork = false;
        this.outputClient = -1;
    }
    
    public void func_73660_a() {
        if (this.func_145830_o() && !this.field_145850_b.field_72995_K && !this.refreshWireNetwork) {
            this.refreshWireNetwork = true;
            this.wireNetwork.removeFromNetwork(null);
        }
        if (this.func_145830_o() && !this.field_145850_b.field_72995_K && this.rsDirty) {
            this.wireNetwork.updateValues();
        }
    }
    
    public int getStrongRSOutput(final IBlockState state, final EnumFacing side) {
        if (!this.isRSOutput() || side != this.facing.func_176734_d()) {
            return 0;
        }
        if (this.field_145850_b.field_72995_K) {
            return this.outputClient;
        }
        return (this.wireNetwork != null) ? this.wireNetwork.getPowerOutput(this.redstoneChannel) : 0;
    }
    
    public int getWeakRSOutput(final IBlockState state, final EnumFacing side) {
        if (!this.isRSOutput()) {
            return 0;
        }
        if (this.field_145850_b.field_72995_K) {
            return this.outputClient;
        }
        return (this.wireNetwork != null) ? this.wireNetwork.getPowerOutput(this.redstoneChannel) : 0;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final EnumFacing side) {
        return true;
    }
    
    public void setNetwork(final RedstoneWireNetwork net) {
        this.wireNetwork = net;
    }
    
    public RedstoneWireNetwork getNetwork() {
        return this.wireNetwork;
    }
    
    public void onChange() {
        if (!this.func_145837_r() && this.isRSOutput()) {
            this.func_70296_d();
            final IBlockState stateHere = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.markContainingBlockForUpdate(stateHere);
            this.markBlockForUpdate(this.field_174879_c.func_177972_a(this.facing), stateHere);
        }
    }
    
    public World getConnectorWorld() {
        return this.func_145831_w();
    }
    
    public boolean isRSInput() {
        return this.ioMode == 0;
    }
    
    public void updateInput(final byte[] signals) {
        if (this.isRSInput()) {
            signals[this.redstoneChannel] = (byte)Math.max(this.getLocalRS(), signals[this.redstoneChannel]);
        }
        this.rsDirty = false;
    }
    
    protected int getLocalRS() {
        int val = this.field_145850_b.func_175687_A(this.field_174879_c);
        if (val == 0) {
            for (final EnumFacing f : EnumFacing.field_176754_o) {
                final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(f));
                if (state.func_177230_c() == Blocks.field_150488_af && (int)state.func_177229_b((IProperty)BlockRedstoneWire.field_176351_O) > val) {
                    val = (int)state.func_177229_b((IProperty)BlockRedstoneWire.field_176351_O);
                }
            }
        }
        return val;
    }
    
    public boolean isRSOutput() {
        return this.ioMode == 1;
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.redstoneChannel = (this.redstoneChannel + 1) % 16;
        }
        else {
            this.ioMode = ((this.ioMode == 0) ? 1 : 0);
        }
        this.func_70296_d();
        this.wireNetwork.updateValues();
        this.onChange();
        this.markContainingBlockForUpdate(null);
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 254, 0);
        return true;
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        return "REDSTONE".equals(cableType.getCategory()) && (this.limitType == null || this.limitType == cableType);
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        super.connectCable(cableType, target, other);
        RedstoneWireNetwork.updateConnectors(this.field_174879_c, this.field_145850_b, this.wireNetwork);
    }
    
    @Override
    public void removeCable(@Nullable final ImmersiveNetHandler.Connection connection) {
        super.removeCable(connection);
        this.wireNetwork.removeFromNetwork(this);
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 0;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("ioMode", this.ioMode);
        nbt.func_74768_a("redstoneChannel", this.redstoneChannel);
        nbt.func_74768_a("output", (this.wireNetwork != null) ? this.wireNetwork.getPowerOutput(this.redstoneChannel) : 0);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.ioMode = nbt.func_74762_e("ioMode");
        this.redstoneChannel = nbt.func_74762_e("redstoneChannel");
        this.outputClient = nbt.func_74762_e("output");
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final EnumFacing side = this.facing.func_176734_d();
        final double conRadius = con.cableType.getRenderDiameter() / 2.0;
        return new Vec3d(0.5 - conRadius * side.func_82601_c(), 0.5 - conRadius * side.func_96559_d(), 0.5 - conRadius * side.func_82599_e());
    }
    
    public void onConnectivityUpdate(final BlockPos pos, final int dimension) {
        this.refreshWireNetwork = false;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        final int inc = this.getRenderRadiusIncrease();
        return new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - inc), (double)(this.field_174879_c.func_177956_o() - inc), (double)(this.field_174879_c.func_177952_p() - inc), (double)(this.field_174879_c.func_177958_n() + inc + 1), (double)(this.field_174879_c.func_177956_o() + inc + 1), (double)(this.field_174879_c.func_177952_p() + inc + 1));
    }
    
    int getRenderRadiusIncrease() {
        return WireType.REDSTONE.getMaxLength();
    }
    
    public float[] getBlockBounds() {
        final float length = 0.625f;
        final float wMin = 0.3125f;
        final float wMax = 0.6875f;
        switch (this.facing.func_176734_d()) {
            case UP: {
                return new float[] { wMin, 0.0f, wMin, wMax, length, wMax };
            }
            case DOWN: {
                return new float[] { wMin, 1.0f - length, wMin, wMax, 1.0f, wMax };
            }
            case SOUTH: {
                return new float[] { wMin, wMin, 0.0f, wMax, wMax, length };
            }
            case NORTH: {
                return new float[] { wMin, wMin, 1.0f - length, wMax, wMax, 1.0f };
            }
            case EAST: {
                return new float[] { 0.0f, wMin, wMin, length, wMax, wMax };
            }
            case WEST: {
                return new float[] { 1.0f - length, wMin, wMin, 1.0f, wMax, wMax };
            }
            default: {
                return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        if ("io_out".equals(group)) {
            return this.ioMode == 1;
        }
        return !"io_in".equals(group) || this.ioMode == 0;
    }
    
    @SideOnly(Side.CLIENT)
    public int getRenderColour(final IBlockState object, final String group) {
        if ("coloured".equals(group)) {
            return 0xFF000000 | EnumDyeColor.func_176764_b(this.redstoneChannel).func_193350_e();
        }
        return -1;
    }
    
    public String getCacheKey(final IBlockState object) {
        return this.redstoneChannel + ";" + this.ioMode;
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (!hammer) {
            return null;
        }
        return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.redstoneChannel", new Object[] { I18n.func_135052_a("item.fireworksCharge." + EnumDyeColor.func_176764_b(this.redstoneChannel).func_176762_d(), new Object[0]) }), I18n.func_135052_a("desc.immersiveengineering.info.blockSide.io." + this.ioMode, new Object[0]) };
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
