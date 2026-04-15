// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import net.minecraftforge.fluids.FluidTank;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;

public class FluidInfo
{
    String name;
    String texture;
    long amount;
    long capacity;
    int color;
    
    public FluidInfo(final String name, final String texture, final long amount, final long capacity) {
        this.name = name;
        this.texture = texture;
        this.amount = amount;
        this.capacity = capacity;
    }
    
    public FluidInfo(final IFluidTank tank) {
        if (tank.getFluid() != null) {
            this.amount = tank.getFluidAmount();
            if (this.amount > 0L) {
                this.name = tank.getFluid().getLocalizedName();
                this.texture = tank.getFluid().getFluid().getStill().toString();
                this.color = tank.getFluid().getFluid().getColor();
            }
        }
        this.capacity = tank.getCapacity();
    }
    
    public FluidInfo(final FluidStack stack, final long capacity) {
        if (stack != null) {
            this.amount = stack.amount;
            if (this.amount > 0L) {
                this.name = stack.getLocalizedName();
                this.texture = stack.getFluid().getStill().toString();
                this.color = stack.getFluid().getColor();
            }
        }
        this.capacity = capacity;
    }
    
    public FluidInfo(final Fluid fluid, final String name, final long amount, final long capacity) {
        if (fluid != null) {
            this.name = name;
            this.texture = fluid.getStill().toString();
            this.color = fluid.getColor();
        }
        this.amount = amount;
        this.capacity = capacity;
    }
    
    public void write(final ICardReader reader) {
        if (this.name != null) {
            reader.setString("name", this.name);
        }
        else {
            reader.setString("name", "");
        }
        if (this.texture != null) {
            reader.setString("texture", this.texture);
        }
        else {
            reader.setString("texture", "");
        }
        reader.setLong("amount", this.amount);
        reader.setLong("capacity", this.capacity);
        reader.setInt("color", this.color);
    }
    
    public void write(final ICardReader reader, final int i) {
        if (this.name != null) {
            reader.setString(String.format("_%dname", i), this.name);
        }
        else {
            reader.setString(String.format("_%dname", i), "");
        }
        reader.setLong(String.format("_%damount", i), this.amount);
        reader.setLong(String.format("_%dcapacity", i), this.capacity);
    }
    
    public static void addTank(final String name, final NBTTagCompound tag, final FluidTank tank) {
        final FluidStack stack = tank.getFluid();
        if (stack == null) {
            tag.func_74778_a(name, "N/A");
        }
        else {
            tag.func_74778_a(name, String.format("%s: %s mB", stack.getLocalizedName(), tank.getFluidAmount()));
        }
    }
    
    public static void addTank(final String name, final NBTTagCompound tag, final FluidStack stack) {
        if (stack == null) {
            tag.func_74778_a(name, "N/A");
        }
        else {
            tag.func_74778_a(name, String.format("%s: %s mB", stack.getLocalizedName(), stack.amount));
        }
    }
}
