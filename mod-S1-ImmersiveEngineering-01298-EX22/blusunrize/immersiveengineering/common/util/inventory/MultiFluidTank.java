// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.inventory;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidTankInfo;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.IFluidTank;

public class MultiFluidTank implements IFluidTank, IFluidHandler
{
    public ArrayList<FluidStack> fluids;
    private final int capacity;
    
    public MultiFluidTank(final int capacity) {
        this.fluids = new ArrayList<FluidStack>();
        this.capacity = capacity;
    }
    
    public MultiFluidTank readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("fluids")) {
            this.fluids.clear();
            final NBTTagList tagList = nbt.func_150295_c("fluids", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                final FluidStack fs = FluidStack.loadFluidStackFromNBT(tagList.func_150305_b(i));
                if (fs != null) {
                    this.fluids.add(fs);
                }
            }
        }
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList tagList = new NBTTagList();
        for (final FluidStack fs : this.fluids) {
            if (fs != null) {
                tagList.func_74742_a((NBTBase)fs.writeToNBT(new NBTTagCompound()));
            }
        }
        nbt.func_74782_a("fluids", (NBTBase)tagList);
        return nbt;
    }
    
    public int getFluidTypes() {
        return this.fluids.size();
    }
    
    @Nullable
    public FluidStack getFluid() {
        return (this.fluids.size() > 0) ? this.fluids.get(this.fluids.size() - 1) : null;
    }
    
    public int getFluidAmount() {
        int sum = 0;
        for (final FluidStack fs : this.fluids) {
            sum += fs.amount;
        }
        return sum;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public FluidTankInfo getInfo() {
        final FluidStack fs = this.getFluid();
        int capacity = this.capacity - this.getFluidAmount();
        if (fs != null) {
            capacity += fs.amount;
        }
        return new FluidTankInfo(fs, capacity);
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return new IFluidTankProperties[0];
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        final int space = this.capacity - this.getFluidAmount();
        final int toFill = Math.min(resource.amount, space);
        if (!doFill) {
            return toFill;
        }
        for (final FluidStack fs : this.fluids) {
            if (fs.isFluidEqual(resource)) {
                final FluidStack fluidStack = fs;
                fluidStack.amount += toFill;
                return toFill;
            }
        }
        this.fluids.add(Utils.copyFluidStackWithAmount(resource, toFill, true));
        return toFill;
    }
    
    @Nullable
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        if (this.fluids.isEmpty()) {
            return null;
        }
        final Iterator<FluidStack> it = this.fluids.iterator();
        while (it.hasNext()) {
            final FluidStack fs = it.next();
            if (fs.isFluidEqual(resource)) {
                final int amount = Math.min(resource.amount, fs.amount);
                if (doDrain) {
                    final FluidStack fluidStack = fs;
                    fluidStack.amount -= amount;
                    if (fs.amount <= 0) {
                        it.remove();
                    }
                }
                return Utils.copyFluidStackWithAmount(resource, amount, true);
            }
        }
        return null;
    }
    
    public static FluidStack drain(final int remove, final FluidStack removeFrom, final Iterator<FluidStack> removeIt, final boolean doDrain) {
        final int amount = Math.min(remove, removeFrom.amount);
        if (doDrain) {
            removeFrom.amount -= amount;
            if (removeFrom.amount <= 0) {
                removeIt.remove();
            }
        }
        return Utils.copyFluidStackWithAmount(removeFrom, amount, true);
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        if (this.fluids.isEmpty()) {
            return null;
        }
        return this.drain(new FluidStack(this.getFluid(), maxDrain), doDrain);
    }
}
