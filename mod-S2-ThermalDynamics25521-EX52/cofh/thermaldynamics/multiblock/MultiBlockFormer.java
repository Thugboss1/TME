// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import java.util.Queue;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class MultiBlockFormer<T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C>
{
    Queue<T> blocksToCheck;
    G theGrid;
    
    public MultiBlockFormer() {
        this.blocksToCheck = new LinkedList<T>();
    }
    
    public void formGrid(final T theMultiBlock) {
        ((DuctUnit<T, G, C>)theMultiBlock).setGrid(this.theGrid = ((DuctUnit<T, G, C>)theMultiBlock).createGrid());
        this.theGrid.addBlock(theMultiBlock);
        this.blocksToCheck.add(theMultiBlock);
        while (!this.blocksToCheck.isEmpty()) {
            this.checkMultiBlock(this.blocksToCheck.remove());
        }
        this.theGrid.resetMultiBlocks();
    }
    
    private void checkMultiBlock(final T currentMultiBlock) {
        if (!currentMultiBlock.isValidForForming()) {
            return;
        }
        currentMultiBlock.onNeighborBlockChange();
        currentMultiBlock.setInvalidForForming();
        for (byte i = 0; i < EnumFacing.field_82609_l.length; ++i) {
            if (currentMultiBlock.isSideConnected(i)) {
                final T aBlock = ((DuctUnit<T, G, C>)currentMultiBlock).getConnectedSide((int)i);
                if (aBlock != null) {
                    aBlock.onNeighborBlockChange();
                    if (aBlock.isValidForForming() && aBlock.getConnectedSide(i ^ 0x1) == currentMultiBlock) {
                        if (aBlock.getGrid() == null && this.theGrid.canAddBlock(aBlock)) {
                            ((DuctUnit<T, G, C>)aBlock).setGrid(this.theGrid);
                            this.theGrid.addBlock(aBlock);
                            this.blocksToCheck.add(aBlock);
                        }
                        else if (this.theGrid.canAddBlock(aBlock) && aBlock.getGrid() != null && this.theGrid.canGridsMerge(((DuctUnit<T, MultiBlockGrid<T>, C>)aBlock).getGrid())) {
                            if (this.theGrid != aBlock.getGrid()) {
                                if (this.theGrid.size() >= ((DuctUnit<T, MultiBlockGrid, C>)aBlock).getGrid().size()) {
                                    this.theGrid.mergeGrids(((DuctUnit<T, MultiBlockGrid<T>, C>)aBlock).getGrid());
                                }
                                else {
                                    ((DuctUnit<T, MultiBlockGrid<T>, C>)aBlock).getGrid().mergeGrids(this.theGrid);
                                    this.theGrid = ((DuctUnit<T, G, C>)aBlock).getGrid();
                                }
                            }
                        }
                        else {
                            currentMultiBlock.onConnectionRejected(i);
                            aBlock.onConnectionRejected(i ^ 0x1);
                        }
                    }
                }
            }
        }
    }
}
