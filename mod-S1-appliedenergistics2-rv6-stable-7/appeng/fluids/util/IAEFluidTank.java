// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.util;

import appeng.api.storage.data.IAEFluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public interface IAEFluidTank extends IFluidHandler
{
    void setFluidInSlot(final int p0, final IAEFluidStack p1);
    
    IAEFluidStack getFluidInSlot(final int p0);
    
    int getSlots();
}
