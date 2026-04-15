// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.fluids.FluidTank;

public class FluidTankSerial extends FluidTank implements INBTSerializable<NBTTagCompound>
{
    public FluidTankSerial(final int capacity) {
        super(capacity);
    }
    
    public FluidTankSerial(final FluidStack stack, final int capacity) {
        super(stack, capacity);
    }
    
    public FluidTankSerial(final Fluid fluid, final int amount, final int capacity) {
        super(fluid, amount, capacity);
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.writeToNBT(nbt);
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.readFromNBT(nbt);
    }
    
    public boolean isEmpty() {
        return this.fluid == null || this.fluid.amount == 0;
    }
    
    protected void onChangeFill() {
        this.onChange();
    }
    
    protected void onChange() {
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        final int fill = super.fill(resource, doFill);
        if (doFill && fill != 0) {
            this.onChangeFill();
        }
        return fill;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        final FluidStack drain = super.drain(maxDrain, doDrain);
        if (doDrain && drain != null) {
            this.onChangeDrain();
        }
        return drain;
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        final FluidStack drain = super.drain(resource, doDrain);
        if (doDrain && drain != null) {
            this.onChangeDrain();
        }
        return drain;
    }
    
    protected void onChangeDrain() {
        this.onChange();
    }
    
    public boolean isFull() {
        return this.fluid != null && this.fluid.amount >= this.capacity;
    }
}
