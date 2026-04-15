// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class MachineSlotFluid extends MachineSlot<FluidStack>
{
    @Nullable
    public final FluidStack filterStack;
    
    public MachineSlotFluid(final String name) {
        this(name, 1000, null);
    }
    
    public MachineSlotFluid(final String name, final int stackCapacity, @Nullable final FluidStack filterStack) {
        this(name, stackCapacity, false, filterStack);
    }
    
    public MachineSlotFluid(final String name, final int stackCapacity, final boolean optional, @Nullable final FluidStack filterStack) {
        this(name, stackCapacity, -1, optional, filterStack);
    }
    
    public MachineSlotFluid(final String name, final int stackCapacity, final int color, final boolean optional, @Nullable final FluidStack filterStack) {
        super(name, color, optional, stackCapacity);
        this.filterStack = filterStack;
    }
    
    public MachineSlotFluid(final String name, final int stackCapacity) {
        this(name, stackCapacity, null);
    }
    
    @Override
    public String toString() {
        return "SlotFluid{" + this.name + "}";
    }
    
    public boolean matchesFluidInput(final FluidStack stack) {
        return this.filterStack == null || this.filterStack.isFluidEqual(stack);
    }
}
