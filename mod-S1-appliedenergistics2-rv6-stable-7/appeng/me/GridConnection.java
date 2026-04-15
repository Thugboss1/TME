// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.api.exceptions.FailedConnectionException;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridVisitor;
import appeng.api.exceptions.SecurityConnectionException;
import appeng.core.AELog;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.util.Platform;
import appeng.api.exceptions.ExistingConnectionException;
import appeng.api.exceptions.NullNodeConnectionException;
import appeng.api.networking.events.MENetworkEvent;
import java.util.EnumSet;
import java.util.Collection;
import appeng.util.ReadOnlyCollection;
import java.util.Arrays;
import appeng.api.util.IReadOnlyCollection;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridCache;
import appeng.api.networking.pathing.IPathingGrid;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.pathfinding.IPathItem;
import appeng.api.networking.IGridConnection;

public class GridConnection implements IGridConnection, IPathItem
{
    private static final String EXISTING_CONNECTION_MESSAGE = "Connection between node [machine=%s, %s] and [machine=%s, %s] on [%s] already exists.";
    private static final MENetworkChannelsChanged EVENT;
    private int channelData;
    private Object visitorIterationNumber;
    private GridNode sideA;
    private AEPartLocation fromAtoB;
    private GridNode sideB;
    
    private GridConnection(final GridNode aNode, final GridNode bNode, final AEPartLocation fromAtoB) {
        this.channelData = 0;
        this.visitorIterationNumber = null;
        this.sideA = aNode;
        this.fromAtoB = fromAtoB;
        this.sideB = bNode;
    }
    
    private boolean isNetworkABetter(final GridNode a, final GridNode b) {
        return a.getMyGrid().getPriority() > b.getMyGrid().getPriority() || a.getMyGrid().size() > b.getMyGrid().size();
    }
    
    @Override
    public IGridNode getOtherSide(final IGridNode gridNode) {
        if (gridNode == this.sideA) {
            return this.sideB;
        }
        if (gridNode == this.sideB) {
            return this.sideA;
        }
        throw new GridException("Invalid Side of Connection");
    }
    
    @Override
    public AEPartLocation getDirection(final IGridNode side) {
        if (this.fromAtoB == AEPartLocation.INTERNAL) {
            return this.fromAtoB;
        }
        if (this.sideA == side) {
            return this.fromAtoB;
        }
        return this.fromAtoB.getOpposite();
    }
    
    @Override
    public void destroy() {
        final IPathingGrid p = this.sideA.getInternalGrid().getCache(IPathingGrid.class);
        p.repath();
        this.sideA.removeConnection(this);
        this.sideB.removeConnection(this);
        this.sideA.validateGrid();
        this.sideB.validateGrid();
    }
    
    @Override
    public IGridNode a() {
        return this.sideA;
    }
    
    @Override
    public IGridNode b() {
        return this.sideB;
    }
    
    @Override
    public boolean hasDirection() {
        return this.fromAtoB != AEPartLocation.INTERNAL;
    }
    
    @Override
    public int getUsedChannels() {
        return this.channelData >> 8 & 0xFF;
    }
    
    @Override
    public IPathItem getControllerRoute() {
        if (this.sideA.getFlags().contains(GridFlags.CANNOT_CARRY)) {
            return null;
        }
        return this.sideA;
    }
    
    @Override
    public void setControllerRoute(final IPathItem fast, final boolean zeroOut) {
        if (zeroOut) {
            this.channelData &= 0xFFFFFF00;
        }
        if (this.sideB == fast) {
            final GridNode tmp = this.sideA;
            this.sideA = this.sideB;
            this.sideB = tmp;
            this.fromAtoB = this.fromAtoB.getOpposite();
        }
    }
    
    @Override
    public boolean canSupportMoreChannels() {
        return this.getLastUsedChannels() < 32;
    }
    
    @Override
    public IReadOnlyCollection<IPathItem> getPossibleOptions() {
        return new ReadOnlyCollection<IPathItem>(Arrays.asList((IPathItem)this.a(), (IPathItem)this.b()));
    }
    
