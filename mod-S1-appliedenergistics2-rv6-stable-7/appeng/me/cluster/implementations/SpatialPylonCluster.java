// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import appeng.api.networking.IGridHost;
import java.util.Iterator;
import java.util.ArrayList;
import appeng.tile.spatial.TileSpatialPylon;
import java.util.List;
import appeng.api.util.DimensionalCoord;
import appeng.me.cluster.IAECluster;

public class SpatialPylonCluster implements IAECluster
{
    private final DimensionalCoord min;
    private final DimensionalCoord max;
    private final List<TileSpatialPylon> line;
    private boolean isDestroyed;
    private Axis currentAxis;
    private boolean isValid;
    
    public SpatialPylonCluster(final DimensionalCoord min, final DimensionalCoord max) {
        this.line = new ArrayList<TileSpatialPylon>();
        this.isDestroyed = false;
        this.currentAxis = Axis.UNFORMED;
        this.min = min.copy();
        this.max = max.copy();
        if (this.getMin().x != this.getMax().x) {
            this.setCurrentAxis(Axis.X);
        }
        else if (this.getMin().y != this.getMax().y) {
            this.setCurrentAxis(Axis.Y);
        }
        else if (this.getMin().z != this.getMax().z) {
            this.setCurrentAxis(Axis.Z);
        }
        else {
            this.setCurrentAxis(Axis.UNFORMED);
        }
    }
    
    @Override
    public void updateStatus(final boolean updateGrid) {
        for (final TileSpatialPylon r : this.getLine()) {
            r.recalculateDisplay();
        }
    }
    
    @Override
    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        for (final TileSpatialPylon r : this.getLine()) {
            r.updateStatus(null);
        }
    }
    
    @Override
    public Iterator<IGridHost> getTiles() {
        return (Iterator<IGridHost>)this.getLine().iterator();
    }
    
    public int tileCount() {
        return this.getLine().size();
    }
    
    public Axis getCurrentAxis() {
        return this.currentAxis;
    }
    
    private void setCurrentAxis(final Axis currentAxis) {
        this.currentAxis = currentAxis;
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    public void setValid(final boolean isValid) {
        this.isValid = isValid;
    }
    
    public DimensionalCoord getMax() {
        return this.max;
    }
    
    public DimensionalCoord getMin() {
        return this.min;
    }
    
    List<TileSpatialPylon> getLine() {
        return this.line;
    }
    
    public enum Axis
    {
        X, 
        Y, 
        Z, 
        UNFORMED;
    }
}
