// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.grids;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import gnu.trove.iterator.hash.TObjectHashIterator;
import java.util.HashMap;
import com.rwtema.extrautils2.tile.XUTile;

public abstract class XUTileGrid extends XUTile
{
    final HashMap<GridType, Grid> gridTypes;
    TileGridRef<XUTileGrid> myRef;
    
    protected XUTileGrid(final GridType... gridTypes) {
        this.gridTypes = new HashMap<GridType, Grid>();
        this.myRef = new TileGridRef<XUTileGrid>(this);
        for (final GridType gridType : gridTypes) {
            this.gridTypes.put(gridType, null);
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        for (final Grid grid : this.myRef.grids) {
            grid.destroy();
        }
        this.myRef.grids.clear();
    }
    
    public void loadIntoGrids() {
        final List<XUTileGrid> xuTileGrids = this.adjacentTiles();
        for (final Map.Entry<GridType, Grid> entry : this.gridTypes.entrySet()) {
            if (entry.getValue() == null || !entry.getValue().isValid) {
                final GridType gridType = entry.getKey();
                Grid myGrid = null;
                for (final XUTileGrid xuTileGrid : xuTileGrids) {
                    final Grid otherGrid = xuTileGrid.gridTypes.get(gridType);
                    if (otherGrid != null) {
                        if (myGrid == null) {
                            myGrid = otherGrid;
                        }
                        else {
                            myGrid = gridType.mergeGrids(myGrid, otherGrid);
                        }
                    }
                }
                if (myGrid == null) {
                    myGrid = gridType.createGrid();
                }
                myGrid.add(this);
            }
        }
    }
    
    public List<XUTileGrid> adjacentTiles() {
        final List<XUTileGrid> list = new ArrayList<XUTileGrid>(2);
        for (final EnumFacing enumFacing : EnumFacing.values()) {
            final BlockPos offset = this.field_174879_c.func_177972_a(enumFacing);
            if (enumFacing == EnumFacing.UP || enumFacing == EnumFacing.DOWN || this.field_145850_b.func_175667_e(offset)) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c);
                if (tileEntity instanceof XUTileGrid) {
                    final XUTileGrid tileGrid = (XUTileGrid)tileEntity;
                    if (this.isUnblockedNeighbour(enumFacing, tileGrid) && tileGrid.isUnblockedNeighbour(enumFacing.func_176734_d(), this)) {
                        list.add(tileGrid);
                    }
                }
            }
        }
        return list;
    }
    
    protected boolean isUnblockedNeighbour(final EnumFacing enumFacing, final XUTileGrid otherTile) {
        return true;
    }
}