    @Override
    public void incrementChannelCount(final int usedChannels) {
        this.channelData += usedChannels;
    }
    
    @Override
    public EnumSet<GridFlags> getFlags() {
        return EnumSet.noneOf(GridFlags.class);
    }
    
    @Override
    public void finalizeChannels() {
        if (this.getUsedChannels() != this.getLastUsedChannels()) {
            this.channelData &= 0xFF;
            this.channelData |= this.channelData << 8;
            if (this.sideA.getInternalGrid() != null) {
                this.sideA.getInternalGrid().postEventTo(this.sideA, GridConnection.EVENT);
            }
            if (this.sideB.getInternalGrid() != null) {
                this.sideB.getInternalGrid().postEventTo(this.sideB, GridConnection.EVENT);
            }
        }
    }
    
    private int getLastUsedChannels() {
        return this.channelData & 0xFF;
    }
    
    Object getVisitorIterationNumber() {
        return this.visitorIterationNumber;
    }
    
    void setVisitorIterationNumber(final Object visitorIterationNumber) {
        this.visitorIterationNumber = visitorIterationNumber;
    }
    
    public static GridConnection create(final IGridNode aNode, final IGridNode bNode, final AEPartLocation fromAtoB) throws FailedConnectionException {
        if (aNode == null || bNode == null) {
            throw new NullNodeConnectionException();
        }
        final GridNode a = (GridNode)aNode;
        final GridNode b = (GridNode)bNode;
        if (a.hasConnection(b) || b.hasConnection(a)) {
            final String aMachineClass = a.getGridBlock().getMachine().getClass().getSimpleName();
            final String bMachineClass = b.getGridBlock().getMachine().getClass().getSimpleName();
            final String aCoordinates = a.getGridBlock().getLocation().toString();
            final String bCoordinates = b.getGridBlock().getLocation().toString();
            throw new ExistingConnectionException(String.format("Connection between node [machine=%s, %s] and [machine=%s, %s] on [%s] already exists.", aMachineClass, aCoordinates, bMachineClass, bCoordinates, fromAtoB));
        }
        if (!Platform.securityCheck(a, b)) {
            if (AEConfig.instance().isFeatureEnabled(AEFeature.LOG_SECURITY_AUDITS)) {
                final DimensionalCoord aCoordinates2 = a.getGridBlock().getLocation();
                final DimensionalCoord bCoordinates2 = b.getGridBlock().getLocation();
                AELog.info("Security audit 1 failed at [%s] belonging to player [id=%d]", aCoordinates2.toString(), a.getPlayerID());
                AELog.info("Security audit 2 failed at [%s] belonging to player [id=%d]", bCoordinates2.toString(), b.getPlayerID());
            }
            throw new SecurityConnectionException();
        }
        final GridConnection connection = new GridConnection(a, b, fromAtoB);
        if (a.getMyGrid() == null) {
            b.setGrid(a.getInternalGrid());
        }
        else if (a.getMyGrid() == null) {
            final GridPropagator gp = new GridPropagator(b.getInternalGrid());
            aNode.beginVisit(gp);
        }
        else if (b.getMyGrid() == null) {
            final GridPropagator gp = new GridPropagator(a.getInternalGrid());
            bNode.beginVisit(gp);
        }
        else if (connection.isNetworkABetter(a, b)) {
            final GridPropagator gp = new GridPropagator(a.getInternalGrid());
            b.beginVisit(gp);
        }
        else {
            final GridPropagator gp = new GridPropagator(b.getInternalGrid());
            a.beginVisit(gp);
        }
        final IPathingGrid p = connection.sideA.getInternalGrid().getCache(IPathingGrid.class);
        p.repath();
        connection.sideA.addConnection(connection);
        connection.sideB.addConnection(connection);
        return connection;
    }
    
    static {
        EVENT = new MENetworkChannelsChanged();
    }
}
