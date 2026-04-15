// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.energy;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import java.util.Iterator;
import net.minecraft.world.World;

public class GridEnergySuper extends GridEnergy
{
    int nodeTracker;
    boolean isSendingEnergy;
    DuctUnitEnergy[] nodeList;
    
    public GridEnergySuper(final World world, final int transferLimit, final int capacity) {
        super(world, transferLimit, capacity);
        this.nodeList = null;
        this.myStorage.setMaxExtract(this.myStorage.getMaxEnergyStored());
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        int i = 0;
        if (this.nodeList == null) {
            this.nodeList = new DuctUnitEnergy[this.nodeSet.size()];
            for (final DuctUnitEnergy multiBlock : this.nodeSet) {
                this.nodeList[i] = multiBlock;
                ++i;
            }
        }
    }
    
    @Override
    public int receiveEnergy(int energy, final boolean simulate) {
        if (this.isSendingEnergy) {
            return 0;
        }
        final int tempTracker = this.nodeTracker;
        final DuctUnitEnergy[] list = this.nodeList;
        if (list == null || list.length == 0) {
            return 0;
        }
        final int startAmount = energy;
        this.isSendingEnergy = true;
        for (int i = this.nodeTracker; i < list.length && energy > 0; ++i) {
            energy -= this.trackInOut(list[i].transmitEnergy(energy, simulate), simulate);
            if (energy == 0) {
                this.nodeTracker = i + 1;
            }
        }
        for (int i = 0; i < list.length && i < this.nodeTracker && energy > 0; ++i) {
            energy -= this.trackInOut(list[i].transmitEnergy(energy, simulate), simulate);
            if (energy == 0) {
                this.nodeTracker = i + 1;
            }
        }
        if (energy > 0) {
            ++this.nodeTracker;
        }
        if (this.nodeTracker >= list.length) {
            this.nodeTracker = 0;
        }
        if (simulate) {
            this.nodeTracker = tempTracker;
        }
        this.isSendingEnergy = false;
        return startAmount - energy;
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        this.nodeList = null;
    }
    
    @Override
    public boolean canGridsMerge(final MultiBlockGrid grid) {
        return grid instanceof GridEnergySuper;
    }
    
    @Override
    public void destroy() {
        this.nodeList = null;
        super.destroy();
    }
}
