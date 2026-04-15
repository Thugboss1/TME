// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridVisitor;

public class GridPropagator implements IGridVisitor
{
    private final Grid g;
    
    public GridPropagator(final Grid g) {
        this.g = g;
    }
    
    @Override
    public boolean visitNode(final IGridNode n) {
        final GridNode gn = (GridNode)n;
        if (gn.getMyGrid() != this.g || this.g.getPivot() == n) {
            gn.setGrid(this.g);
            return true;
        }
        return false;
    }
}
