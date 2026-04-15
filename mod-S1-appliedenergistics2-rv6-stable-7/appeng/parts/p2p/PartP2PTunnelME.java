// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import java.util.Iterator;
import appeng.api.exceptions.FailedConnectionException;
import appeng.core.AELog;
import appeng.api.AEApi;
import java.util.ArrayList;
import appeng.me.cache.helpers.TunnelConnection;
import appeng.util.IWorldCallable;
import appeng.hooks.TickHandler;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGridNode;
import java.util.EnumSet;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.me.GridAccessException;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.GridFlags;
import appeng.me.helpers.IGridProxyable;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.me.helpers.AENetworkProxy;
import appeng.me.cache.helpers.Connections;
import appeng.api.networking.ticking.IGridTickable;

public class PartP2PTunnelME extends PartP2PTunnel<PartP2PTunnelME> implements IGridTickable
{
    private static final P2PModels MODELS;
    private final Connections connection;
    private final AENetworkProxy outerProxy;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PTunnelME.MODELS.getModels();
    }
    
    public PartP2PTunnelME(final ItemStack is) {
        super(is);
        this.connection = new Connections(this);
        this.outerProxy = new AENetworkProxy(this, "outer", ItemStack.field_190927_a, true);
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL, GridFlags.COMPRESSED_CHANNEL);
        this.outerProxy.setFlags(GridFlags.DENSE_CAPACITY, GridFlags.CANNOT_CARRY_COMPRESSED);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.outerProxy.readFromNBT(extra);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.outerProxy.writeToNBT(extra);
    }
    
    @Override
    public void onTunnelNetworkChange() {
        super.onTunnelNetworkChange();
        if (!this.isOutput()) {
            try {
                this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.DENSE_SMART;
    }
    
    @Override
    public void removeFromWorld() {
        super.removeFromWorld();
        this.outerProxy.invalidate();
    }
    
    @Override
    public void addToWorld() {
        super.addToWorld();
        this.outerProxy.onReady();
    }
    
    @Override
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity tile) {
        super.setPartHostInfo(side, host, tile);
        this.outerProxy.setValidSides(EnumSet.of(side.getFacing()));
    }
    
    @Override
    public IGridNode getExternalFacingNode() {
        return this.outerProxy.getNode();
    }
    
    @Override
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
        super.onPlacement(player, hand, held, side);
        this.outerProxy.setOwner(player);
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.METunnel.getMin(), TickRates.METunnel.getMax(), true, false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        try {
            if (!this.getProxy().getPath().isNetworkBooting()) {
                if (!this.getProxy().getEnergy().isNetworkPowered()) {
                    this.connection.markDestroy();
                    TickHandler.INSTANCE.addCallable(this.getTile().func_145831_w(), this.connection);
                }
                else if (this.getProxy().isActive()) {
                    this.connection.markCreate();
                    TickHandler.INSTANCE.addCallable(this.getTile().func_145831_w(), this.connection);
                }
                else {
                    this.connection.markDestroy();
                    TickHandler.INSTANCE.addCallable(this.getTile().func_145831_w(), this.connection);
                }
                return TickRateModulation.SLEEP;
            }
        }
        catch (final GridAccessException ex) {}
        return TickRateModulation.IDLE;
    }
    
    public void updateConnections(final Connections connections) {
        if (connections.isDestroy()) {
            for (final TunnelConnection cw : this.connection.getConnections().values()) {
                cw.getConnection().destroy();
            }
            this.connection.getConnections().clear();
        }
        else if (connections.isCreate()) {
            final Iterator<TunnelConnection> i = this.connection.getConnections().values().iterator();
            while (i.hasNext()) {
                final TunnelConnection cw = i.next();
                try {
                    if (cw.getTunnel().getProxy().getGrid() != this.getProxy().getGrid()) {
                        cw.getConnection().destroy();
                        i.remove();
                    }
                    else {
                        if (cw.getTunnel().getProxy().isActive()) {
                            continue;
                        }
                        cw.getConnection().destroy();
                        i.remove();
                    }
                }
                catch (final GridAccessException ex) {}
            }
            final List<PartP2PTunnelME> newSides = new ArrayList<PartP2PTunnelME>();
            try {
                for (final PartP2PTunnelME me : this.getOutputs()) {
                    if (me.getProxy().isActive() && connections.getConnections().get(me.getGridNode()) == null) {
                        newSides.add(me);
                    }
                }
                for (final PartP2PTunnelME me : newSides) {
                    try {
                        connections.getConnections().put(me.getGridNode(), new TunnelConnection(me, AEApi.instance().grid().createGridConnection(this.outerProxy.getNode(), me.outerProxy.getNode())));
                    }
                    catch (final FailedConnectionException e) {
                        final TileEntity start = this.getTile();
                        final TileEntity end = me.getTile();
                        AELog.debug(e);
                        AELog.warn("Failed to establish a ME P2P Tunnel between the tunnels at [x=%d, y=%d, z=%d] and [x=%d, y=%d, z=%d]", start.func_174877_v().func_177958_n(), start.func_174877_v().func_177956_o(), start.func_174877_v().func_177952_p(), end.func_174877_v().func_177958_n(), end.func_174877_v().func_177956_o(), end.func_174877_v().func_177952_p());
                    }
                }
            }
            catch (final GridAccessException e2) {
                AELog.debug(e2);
            }
        }
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartP2PTunnelME.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_me");
    }
}
