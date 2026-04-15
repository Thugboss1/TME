// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import appeng.util.iterators.ChainedIterator;
import appeng.api.networking.IGridHost;
import java.util.Iterator;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import appeng.api.networking.IGridNode;
import appeng.api.exceptions.FailedConnectionException;
import appeng.core.AELog;
import appeng.api.networking.IGridConnection;
import appeng.api.AEApi;
import net.minecraftforge.fml.common.eventhandler.Event;
import appeng.api.events.LocatableEventAnnounce;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import appeng.me.cache.helpers.ConnectionWrapper;
import appeng.tile.qnb.TileQuantumBridge;
import appeng.api.util.WorldCoord;
import appeng.me.cluster.IAECluster;
import appeng.api.features.ILocatable;

public class QuantumCluster implements ILocatable, IAECluster
{
    private final WorldCoord min;
    private final WorldCoord max;
    private boolean isDestroyed;
    private boolean updateStatus;
    private TileQuantumBridge[] Ring;
    private boolean registered;
    private ConnectionWrapper connection;
    private long thisSide;
    private long otherSide;
    private TileQuantumBridge center;
    
    public QuantumCluster(final WorldCoord min, final WorldCoord max) {
        this.isDestroyed = false;
        this.updateStatus = true;
        this.registered = false;
        this.min = min;
        this.max = max;
        this.setRing(new TileQuantumBridge[8]);
    }
    
    @SubscribeEvent
    public void onUnload(final WorldEvent.Unload e) {
        if (this.center.func_145831_w() == e.getWorld()) {
            this.setUpdateStatus(false);
            this.destroy();
        }
    }
    
    @Override
    public void updateStatus(final boolean updateGrid) {
        final long qe = this.center.getQEFrequency();
        if (this.thisSide != qe && this.thisSide != -qe) {
            if (qe != 0L) {
                if (this.thisSide != 0L) {
                    MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.UNREGISTER));
                }
                if (this.canUseNode(-qe)) {
                    this.otherSide = qe;
                    this.thisSide = -qe;
                }
                else if (this.canUseNode(qe)) {
                    this.thisSide = qe;
                    this.otherSide = -qe;
                }
                MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.REGISTER));
            }
            else {
                MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.UNREGISTER));
                this.otherSide = 0L;
                this.thisSide = 0L;
            }
        }
        final ILocatable myOtherSide = (this.otherSide == 0L) ? null : AEApi.instance().registries().locatable().getLocatableBy(this.otherSide);
        boolean shutdown = false;
        if (myOtherSide instanceof QuantumCluster) {
            final QuantumCluster sideA = this;
            final QuantumCluster sideB = (QuantumCluster)myOtherSide;
            if (sideA.isActive() && sideB.isActive()) {
                if (this.connection != null && this.connection.getConnection() != null) {
                    final IGridNode a = this.connection.getConnection().a();
                    final IGridNode b = this.connection.getConnection().b();
                    final IGridNode sa = sideA.getNode();
                    final IGridNode sb = sideB.getNode();
                    if ((a == sa || b == sa) && (a == sb || b == sb)) {
                        return;
                    }
                }
                try {
                    if (sideA.connection != null && sideA.connection.getConnection() != null) {
                        sideA.connection.getConnection().destroy();
                        sideA.connection = new ConnectionWrapper(null);
                    }
                    if (sideB.connection != null && sideB.connection.getConnection() != null) {
                        sideB.connection.getConnection().destroy();
                        sideB.connection = new ConnectionWrapper(null);
                    }
                    final QuantumCluster quantumCluster = sideA;
                    final QuantumCluster quantumCluster2 = sideB;
                    final ConnectionWrapper connectionWrapper = new ConnectionWrapper(AEApi.instance().grid().createGridConnection(sideA.getNode(), sideB.getNode()));
                    quantumCluster2.connection = connectionWrapper;
                    quantumCluster.connection = connectionWrapper;
                }
                catch (final FailedConnectionException e) {
                    AELog.debug(e);
                }
            }
            else {
                shutdown = true;
            }
        }
        else {
            shutdown = true;
        }
        if (shutdown && this.connection != null && this.connection.getConnection() != null) {
            this.connection.getConnection().destroy();
            this.connection.setConnection(null);
            this.connection = new ConnectionWrapper(null);
        }
    }
    
    private boolean canUseNode(final long qe) {
        final QuantumCluster qc = (QuantumCluster)AEApi.instance().registries().locatable().getLocatableBy(qe);
        if (qc != null) {
            final World theWorld = qc.center.func_145831_w();
            if (!qc.isDestroyed) {
                final Chunk c = theWorld.func_175726_f(qc.center.func_174877_v());
                if (c.func_177410_o()) {
                    final int id = theWorld.field_73011_w.getDimension();
                    final World cur = (World)DimensionManager.getWorld(id);
                    final TileEntity te = theWorld.func_175625_s(qc.center.func_174877_v());
                    return te != qc.center || theWorld != cur;
                }
            }
        }
        return true;
    }
    
    private boolean isActive() {
        return !this.isDestroyed && this.registered && this.center.isPowered() && this.hasQES();
    }
    
    private IGridNode getNode() {
        return this.center.getGridNode(AEPartLocation.INTERNAL);
    }
    
    private boolean hasQES() {
        return this.thisSide != 0L;
    }
    
    @Override
    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        if (this.registered) {
            MinecraftForge.EVENT_BUS.unregister((Object)this);
            this.registered = false;
        }
        if (this.thisSide != 0L) {
            this.updateStatus(true);
            MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.UNREGISTER));
        }
        this.center.updateStatus(null, (byte)(-1), this.isUpdateStatus());
        for (final TileQuantumBridge r : this.getRing()) {
            r.updateStatus(null, (byte)(-1), this.isUpdateStatus());
        }
        this.center = null;
        this.setRing(new TileQuantumBridge[8]);
    }
    
    @Override
    public Iterator<IGridHost> getTiles() {
        return new ChainedIterator<IGridHost>(new IGridHost[] { this.getRing()[0], this.getRing()[1], this.getRing()[2], this.getRing()[3], this.getRing()[4], this.getRing()[5], this.getRing()[6], this.getRing()[7], this.center });
    }
    
    public boolean isCorner(final TileQuantumBridge tileQuantumBridge) {
        return this.getRing()[0] == tileQuantumBridge || this.getRing()[2] == tileQuantumBridge || this.getRing()[4] == tileQuantumBridge || this.getRing()[6] == tileQuantumBridge;
    }
    
    @Override
    public long getLocatableSerial() {
        return this.thisSide;
    }
    
    public TileQuantumBridge getCenter() {
        return this.center;
    }
    
    void setCenter(final TileQuantumBridge c) {
        this.registered = true;
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.center = c;
    }
    
    private boolean isUpdateStatus() {
        return this.updateStatus;
    }
    
    public void setUpdateStatus(final boolean updateStatus) {
        this.updateStatus = updateStatus;
    }
    
    TileQuantumBridge[] getRing() {
        return this.Ring;
    }
    
    private void setRing(final TileQuantumBridge[] ring) {
        this.Ring = ring;
    }
}
