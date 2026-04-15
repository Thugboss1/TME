// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container.slots;

import appeng.api.storage.data.IAEFluidStack;

public interface IMEFluidSlot
{
    IAEFluidStack getAEFluidStack();
    
    default boolean shouldRenderAsFluid() {
        return true;
    }
}
