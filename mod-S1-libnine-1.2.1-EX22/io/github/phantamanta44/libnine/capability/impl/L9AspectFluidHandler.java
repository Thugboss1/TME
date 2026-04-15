// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.impl;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.stream.IntStream;
import java.util.function.Supplier;
import io.github.phantamanta44.libnine.component.reservoir.FluidReservoir;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class L9AspectFluidHandler implements IFluidHandler, ISerializable
{
    private final boolean overflowProtection;
    private final FluidReservoir[] tanks;
    
    public L9AspectFluidHandler(final boolean overflowProtection, final FluidReservoir... tanks) {
        this.overflowProtection = overflowProtection;
        this.tanks = tanks;
    }
    
    public L9AspectFluidHandler(final boolean overflowProtection, final int tankCount, final Supplier<FluidReservoir> tankFactory) {
        this(overflowProtection, (FluidReservoir[])IntStream.range(0, tankCount).mapToObj(i -> tankFactory.get()).toArray(FluidReservoir[]::new));
    }
    
    public FluidReservoir[] getTanks() {
        return this.tanks;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        final IFluidTankProperties[] props = new IFluidTankProperties[this.tanks.length];
        for (int i = 0; i < this.tanks.length; ++i) {
            props[i] = (IFluidTankProperties)new FluidTankProperties(this.tanks[i].getFluid(), this.tanks[i].getCapacity());
        }
        return props;
    }
    
    public int fill(FluidStack resource, final boolean doFill) {
        final int maxFill = resource.amount;
        resource = resource.copy();
        for (final FluidReservoir tank : this.tanks) {
            if (tank.canFillFluidType(resource)) {
                final int amount = tank.fill(resource, doFill);
                if (amount > 0 && this.overflowProtection) {
                    return amount;
                }
                final FluidStack fluidStack = resource;
                fluidStack.amount -= amount;
                if (resource.amount <= 0) {
                    return maxFill;
                }
            }
        }
        return maxFill - resource.amount;
    }
    
    @Nullable
    public FluidStack drain(FluidStack resource, final boolean doDrain) {
        if (resource.amount <= 0) {
            return null;
        }
        int drainRemaining = resource.amount;
        for (final FluidReservoir tank : this.tanks) {
            if (tank.canDrainFluidType(resource) && tank.hasFluid()) {
                final FluidStack drained = tank.drain(drainRemaining, doDrain);
                if (drained != null) {
                    drainRemaining -= drained.amount;
                    if (drainRemaining <= 0) {
                        return resource.copy();
                    }
                }
            }
        }
        if (drainRemaining >= resource.amount) {
            return null;
        }
        final FluidStack copy;
        resource = (copy = resource.copy());
        copy.amount -= drainRemaining;
        return resource;
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        for (final FluidReservoir tank : this.tanks) {
            if (tank.hasFluid()) {
                final FluidStack drained = tank.drain(maxDrain, doDrain);
                if (drained != null) {
                    return drained;
                }
            }
        }
        return null;
    }
    
    public void serNBT(final NBTTagCompound tag) {
        final NBTTagList list = new NBTTagList();
        for (final FluidReservoir tank : this.tanks) {
            final NBTTagCompound tankTag = new NBTTagCompound();
            tank.serNBT(tankTag);
            list.func_74742_a((NBTBase)tankTag);
        }
        tag.func_74782_a("Tanks", (NBTBase)list);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        final NBTTagList list = tag.func_150295_c("Tanks", 10);
        for (int i = 0; i < this.tanks.length; ++i) {
            this.tanks[i].deserNBT(list.func_150305_b(i));
        }
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        for (final FluidReservoir tank : this.tanks) {
            tank.serBytes(data);
        }
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        for (final FluidReservoir tank : this.tanks) {
            tank.deserBytes(data);
        }
    }
}
