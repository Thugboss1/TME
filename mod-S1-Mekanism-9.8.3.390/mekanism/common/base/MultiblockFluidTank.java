// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import mekanism.common.tile.TileEntityMultiblock;

public abstract class MultiblockFluidTank<MULTIBLOCK extends TileEntityMultiblock> implements IFluidTank
{
    protected final MULTIBLOCK multiblock;
    
    protected MultiblockFluidTank(final MULTIBLOCK multiblock) {
        this.multiblock = multiblock;
    }
    
    public abstract void setFluid(final FluidStack p0);
    
    protected abstract void updateValveData();
    
    public int fill(@Nullable final FluidStack resource, final boolean doFill) {
        if (this.multiblock.structure == null || this.multiblock.func_145831_w().field_72995_K) {
            return 0;
        }
        if (resource == null) {
            return 0;
        }
        FluidStack fluidStack = this.getFluid();
        if (fluidStack != null && !fluidStack.isFluidEqual(resource)) {
            return 0;
        }
        if (fluidStack == null) {
            if (resource.amount <= this.getCapacity()) {
                if (doFill) {
                    this.setFluid(fluidStack = resource.copy());
                    if (resource.amount > 0) {
                        MekanismUtils.saveChunk(this.multiblock);
                        this.updateValveData();
                    }
                }
                return resource.amount;
            }
            if (doFill) {
                this.setFluid(fluidStack = resource.copy());
                fluidStack.amount = this.getCapacity();
                if (this.getCapacity() > 0) {
                    MekanismUtils.saveChunk(this.multiblock);
                    this.updateValveData();
                }
            }
            return this.getCapacity();
        }
        else {
            final int needed = this.getCapacity() - fluidStack.amount;
            if (resource.amount <= needed) {
                if (doFill) {
                    final FluidStack fluidStack2 = fluidStack;
                    fluidStack2.amount += resource.amount;
                    if (resource.amount > 0) {
                        MekanismUtils.saveChunk(this.multiblock);
                        this.updateValveData();
                    }
                }
                return resource.amount;
            }
            if (doFill) {
                fluidStack.amount = this.getCapacity();
                if (needed > 0) {
                    MekanismUtils.saveChunk(this.multiblock);
                    this.updateValveData();
                }
            }
            return needed;
        }
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        if (this.multiblock.structure == null || this.multiblock.func_145831_w().field_72995_K) {
            return null;
        }
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack == null || fluidStack.amount <= 0) {
            return null;
        }
        int used = maxDrain;
        if (fluidStack.amount < used) {
            used = fluidStack.amount;
        }
        if (doDrain) {
            final FluidStack fluidStack2 = fluidStack;
            fluidStack2.amount -= used;
        }
        final FluidStack drained = new FluidStack(fluidStack, used);
        if (fluidStack.amount <= 0) {
            this.setFluid(null);
        }
        if (drained.amount > 0 && doDrain) {
            MekanismUtils.saveChunk(this.multiblock);
            this.multiblock.sendPacketToRenderer();
        }
        return drained;
    }
    
    public int getFluidAmount() {
        if (this.multiblock.structure != null) {
            final FluidStack fluid = this.getFluid();
            return (fluid == null) ? 0 : fluid.amount;
        }
        return 0;
    }
    
    public FluidTankInfo getInfo() {
        return new FluidTankInfo((IFluidTank)this);
    }
}
