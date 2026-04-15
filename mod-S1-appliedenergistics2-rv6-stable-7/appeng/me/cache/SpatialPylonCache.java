// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import appeng.api.networking.IGridStorage;
import appeng.api.util.IReadOnlyCollection;
import java.util.Iterator;
import appeng.core.AEConfig;
import appeng.tile.spatial.TileSpatialPylon;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridHost;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkBootingStatusChange;
import java.util.ArrayList;
import appeng.me.cluster.implementations.SpatialPylonCluster;
import java.util.HashMap;
import appeng.tile.spatial.TileSpatialIOPort;
import java.util.List;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGrid;
import appeng.api.networking.spatial.ISpatialCache;

public class SpatialPylonCache implements ISpatialCache
{
    private final IGrid myGrid;
    private long powerRequired;
    private double efficiency;
    private DimensionalCoord captureMin;
    private DimensionalCoord captureMax;
    private boolean isValid;
    private List<TileSpatialIOPort> ioPorts;
    private HashMap<SpatialPylonCluster, SpatialPylonCluster> clusters;
    
    public SpatialPylonCache(final IGrid g) {
        this.powerRequired = 0L;
        this.efficiency = 0.0;
        this.isValid = false;
        this.ioPorts = new ArrayList<TileSpatialIOPort>();
        this.clusters = new HashMap<SpatialPylonCluster, SpatialPylonCluster>();
        this.myGrid = g;
    }
    
    @MENetworkEventSubscribe
    public void bootingRender(final MENetworkBootingStatusChange c) {
        this.reset(this.myGrid);
    }
    
    private void reset(final IGrid grid) {
        this.clusters = new HashMap<SpatialPylonCluster, SpatialPylonCluster>();
        this.ioPorts = new ArrayList<TileSpatialIOPort>();
        for (final IGridNode gm : grid.getMachines(TileSpatialIOPort.class)) {
            this.ioPorts.add((TileSpatialIOPort)gm.getMachine());
        }
        final IReadOnlyCollection<IGridNode> set = grid.getMachines(TileSpatialPylon.class);
        for (final IGridNode gm2 : set) {
            if (gm2.meetsChannelRequirements()) {
                final SpatialPylonCluster c = ((TileSpatialPylon)gm2.getMachine()).getCluster();
                if (c == null) {
                    continue;
                }
                this.clusters.put(c, c);
            }
        }
        this.captureMax = null;
        this.captureMin = null;
        this.isValid = true;
        int pylonBlocks = 0;
        for (final SpatialPylonCluster cl : this.clusters.values()) {
            if (this.captureMax == null) {
                this.captureMax = cl.getMax().copy();
            }
            if (this.captureMin == null) {
                this.captureMin = cl.getMin().copy();
            }
            pylonBlocks += cl.tileCount();
            this.captureMin.x = Math.min(this.captureMin.x, cl.getMin().x);
            this.captureMin.y = Math.min(this.captureMin.y, cl.getMin().y);
            this.captureMin.z = Math.min(this.captureMin.z, cl.getMin().z);
            this.captureMax.x = Math.max(this.captureMax.x, cl.getMax().x);
            this.captureMax.y = Math.max(this.captureMax.y, cl.getMax().y);
            this.captureMax.z = Math.max(this.captureMax.z, cl.getMax().z);
        }
        double maxPower = 0.0;
        double minPower = 0.0;
        if (this.hasRegion()) {
            this.isValid = (this.captureMax.x - this.captureMin.x > 1 && this.captureMax.y - this.captureMin.y > 1 && this.captureMax.z - this.captureMin.z > 1);
            for (final SpatialPylonCluster cl2 : this.clusters.values()) {
                switch (cl2.getCurrentAxis()) {
                    case X: {
                        this.isValid = (this.isValid && (this.captureMax.y == cl2.getMin().y || this.captureMin.y == cl2.getMax().y || this.captureMax.z == cl2.getMin().z || this.captureMin.z == cl2.getMax().z) && (this.captureMax.y == cl2.getMax().y || this.captureMin.y == cl2.getMin().y || this.captureMax.z == cl2.getMax().z || this.captureMin.z == cl2.getMin().z));
                        continue;
                    }
                    case Y: {
                        this.isValid = (this.isValid && (this.captureMax.x == cl2.getMin().x || this.captureMin.x == cl2.getMax().x || this.captureMax.z == cl2.getMin().z || this.captureMin.z == cl2.getMax().z) && (this.captureMax.x == cl2.getMax().x || this.captureMin.x == cl2.getMin().x || this.captureMax.z == cl2.getMax().z || this.captureMin.z == cl2.getMin().z));
                        continue;
                    }
                    case Z: {
                        this.isValid = (this.isValid && (this.captureMax.y == cl2.getMin().y || this.captureMin.y == cl2.getMax().y || this.captureMax.x == cl2.getMin().x || this.captureMin.x == cl2.getMax().x) && (this.captureMax.y == cl2.getMax().y || this.captureMin.y == cl2.getMin().y || this.captureMax.x == cl2.getMax().x || this.captureMin.x == cl2.getMin().x));
                        continue;
                    }
                    case UNFORMED: {
                        this.isValid = false;
                        continue;
                    }
                }
            }
            final int reqX = this.captureMax.x - this.captureMin.x;
            final int reqY = this.captureMax.y - this.captureMin.y;
            final int reqZ = this.captureMax.z - this.captureMin.z;
            final int requirePylonBlocks = Math.max(6, (reqX * reqZ + reqX * reqY + reqY * reqZ) * 3 / 8);
            this.efficiency = pylonBlocks / (double)requirePylonBlocks;
            if (this.efficiency > 1.0) {
                this.efficiency = 1.0;
            }
            if (this.efficiency < 0.0) {
                this.efficiency = 0.0;
            }
            minPower = reqX * (double)reqY * reqZ * AEConfig.instance().getSpatialPowerMultiplier();
            maxPower = Math.pow(minPower, AEConfig.instance().getSpatialPowerExponent());
        }
        final double affective_efficiency = Math.pow(this.efficiency, 0.25);
        this.powerRequired = (long)(affective_efficiency * minPower + (1.0 - affective_efficiency) * maxPower);
        for (final SpatialPylonCluster cl3 : this.clusters.values()) {
            final boolean myWasValid = cl3.isValid();
            cl3.setValid(this.isValid);
            if (myWasValid != this.isValid) {
                cl3.updateStatus(false);
            }
        }
    }
    
    @Override
    public boolean hasRegion() {
        return this.captureMin != null;
    }
    
    @Override
    public boolean isValidRegion() {
        return this.hasRegion() && this.isValid;
    }
    
    @Override
    public DimensionalCoord getMin() {
        return this.captureMin;
    }
    
    @Override
    public DimensionalCoord getMax() {
        return this.captureMax;
    }
    
    @Override
    public long requiredPower() {
        return this.powerRequired;
    }
    
    @Override
    public float currentEfficiency() {
        return (float)this.efficiency * 100.0f;
    }
    
    @Override
    public void onUpdateTick() {
    }
    
    @Override
    public void removeNode(final IGridNode node, final IGridHost machine) {
    }
    
    @Override
    public void addNode(final IGridNode node, final IGridHost machine) {
    }
    
    @Override
    public void onSplit(final IGridStorage storageB) {
    }
    
    @Override
    public void onJoin(final IGridStorage storageB) {
    }
    
    @Override
    public void populateGridStorage(final IGridStorage storage) {
    }
}
