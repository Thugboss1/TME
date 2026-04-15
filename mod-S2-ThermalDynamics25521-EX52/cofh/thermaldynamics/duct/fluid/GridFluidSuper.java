// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermaldynamics.multiblock.IGridTile;
import java.util.Iterator;
import net.minecraft.world.World;

public class GridFluidSuper extends GridFluid
{
    int nodeTracker;
    boolean isSendingFluid;
    DuctUnitFluid[] nodeList;
    
    public GridFluidSuper(final World world) {
        super(world);
        this.nodeList = null;
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        int i = 0;
        if (this.nodeList == null) {
            this.nodeList = new DuctUnitFluid[this.nodeSet.size()];
            for (final IGridTile multiBlock : this.nodeSet) {
                this.nodeList[i] = (DuctUnitFluid)multiBlock;
                ++i;
            }
        }
    }
    
    public int sendFluid(final FluidStack fluid, final boolean simulate) {
        if (fluid == null || !FluidHelper.isFluidEqualOrNull(this.myTank.getFluid(), fluid) || this.isSendingFluid) {
            return 0;
        }
        int fluidToSend = fluid.amount;
        final int addedToGrid = this.myTank.fill(fluid, !simulate);
        fluidToSend -= addedToGrid;
        if (fluidToSend <= 0) {
            return fluid.amount;
        }
        final int tempTracker = this.nodeTracker;
        final DuctUnitFluid[] list = this.nodeList;
        if (list == null || list.length == 0) {
            return fluid.amount - fluidToSend;
        }
        this.isSendingFluid = true;
        for (int i = this.nodeTracker; i < list.length && fluidToSend > 0; ++i) {
            fluidToSend -= this.trackInOut(list[i].transfer(fluidToSend, simulate, fluid, false), simulate);
            if (fluidToSend == 0) {
                this.nodeTracker = i + 1;
            }
        }
        for (int i = 0; i < list.length && i < this.nodeTracker && fluidToSend > 0; ++i) {
            fluidToSend -= this.trackInOut(list[i].transfer(fluidToSend, simulate, fluid, false), simulate);
            if (fluidToSend == 0) {
                this.nodeTracker = i + 1;
            }
        }
        if (fluidToSend > 0) {
            ++this.nodeTracker;
        }
        if (this.nodeTracker >= list.length) {
            this.nodeTracker = 0;
        }
        if (simulate) {
            this.nodeTracker = tempTracker;
        }
        this.isSendingFluid = false;
        return fluid.amount - fluidToSend;
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        this.nodeList = null;
    }
    
    @Override
    public boolean canGridsMerge(final MultiBlockGrid grid) {
        return grid instanceof GridFluidSuper;
    }
    
    @Override
    public void destroy() {
        this.nodeList = null;
        super.destroy();
    }
}
