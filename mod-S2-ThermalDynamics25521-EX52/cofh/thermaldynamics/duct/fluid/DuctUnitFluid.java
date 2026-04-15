// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.thermaldynamics.duct.attachments.servo.ServoFluid;
import net.minecraft.util.math.RayTraceResult;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.raytracer.RayTracer;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.network.PacketTileInfo;
import cofh.core.network.PacketHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import cofh.thermaldynamics.duct.attachments.filter.IFilterFluid;
import cofh.thermaldynamics.duct.attachments.filter.IFilterAttachment;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketBase;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class DuctUnitFluid extends DuctUnit<DuctUnitFluid, GridFluid, Cache>
{
    private static DuctUnitFluid lightingUpdate;
    public byte internalSideCounter;
    public FluidStack mySavedFluid;
    public FluidStack myRenderFluid;
    public FluidStack fluidForGrid;
    public FluidStack myConnectionFluid;
    
    public DuctUnitFluid(final TileGrid parent, final Duct duct) {
        super(parent, duct);
    }
    
    @Override
    protected Cache[] createTileCache() {
        return new Cache[6];
    }
    
    @Override
    protected DuctUnitFluid[] createDuctCache() {
        return new DuctUnitFluid[6];
    }
    
    @Override
    public boolean tickPass(final int pass) {
        if (!super.tickPass(pass)) {
            return false;
        }
        if (this.parent.attachmentData != null) {
            for (final Attachment attachment : this.parent.attachmentData.attachments) {
                if (attachment != null && attachment.tickUnit() == DuctToken.FLUID) {
                    attachment.tick(pass);
                }
            }
        }
        if (this.grid == null) {
            return true;
        }
        if (pass == 0) {
            final int available = ((GridFluid)this.grid).toDistribute;
            int sent = 0;
            for (int i = this.internalSideCounter; i < 6 && sent < available; ++i) {
                sent += this.transfer(i, available - sent, false, ((GridFluid)this.grid).myTank.getFluid(), true);
                if (sent >= available) {
                    this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                    break;
                }
            }
            for (int i = 0; i < this.internalSideCounter && sent < available; ++i) {
                sent += this.transfer(i, available - sent, false, ((GridFluid)this.grid).myTank.getFluid(), true);
                if (sent >= available) {
                    this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                    break;
                }
            }
        }
        return true;
    }
    
    public int transfer(final int available, final boolean simulate, final FluidStack base, final boolean drainGridTank) {
        int sent = 0;
        for (int i = this.internalSideCounter; i < 6 && sent < available; ++i) {
            sent += this.transfer(i, available - sent, simulate, base, drainGridTank);
            if (sent >= available) {
                this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                break;
            }
        }
        for (int i = 0; i < this.internalSideCounter && sent < available; ++i) {
            sent += this.transfer(i, available - sent, simulate, base, drainGridTank);
            if (sent >= available) {
                this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                break;
            }
        }
        return sent;
    }
    
    public int transfer(final int bSide, final int available, final boolean simulate, final FluidStack fluid, final boolean drainGridTank) {
        if (fluid == null) {
            return 0;
        }
        final Cache cache = ((Cache[])this.tileCache)[bSide];
        if (cache == null) {
            return 0;
        }
        final EnumFacing facing = EnumFacing.field_82609_l[bSide ^ 0x1];
        if (!cache.tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing)) {
            return 0;
        }
        final IFluidHandler capability = cache.getHandler(facing.ordinal());
        if (capability == null) {
            return 0;
        }
        if (!cache.filter.allowFluid(fluid)) {
            return 0;
        }
        FluidStack tempFluid = fluid.copy();
        tempFluid.amount = available;
        final int amountSent = capability.fill(tempFluid, false);
        if (amountSent <= 0) {
            return 0;
        }
        if (simulate) {
            return amountSent;
        }
        if (drainGridTank) {
            tempFluid = ((GridFluid)this.grid).myTank.drain(amountSent, true);
        }
        else {
            tempFluid.amount = amountSent;
        }
        return capability.fill(tempFluid, true);
    }
    
    @Override
    public int getLightValue() {
        if (this.isOpaque()) {
            return 0;
        }
        final int fullEnough = 4;
        final int level = Math.min(this.getRenderFluidLevel(), fullEnough);
        int light = FluidHelper.getFluidLuminosity(this.getConnectionFluid()) * level / fullEnough;
        if (DuctUnitFluid.lightingUpdate != null && DuctUnitFluid.lightingUpdate != this) {
            --light;
        }
        return light & ~light >> 31;
    }
    
    public void updateLighting() {
        DuctUnitFluid.lightingUpdate = this;
        this.parent.updateLighting();
        DuctUnitFluid.lightingUpdate = null;
    }
    
    public void updateFluid() {
        if (!this.isOpaque()) {
            this.sendRenderPacket();
        }
    }
    
    public FluidStack getFluidForGrid() {
        return this.fluidForGrid;
    }
    
    public void setFluidForGrid(final FluidStack fluidForGrid) {
        this.fluidForGrid = fluidForGrid;
    }
    
    public boolean isOpaque() {
        return this.getDuctType().opaque;
    }
    
    @Override
    public boolean shouldRenderInPass(final int pass) {
        return !this.getDuctType().opaque && this.myRenderFluid != null && super.shouldRenderInPass(pass);
    }
    
    public FluidStack getConnectionFluid() {
        if (ServerHelper.isClientWorld(this.parent.func_145831_w())) {
            return this.myRenderFluid;
        }
        return (this.grid == null) ? this.myConnectionFluid : ((GridFluid)this.grid).getFluid();
    }
    
    public boolean canStoreFluid() {
        return true;
    }
    
    @Override
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
        if (ServerHelper.isClientWorld(this.world())) {
            final byte b = payload.getByte();
            this.handleTileInfoPacketType(payload, b);
        }
    }
    
    public void handleTileInfoPacketType(final PacketBase payload, final byte b) {
        if (b == 3) {
            this.myRenderFluid = payload.getFluidStack();
            BlockHelper.callBlockUpdate(this.world(), this.pos());
        }
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitFluid, GridFluid, Cache> getToken() {
        return DuctToken.FLUID;
    }
    
    @Override
    public GridFluid createGrid() {
        return new GridFluid(this.world());
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitFluid, GridFluid, Cache> adjDuct, final byte side, final byte oppositeSide) {
        final DuctUnitFluid ductUnitFluid = adjDuct.cast();
        final FluidStack myFluid = this.getConnectionFluid();
        if (myFluid != null) {
            final FluidStack connectionFluid = ductUnitFluid.getConnectionFluid();
            if (connectionFluid != null && !myFluid.isFluidEqual(connectionFluid)) {
                return false;
            }
        }
        return true;
    }
    
    @Nullable
    @Override
    public Cache cacheTile(@Nonnull final TileEntity tile, final byte side) {
        if (tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[side ^ 0x1])) {
            final Attachment attachment = this.parent.getAttachment(side);
            IFilterFluid filter;
            if (attachment instanceof IFilterAttachment) {
                filter = ((IFilterAttachment)attachment).getFluidFilter();
            }
            else {
                filter = IFilterFluid.nullFilter;
            }
            return new Cache(tile, filter);
        }
        return null;
    }
    
    public int getRenderFluidLevel() {
        if (this.myRenderFluid != null) {
            return this.myRenderFluid.amount;
        }
        if (this.grid != null) {
            return ((GridFluid)this.grid).getRenderLevel();
        }
        if (this.myConnectionFluid != null) {
            return this.myConnectionFluid.amount;
        }
        return 0;
    }
    
    @Override
    public void writeToTilePacket(final PacketBase payload) {
        if (this.grid != null) {
            payload.addFluidStack(((GridFluid)this.grid).getRenderFluid());
        }
        else {
            payload.addFluidStack(this.myConnectionFluid);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        this.myRenderFluid = payload.getFluidStack();
    }
    
    public void sendRenderPacket() {
        if (this.grid == null) {
            return;
        }
        if (!this.getDuctType().opaque) {
            this.updateLighting();
            final PacketTileInfo myPayload = this.newPacketTileInfo();
            myPayload.addByte((byte)3);
            myPayload.addFluidStack(((GridFluid)this.grid).getRenderFluid());
            PacketHandler.sendToAllAround((PacketBase)myPayload, (TileEntity)this.parent);
        }
    }
    
    public boolean matchesFilter(final EnumFacing from, final FluidStack resource) {
        final Cache cache = ((Cache[])this.tileCache)[from.ordinal()];
        return from == null || cache == null || cache.filter.allowFluid(resource);
    }
    
    public boolean isOpen(final EnumFacing from) {
        return this.grid != null && (from == null || ((this.isOutput(from.ordinal()) || this.isInput(from.ordinal())) && this.parent.getConnectionType(from.ordinal()).allowTransfer));
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        if (this.grid != null && ((GridFluid)this.grid).hasValidFluid()) {
            this.mySavedFluid = ((GridFluid)this.grid).getNodeShare(this);
            if (this.mySavedFluid != null) {
                this.mySavedFluid.writeToNBT(nbt);
            }
            nbt.func_74782_a("ConnFluid", (NBTBase)new NBTTagCompound());
            (this.myConnectionFluid = ((GridFluid)this.grid).getConnectionFluid()).writeToNBT(nbt.func_74775_l("ConnFluid"));
        }
        else {
            this.mySavedFluid = null;
            this.myConnectionFluid = null;
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.fluidForGrid = FluidStack.loadFluidStackFromNBT(nbt);
        if (nbt.func_74764_b("ConnFluid")) {
            this.myConnectionFluid = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("ConnFluid"));
        }
    }
    
    @Override
    public void onPlaced(final EntityLivingBase living, final ItemStack stack) {
        if (ServerHelper.isClientWorld(this.world())) {
            return;
        }
        FluidStack fluidStack = null;
        if (living instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)living;
            RayTraceResult retrace;
            try {
                BlockDuct.IGNORE_RAY_TRACE.set(this.pos());
                retrace = RayTracer.retrace(player, false);
            }
            finally {
                BlockDuct.IGNORE_RAY_TRACE.set(null);
            }
            if (retrace != null && retrace.field_178784_b != null) {
                final EnumFacing sideHit = retrace.field_178784_b.func_176734_d();
                final DuctUnitFluid fluids = IDuctHolder.getTokenFromTile(this.world().func_175625_s(this.pos().func_177972_a(sideHit)), DuctToken.FLUID);
                if (fluids != null) {
                    fluidStack = fluids.getConnectionFluid();
                }
            }
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tileEntity = this.world().func_175625_s(this.pos().func_177972_a(facing));
            final DuctUnitFluid fluids2 = IDuctHolder.getTokenFromTile(tileEntity, DuctToken.FLUID);
            if (fluids2 != null) {
                final FluidStack connectionFluid = fluids2.getConnectionFluid();
                if (fluidStack == null) {
                    fluidStack = connectionFluid;
                }
                else if (connectionFluid != null && !fluidStack.isFluidEqual(connectionFluid)) {
                    this.parent.setConnectionType(facing.ordinal(), ConnectionType.BLOCKED);
                    ((TileGrid)tileEntity).setConnectionType(facing.ordinal() ^ 0x1, ConnectionType.BLOCKED);
                    ((TileGrid)tileEntity).callBlockUpdate();
                }
            }
        }
    }
    
    @Override
    public boolean isInputTile(@Nullable final TileEntity tile, final byte side) {
        return !(tile instanceof IDuctHolder) && this.parent.getAttachment(side) instanceof ServoFluid;
    }
    
    public int[] getRenderFluidConnections() {
        final int[] connections = new int[6];
        for (int i = 0; i < 6; ++i) {
            connections[i] = this.parent.getVisualConnectionType(i).ordinal();
        }
        return connections;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.getFluidCapability(facing));
    }
    
    public IFluidHandler getFluidCapability(final EnumFacing from) {
        if (this.grid == null) {
            return (IFluidHandler)EmptyFluidHandler.INSTANCE;
        }
        return (IFluidHandler)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
            public IFluidTankProperties[] getTankProperties() {
                final FluidStack info = (DuctUnitFluid.this.grid != null) ? ((GridFluid)DuctUnitFluid.this.grid).myTank.getInfo().fluid : null;
                final int capacity = (DuctUnitFluid.this.grid != null) ? ((GridFluid)DuctUnitFluid.this.grid).myTank.getInfo().capacity : 0;
                return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info, capacity, DuctUnitFluid.this.isOpen(from), DuctUnitFluid.this.isOpen(from)) };
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                if (resource != null && DuctUnitFluid.this.isOpen(from) && DuctUnitFluid.this.matchesFilter(from, resource)) {
                    return ((GridFluid)DuctUnitFluid.this.grid).myTank.fill(resource, doFill);
                }
                return 0;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                if (DuctUnitFluid.this.isOpen(from)) {
                    return ((GridFluid)DuctUnitFluid.this.grid).myTank.drain(resource, doDrain);
                }
                return null;
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                if (DuctUnitFluid.this.isOpen(from)) {
                    return ((GridFluid)DuctUnitFluid.this.grid).myTank.drain(maxDrain, doDrain);
                }
                return null;
            }
        });
    }
    
    static {
        DuctUnitFluid.lightingUpdate = null;
    }
    
    public static class Cache
    {
        public TileEntity tile;
        public IFilterFluid filter;
        
        public Cache(final TileEntity tile, @Nonnull final IFilterFluid filter) {
            this.tile = tile;
            this.filter = filter;
        }
        
        public IFluidHandler getHandler(final int side) {
            if (this.tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[side])) {
                return (IFluidHandler)this.tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[side]);
            }
            return null;
        }
    }
    
    public class TileFluidPackets
    {
        public static final byte GUI_BUTTON = 0;
        public static final byte SET_FILTER = 1;
        public static final byte FILTERS = 2;
        public static final byte UPDATE_RENDER = 3;
        public static final byte TEMPERATURE = 4;
    }
}
