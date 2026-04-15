// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import appeng.parts.PartModel;
import appeng.api.exceptions.FailedConnectionException;
import appeng.core.AELog;
import appeng.api.AEApi;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGridNode;
import java.util.EnumSet;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.GridFlags;
import appeng.me.helpers.IGridProxyable;
import net.minecraft.item.ItemStack;
import appeng.api.networking.IGridConnection;
import appeng.me.helpers.AENetworkProxy;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;
import appeng.parts.PartBasicState;

public class PartToggleBus extends PartBasicState
{
    @PartModels
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_OFF;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_ON;
    @PartModels
    public static final ResourceLocation MODEL_STATUS_HAS_CHANNEL;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    private static final int REDSTONE_FLAG = 4;
    private final AENetworkProxy outerProxy;
    private IGridConnection connection;
    private boolean hasRedstone;
    
    public PartToggleBus(final ItemStack is) {
        super(is);
        this.outerProxy = new AENetworkProxy(this, "outer", ItemStack.field_190927_a, true);
        this.hasRedstone = false;
        this.getProxy().setIdlePowerUsage(0.0);
        this.getOuterProxy().setIdlePowerUsage(0.0);
        this.getProxy().setFlags(new GridFlags[0]);
        this.getOuterProxy().setFlags(new GridFlags[0]);
    }
    
    @Override
    protected int populateFlags(final int cf) {
        return cf | (this.getIntention() ? 4 : 0);
    }
    
    public boolean hasRedstoneFlag() {
        return (this.getClientFlags() & 0x4) == 0x4;
    }
    
    protected boolean getIntention() {
        return this.getHost().hasRedstone(this.getSide());
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.GLASS;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 16.0);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        final boolean oldHasRedstone = this.hasRedstone;
        this.hasRedstone = this.getHost().hasRedstone(this.getSide());
        if (this.hasRedstone != oldHasRedstone) {
            this.updateInternalState();
            this.getHost().markForUpdate();
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.getOuterProxy().readFromNBT(extra);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.getOuterProxy().writeToNBT(extra);
    }
    
    @Override
    public void removeFromWorld() {
        super.removeFromWorld();
        this.getOuterProxy().invalidate();
    }
    
    @Override
    public void addToWorld() {
        super.addToWorld();
        this.getOuterProxy().onReady();
        this.hasRedstone = this.getHost().hasRedstone(this.getSide());
        this.updateInternalState();
    }
    
    @Override
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity tile) {
        super.setPartHostInfo(side, host, tile);
        this.outerProxy.setValidSides(EnumSet.of(side.getFacing()));
    }
    
    @Override
    public IGridNode getExternalFacingNode() {
        return this.getOuterProxy().getNode();
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 5.0f;
    }
    
    @Override
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
        super.onPlacement(player, hand, held, side);
        this.getOuterProxy().setOwner(player);
    }
    
    private void updateInternalState() {
        final boolean intention = this.getIntention();
        if (intention == (this.connection == null) && this.getProxy().getNode() != null && this.getOuterProxy().getNode() != null) {
            if (intention) {
                try {
                    this.connection = AEApi.instance().grid().createGridConnection(this.getProxy().getNode(), this.getOuterProxy().getNode());
                }
                catch (final FailedConnectionException e) {
                    AELog.debug(e);
                }
            }
            else {
                this.connection.destroy();
                this.connection = null;
            }
        }
    }
    
    AENetworkProxy getOuterProxy() {
        return this.outerProxy;
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.hasRedstoneFlag() && this.isActive() && this.isPowered()) {
            return PartToggleBus.MODELS_HAS_CHANNEL;
        }
        if (this.hasRedstoneFlag() && this.isPowered()) {
            return PartToggleBus.MODELS_ON;
        }
        return PartToggleBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/toggle_bus_base");
        MODEL_STATUS_OFF = new ResourceLocation("appliedenergistics2", "part/toggle_bus_status_off");
        MODEL_STATUS_ON = new ResourceLocation("appliedenergistics2", "part/toggle_bus_status_on");
        MODEL_STATUS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/toggle_bus_status_has_channel");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartToggleBus.MODEL_BASE, PartToggleBus.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartToggleBus.MODEL_BASE, PartToggleBus.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartToggleBus.MODEL_BASE, PartToggleBus.MODEL_STATUS_HAS_CHANNEL });
    }
}
