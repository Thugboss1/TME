// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridVisitor;

class GridSplitDetector implements IGridVisitor
{
    private final IGridNode pivot;
    private boolean pivotFound;
    
    public GridSplitDetector(final IGridNode pivot) {
        this.pivot = pivot;
    }
    
    @Override
    public boolean visitNode(final IGridNode n) {
        if (n == this.pivot) {
            this.setPivotFound(true);
        }
        return !this.isPivotFound();
    }
    
    public boolean isPivotFound() {
        return this.pivotFound;
    }
    
    private void setPivotFound(final boolean pivotFound) {
        this.pivotFound = pivotFound;
    }
}
