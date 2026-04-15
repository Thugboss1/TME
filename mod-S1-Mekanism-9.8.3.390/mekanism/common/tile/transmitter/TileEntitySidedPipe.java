// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.IExtendedBlockState;
import mekanism.common.block.property.PropertyConnection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.TextComponentString;
import mekanism.api.EnumColor;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Collection;
import net.minecraft.util.math.Vec3d;
import mekanism.common.util.MultipartUtils;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.ITextComponent;
import mekanism.common.util.TextComponentGroup;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import mcmultipart.api.multipart.IMultipart;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.integration.multipart.MultipartTileNetworkJoiner;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.integration.multipart.MultipartMekanism;
import net.minecraft.util.math.BlockPos;
import mekanism.common.block.BlockTransmitter;
import mekanism.common.block.states.BlockStateTransmitter;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.api.transmitters.TransmissionType;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tier.BaseTier;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import mekanism.api.transmitters.ITransmitter;
import mekanism.api.IConfigurable;
import mekanism.api.transmitters.IBlockableConnection;
import mekanism.common.base.ITileNetwork;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntitySidedPipe extends TileEntity implements ITileNetwork, IBlockableConnection, IConfigurable, ITransmitter, ITickable
{
    public int delayTicks;
    public byte currentAcceptorConnections;
    public byte currentTransmitterConnections;
    public boolean sendDesc;
    private boolean redstonePowered;
    private boolean redstoneReactive;
    public boolean forceUpdate;
    private boolean redstoneSet;
    public ConnectionType[] connectionTypes;
    public TileEntity[] cachedAcceptors;
    
    public TileEntitySidedPipe() {
        this.currentAcceptorConnections = 0;
        this.currentTransmitterConnections = 0;
        this.sendDesc = false;
        this.redstonePowered = false;
        this.redstoneReactive = false;
        this.forceUpdate = true;
        this.redstoneSet = false;
        this.connectionTypes = new ConnectionType[] { ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL };
        this.cachedAcceptors = new TileEntity[6];
    }
    
    public static boolean connectionMapContainsSide(final byte connections, final EnumFacing side) {
        final byte tester = (byte)(1 << side.ordinal());
        return (connections & tester) > 0;
    }
    
    public static byte setConnectionBit(final byte connections, final boolean toSet, final EnumFacing side) {
        return (byte)((connections & ~(byte)(1 << side.ordinal())) | (byte)((toSet ? 1 : 0) << side.ordinal()));
    }
    
    public static ConnectionType getConnectionType(final EnumFacing side, final byte allConnections, final byte transmitterConnections, final ConnectionType[] types) {
        if (!connectionMapContainsSide(allConnections, side)) {
            return ConnectionType.NONE;
        }
        if (connectionMapContainsSide(transmitterConnections, side)) {
            return ConnectionType.NORMAL;
        }
        return types[side.ordinal()];
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            if (this.delayTicks == 5) {
                this.delayTicks = 6;
                this.refreshConnections();
            }
            else if (this.delayTicks < 5) {
                ++this.delayTicks;
            }
        }
        else {
            if (this.forceUpdate) {
                this.refreshConnections();
                this.forceUpdate = false;
            }
            if (this.sendDesc) {
                Mekanism.packetHandler.sendUpdatePacket(this);
                this.sendDesc = false;
            }
        }
    }
    
    public BaseTier getBaseTier() {
        return BaseTier.BASIC;
    }
    
    public void setBaseTier(final BaseTier baseTier) {
    }
    
    public boolean handlesRedstone() {
        return true;
    }
    
    public boolean renderCenter() {
        return false;
    }
    
    public byte getPossibleTransmitterConnections() {
        byte connections = 0;
        if (this.handlesRedstone() && this.redstoneReactive && this.redstonePowered) {
            return connections;
        }
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            if (this.canConnectMutual(side)) {
                final TileEntity tileEntity = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()) && TransmissionType.checkTransmissionType(CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()), this.getTransmitterType().getTransmission()) && this.isValidTransmitter(tileEntity)) {
                    connections |= (byte)(1 << side.ordinal());
                }
            }
        }
        return connections;
    }
    
    public boolean getPossibleAcceptorConnection(final EnumFacing side) {
        if (this.handlesRedstone() && this.redstoneReactive && this.redstonePowered) {
            return false;
        }
        if (this.canConnectMutual(side)) {
            final TileEntity tileEntity = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
            if (this.isValidAcceptor(tileEntity, side)) {
                if (this.cachedAcceptors[side.ordinal()] != tileEntity) {
                    this.cachedAcceptors[side.ordinal()] = tileEntity;
                    this.markDirtyAcceptor(side);
                }
                return true;
            }
        }
        if (this.cachedAcceptors[side.ordinal()] != null) {
            this.cachedAcceptors[side.ordinal()] = null;
            this.markDirtyAcceptor(side);
        }
        return false;
    }
    
    public boolean getPossibleTransmitterConnection(final EnumFacing side) {
        if (this.handlesRedstone() && this.redstoneReactive && this.redstonePowered) {
            return false;
        }
        if (this.canConnectMutual(side)) {
            final TileEntity tileEntity = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
            return CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()) && TransmissionType.checkTransmissionType(CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()), this.getTransmitterType().getTransmission()) && this.isValidTransmitter(tileEntity);
        }
        return false;
    }
    
    public byte getPossibleAcceptorConnections() {
        byte connections = 0;
        if (this.handlesRedstone() && this.redstoneReactive && this.redstonePowered) {
            return connections;
        }
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            Label_0207: {
                if (this.canConnectMutual(side)) {
                    final Coord4D coord = new Coord4D(this.func_174877_v(), this.func_145831_w()).offset(side);
                    if (!this.func_145831_w().field_72995_K && !coord.exists(this.func_145831_w())) {
                        this.forceUpdate = true;
                        break Label_0207;
                    }
                    final TileEntity tileEntity = coord.getTileEntity((IBlockAccess)this.func_145831_w());
                    if (this.isValidAcceptor(tileEntity, side)) {
                        if (this.cachedAcceptors[side.ordinal()] != tileEntity) {
                            this.cachedAcceptors[side.ordinal()] = tileEntity;
                            this.markDirtyAcceptor(side);
                        }
                        connections |= (byte)(1 << side.ordinal());
                        break Label_0207;
                    }
                }
                if (this.cachedAcceptors[side.ordinal()] != null) {
                    this.cachedAcceptors[side.ordinal()] = null;
                    this.markDirtyAcceptor(side);
                }
            }
        }
        return connections;
    }
    
    public byte getAllCurrentConnections() {
        return (byte)(this.currentTransmitterConnections | this.currentAcceptorConnections);
    }
    
    public boolean isValidTransmitter(final TileEntity tileEntity) {
        return true;
    }
    
    public List<AxisAlignedBB> getCollisionBoxes() {
        final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final int ord = side.ordinal();
            final byte connections = this.getAllCurrentConnections();
            if (connectionMapContainsSide(connections, side)) {
                list.add((this.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) ? BlockTransmitter.smallSides[ord] : BlockTransmitter.largeSides[ord]);
            }
        }
        list.add((this.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) ? BlockTransmitter.smallSides[6] : BlockTransmitter.largeSides[6]);
        return list;
    }
    
    public abstract BlockStateTransmitter.TransmitterType getTransmitterType();
    
    public List<AxisAlignedBB> getCollisionBoxes(final AxisAlignedBB entityBox) {
        final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final int ord = side.ordinal();
            final byte connections = this.getAllCurrentConnections();
            if (connectionMapContainsSide(connections, side)) {
                final AxisAlignedBB box = (this.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) ? BlockTransmitter.smallSides[ord] : BlockTransmitter.largeSides[ord];
                if (box.func_72326_a(entityBox)) {
                    list.add(box);
                }
            }
        }
        final AxisAlignedBB box2 = (this.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.SMALL) ? BlockTransmitter.smallSides[6] : BlockTransmitter.largeSides[6];
        if (box2.func_72326_a(entityBox)) {
            list.add(box2);
        }
        return list;
    }
    
    public abstract boolean isValidAcceptor(final TileEntity p0, final EnumFacing p1);
    
    public boolean canConnectMutual(final EnumFacing side) {
        if (!this.canConnect(side)) {
            return false;
        }
        final BlockPos testPos = this.func_174877_v().func_177972_a(side);
        final TileEntity tile = MekanismUtils.getTileEntity(this.field_145850_b, testPos);
        return !CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.BLOCKABLE_CONNECTION_CAPABILITY, side.func_176734_d()) || CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.BLOCKABLE_CONNECTION_CAPABILITY, side.func_176734_d()).canConnect(side.func_176734_d());
    }
    
    public boolean canConnect(final EnumFacing side) {
        if (this.connectionTypes[side.ordinal()] == ConnectionType.NONE) {
            return false;
        }
        if (this.handlesRedstone()) {
            if (!this.redstoneSet) {
                if (this.redstoneReactive) {
                    this.redstonePowered = MekanismUtils.isGettingPowered(this.func_145831_w(), new Coord4D(this.func_174877_v(), this.func_145831_w()));
                }
                else {
                    this.redstonePowered = false;
                }
                this.redstoneSet = true;
            }
            if (this.redstoneReactive && this.redstonePowered) {
                return false;
            }
        }
        return !Mekanism.hooks.MCMPLoaded || MultipartMekanism.hasConnectionWith(this, side);
    }
    
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.currentTransmitterConnections = dataStream.readByte();
            this.currentAcceptorConnections = dataStream.readByte();
            for (int i = 0; i < 6; ++i) {
                this.connectionTypes[i] = ConnectionType.values()[dataStream.readInt()];
            }
            this.func_70296_d();
            MekanismUtils.updateBlock(this.field_145850_b, this.field_174879_c);
        }
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        if (Mekanism.hooks.MCMPLoaded) {
            MultipartTileNetworkJoiner.addMultipartHeader(this, data, null);
        }
        data.add((Object)this.currentTransmitterConnections);
        data.add((Object)this.currentAcceptorConnections);
        for (int i = 0; i < 6; ++i) {
            data.add((Object)this.connectionTypes[i].ordinal());
        }
        return data;
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.redstoneReactive = nbtTags.func_74767_n("redstoneReactive");
        for (int i = 0; i < 6; ++i) {
            this.connectionTypes[i] = ConnectionType.values()[nbtTags.func_74762_e("connection" + i)];
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("redstoneReactive", this.redstoneReactive);
        for (int i = 0; i < 6; ++i) {
            nbtTags.func_74768_a("connection" + i, this.connectionTypes[i].ordinal());
        }
        return nbtTags;
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbtTags = super.func_189517_E_();
        nbtTags.func_74768_a("tier", this.getBaseTier().ordinal());
        return nbtTags;
    }
    
    protected void onRefresh() {
    }
    
    public void refreshConnections() {
        if (this.handlesRedstone()) {
            final boolean previouslyPowered = this.redstonePowered;
            if (this.redstoneReactive) {
                this.redstonePowered = MekanismUtils.isGettingPowered(this.func_145831_w(), new Coord4D(this.func_174877_v(), this.func_145831_w()));
            }
            else {
                this.redstonePowered = false;
            }
            if (previouslyPowered != this.redstonePowered) {
                this.markDirtyTransmitters();
            }
            this.redstoneSet = true;
        }
        if (!this.func_145831_w().field_72995_K) {
            final byte possibleTransmitters = this.getPossibleTransmitterConnections();
            final byte possibleAcceptors = this.getPossibleAcceptorConnections();
            byte newlyEnabledTransmitters = 0;
            if ((possibleTransmitters | possibleAcceptors) != this.getAllCurrentConnections()) {
                this.sendDesc = true;
                if (possibleTransmitters != this.currentTransmitterConnections) {
                    newlyEnabledTransmitters = (byte)(possibleTransmitters ^ this.currentTransmitterConnections);
                    newlyEnabledTransmitters &= (byte)~this.currentTransmitterConnections;
                }
            }
            this.currentTransmitterConnections = possibleTransmitters;
            this.currentAcceptorConnections = possibleAcceptors;
            if (newlyEnabledTransmitters != 0) {
                this.recheckConnections(newlyEnabledTransmitters);
            }
        }
    }
    
    public void refreshConnections(final EnumFacing side) {
        if (!this.func_145831_w().field_72995_K) {
            final boolean possibleTransmitter = this.getPossibleTransmitterConnection(side);
            final boolean possibleAcceptor = this.getPossibleAcceptorConnection(side);
            boolean transmitterChanged = false;
            if ((possibleTransmitter || possibleAcceptor) != connectionMapContainsSide(this.getAllCurrentConnections(), side)) {
                this.sendDesc = true;
                if (possibleTransmitter != connectionMapContainsSide(this.currentTransmitterConnections, side)) {
                    transmitterChanged = possibleTransmitter;
                }
            }
            this.currentTransmitterConnections = setConnectionBit(this.currentTransmitterConnections, possibleTransmitter, side);
            this.currentAcceptorConnections = setConnectionBit(this.currentAcceptorConnections, possibleAcceptor, side);
            if (transmitterChanged) {
                this.recheckConnection(side);
            }
        }
    }
    
    protected void recheckConnections(final byte newlyEnabledTransmitters) {
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            if (connectionMapContainsSide(newlyEnabledTransmitters, side)) {
                final TileEntity tileEntity = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
                if (tileEntity instanceof TileEntitySidedPipe) {
                    ((TileEntitySidedPipe)tileEntity).refreshConnections();
                }
            }
        }
    }
    
    protected void recheckConnection(final EnumFacing side) {
    }
    
    protected void onModeChange(final EnumFacing side) {
        this.markDirtyAcceptor(side);
        if (this.getPossibleTransmitterConnections() != this.currentTransmitterConnections) {
            this.markDirtyTransmitters();
        }
        this.func_70296_d();
    }
    
    protected void markDirtyTransmitters() {
        this.notifyTileChange();
    }
    
    protected void markDirtyAcceptor(final EnumFacing side) {
    }
    
    public abstract void onWorldJoin();
    
    public abstract void onWorldSeparate();
    
    public void func_145843_s() {
        this.onWorldSeparate();
        super.func_145843_s();
    }
    
    public void func_145829_t() {
        this.onWorldJoin();
        super.func_145829_t();
    }
    
    public void onChunkUnload() {
        this.onWorldSeparate();
        super.onChunkUnload();
    }
    
    public void onAdded() {
        this.onWorldJoin();
        this.refreshConnections();
    }
    
    public void onLoad() {
        this.onWorldJoin();
        if (this.getPossibleTransmitterConnections() != this.currentTransmitterConnections) {
            this.refreshConnections();
        }
        super.onLoad();
    }
    
    public void onNeighborTileChange(final EnumFacing side) {
        this.refreshConnections(side);
    }
    
    public void onNeighborBlockChange(final EnumFacing side) {
        this.refreshConnections();
    }
    
    public void onPartChanged(final IMultipart part) {
        final byte transmittersBefore = this.currentTransmitterConnections;
        this.refreshConnections();
        if (transmittersBefore != this.currentTransmitterConnections) {
            this.markDirtyTransmitters();
        }
    }
    
    public ConnectionType getConnectionType(final EnumFacing side) {
        return getConnectionType(side, this.getAllCurrentConnections(), this.currentTransmitterConnections, this.connectionTypes);
    }
    
    public List<EnumFacing> getConnections(final ConnectionType type) {
        final List<EnumFacing> sides = new ArrayList<EnumFacing>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            if (this.getConnectionType(side) == type) {
                sides.add(side);
            }
        }
        return sides;
    }
    
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        if (this.func_145831_w().field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final RayTraceResult hit = this.reTrace(this.func_145831_w(), this.func_174877_v(), player);
        if (hit == null) {
            return EnumActionResult.PASS;
        }
        EnumFacing hitSide = this.sideHit(hit.subHit + 1);
        if (hitSide == null) {
            if (this.connectionTypes[side.ordinal()] != ConnectionType.NONE && this.onConfigure(player, 6, side) == EnumActionResult.SUCCESS) {
                return EnumActionResult.SUCCESS;
            }
            hitSide = side;
        }
        if (hitSide != null) {
            this.connectionTypes[hitSide.ordinal()] = this.connectionTypes[hitSide.ordinal()].next();
            this.sendDesc = true;
            this.onModeChange(EnumFacing.func_82600_a(hitSide.ordinal()));
            this.refreshConnections();
            this.notifyTileChange();
            player.func_145747_a((ITextComponent)new TextComponentGroup().translation("tooltip.configurator.modeChange").string(" ").translation(this.connectionTypes[hitSide.ordinal()].translationKey()));
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    private RayTraceResult reTrace(final World world, final BlockPos pos, final EntityPlayer player) {
        final Pair<Vec3d, Vec3d> vecs = MultipartUtils.getRayTraceVectors(player);
        final MultipartUtils.AdvancedRayTraceResult result = MultipartUtils.collisionRayTrace(this.func_174877_v(), (Vec3d)vecs.getLeft(), (Vec3d)vecs.getRight(), this.getCollisionBoxes());
        return (result == null) ? null : result.hit;
    }
    
    protected EnumFacing sideHit(final int boxIndex) {
        final List<EnumFacing> list = new ArrayList<EnumFacing>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final byte connections = this.getAllCurrentConnections();
            if (connectionMapContainsSide(connections, side)) {
                list.add(side);
            }
        }
        if (boxIndex < list.size()) {
            return list.get(boxIndex);
        }
        return null;
    }
    
    protected EnumActionResult onConfigure(final EntityPlayer player, final int part, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    public EnumColor getRenderColor() {
        return null;
    }
    
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        if (!this.func_145831_w().field_72995_K && this.handlesRedstone()) {
            this.redstoneReactive ^= true;
            this.refreshConnections();
            this.notifyTileChange();
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " Redstone sensitivity turned " + EnumColor.INDIGO + (this.redstoneReactive ? "on." : "off.")));
        }
        return EnumActionResult.SUCCESS;
    }
    
    public List<String> getVisibleGroups() {
        final List<String> visible = new ArrayList<String>();
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            visible.add(side.func_176610_l() + this.getConnectionType(side).func_176610_l().toUpperCase());
        }
        return visible;
    }
    
    public IBlockState getExtendedState(final IBlockState state) {
        final PropertyConnection connectionProp = new PropertyConnection(this.getAllCurrentConnections(), this.currentTransmitterConnections, this.connectionTypes, this.renderCenter());
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)OBJModel.OBJProperty.INSTANCE, (Object)new OBJModel.OBJState((List)this.getVisibleGroups(), true)).withProperty((IUnlistedProperty)PropertyConnection.INSTANCE, (Object)connectionProp);
    }
    
    public void notifyTileChange() {
        MekanismUtils.notifyLoadedNeighborsOfTileChange(this.func_145831_w(), new Coord4D(this.func_174877_v(), this.func_145831_w()));
    }
    
    public boolean canRenderBreaking() {
        return false;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == Capabilities.TILE_NETWORK_CAPABILITY || capability == Capabilities.BLOCKABLE_CONNECTION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == Capabilities.TILE_NETWORK_CAPABILITY || capability == Capabilities.BLOCKABLE_CONNECTION_CAPABILITY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public enum ConnectionType implements IStringSerializable
    {
        NORMAL, 
        PUSH, 
        PULL, 
        NONE;
        
        public ConnectionType next() {
            if (this.ordinal() == values().length - 1) {
                return ConnectionType.NORMAL;
            }
            return values()[this.ordinal() + 1];
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public String translationKey() {
            return "mekanism.pipe.connectiontype." + this.func_176610_l();
        }
    }
}
