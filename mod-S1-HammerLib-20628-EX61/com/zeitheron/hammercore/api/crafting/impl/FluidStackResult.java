// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import net.minecraftforge.fluids.FluidStack;
import com.zeitheron.hammercore.api.crafting.ICraftingResult;

public class FluidStackResult implements ICraftingResult<FluidStack>
{
    protected FluidStack output;
    
    public FluidStackResult(final FluidStack output) {
        this.output = output;
    }
    
    @Override
    public FluidStack getBaseOutput() {
        return this.output.copy();
    }
    
    @Override
    public Class<FluidStack> getType() {
        return FluidStack.class;
    }
}
