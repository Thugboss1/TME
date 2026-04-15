// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public class RoutingFluidFilter implements IFluidFilter
{
    protected List<FluidStack> requestList;
    protected TileEntity accessedTile;
    protected IFluidHandler fluidHandler;
    
    @Override
    public void initializeFilter(final List<ItemStack> filteredList, final TileEntity tile, final IFluidHandler fluidHandler, final boolean isFilterOutput) {
        this.accessedTile = tile;
        this.fluidHandler = fluidHandler;
        if (isFilterOutput) {
            this.requestList = new ArrayList<FluidStack>();
            for (final ItemStack filterStack : filteredList) {
                final FluidStack fluidFilterStack = getFluidStackFromItemStack(filterStack);
                if (fluidFilterStack != null) {
                    this.requestList.add(fluidFilterStack);
                }
            }
            final IFluidTankProperties[] tankProperties;
            final IFluidTankProperties[] properties = tankProperties = fluidHandler.getTankProperties();
            for (final IFluidTankProperties property : tankProperties) {
                final FluidStack containedStack = property.getContents();
                if (containedStack != null) {
                    for (final FluidStack fluidFilterStack2 : this.requestList) {
                        if (this.doStacksMatch(fluidFilterStack2, containedStack)) {
                            fluidFilterStack2.amount = Math.max(fluidFilterStack2.amount - containedStack.amount, 0);
                        }
                    }
                }
            }
        }
        else {
            this.requestList = new ArrayList<FluidStack>();
            for (final ItemStack filterStack : filteredList) {
                final FluidStack fluidFilterStack = getFluidStackFromItemStack(filterStack);
                if (fluidFilterStack != null) {
                    final FluidStack fluidStack = fluidFilterStack;
                    fluidStack.amount *= -1;
                    this.requestList.add(fluidFilterStack);
                }
            }
            final IFluidTankProperties[] tankProperties2;
            final IFluidTankProperties[] properties = tankProperties2 = fluidHandler.getTankProperties();
            for (final IFluidTankProperties property : tankProperties2) {
                final FluidStack containedStack = property.getContents();
                if (containedStack != null) {
                    for (final FluidStack fluidFilterStack2 : this.requestList) {
                        if (this.doStacksMatch(fluidFilterStack2, containedStack)) {
                            final FluidStack fluidStack2 = fluidFilterStack2;
                            fluidStack2.amount += containedStack.amount;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public FluidStack transferStackThroughOutputFilter(final FluidStack fluidStack) {
        int allowedAmount = 0;
        for (final FluidStack filterStack : this.requestList) {
            if (this.doStacksMatch(filterStack, fluidStack)) {
                allowedAmount = Math.min(filterStack.amount, fluidStack.amount);
                break;
            }
        }
        if (allowedAmount <= 0) {
            return fluidStack;
        }
        final FluidStack copyStack = fluidStack.copy();
        final int filledAmount = this.fluidHandler.fill(fluidStack, true);
        copyStack.amount = fluidStack.amount - filledAmount;
        final Iterator<FluidStack> itr = this.requestList.iterator();
        while (itr.hasNext()) {
            final FluidStack filterStack2 = itr.next();
            if (this.doStacksMatch(filterStack2, copyStack)) {
                final FluidStack fluidStack2 = filterStack2;
                fluidStack2.amount -= filledAmount;
                if (filterStack2.amount > 0) {
                    continue;
                }
                itr.remove();
            }
        }
        final World world = this.accessedTile.func_145831_w();
        final BlockPos pos = this.accessedTile.func_174877_v();
        world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 3);
        return (copyStack.amount <= 0) ? null : copyStack;
    }
    
    @Override
    public int transferThroughInputFilter(final IFluidFilter outputFilter, int maxTransfer) {
        for (final FluidStack filterFluidStack : this.requestList) {
            final int allowedAmount = Math.min(filterFluidStack.amount, maxTransfer);
            if (allowedAmount <= 0) {
                continue;
            }
            final FluidStack copyStack = filterFluidStack.copy();
            copyStack.amount = allowedAmount;
            final FluidStack drainStack = this.fluidHandler.drain(copyStack, false);
            if (drainStack != null) {
                final FluidStack remainderStack = outputFilter.transferStackThroughOutputFilter(drainStack);
                final int drained = (remainderStack == null) ? copyStack.amount : (copyStack.amount - remainderStack.amount);
                if (drained > 0) {
                    drainStack.amount = drained;
                    this.fluidHandler.drain(drainStack, true);
                    maxTransfer -= drained;
                }
                final Iterator<FluidStack> itr = this.requestList.iterator();
                while (itr.hasNext()) {
                    final FluidStack filterStack = itr.next();
                    if (this.doStacksMatch(filterStack, copyStack)) {
                        final FluidStack fluidStack = filterStack;
                        fluidStack.amount -= drained;
                        if (filterStack.amount > 0) {
                            continue;
                        }
                        itr.remove();
                    }
                }
                final World world = this.accessedTile.func_145831_w();
                final BlockPos pos = this.accessedTile.func_174877_v();
                world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 3);
                return maxTransfer;
            }
        }
        return 0;
    }
    
    @Override
    public boolean doesStackMatchFilter(final FluidStack testStack) {
        for (final FluidStack filterStack : this.requestList) {
            if (this.doStacksMatch(filterStack, testStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean doStacksMatch(final FluidStack filterStack, final FluidStack testStack) {
        return testStack != null && filterStack.getFluid() == testStack.getFluid();
    }
    
    @Nullable
    public static FluidStack getFluidStackFromItemStack(final ItemStack inputStack) {
        boolean isEmpty = false;
        if (inputStack.func_190916_E() == 0) {
            isEmpty = true;
            inputStack.func_190920_e(1);
        }
        final FluidStack fluidStack = FluidUtil.getFluidContained(inputStack);
        if (fluidStack == null) {
            return null;
        }
        fluidStack.amount = (isEmpty ? 0 : inputStack.func_190916_E());
        return fluidStack;
    }
}
