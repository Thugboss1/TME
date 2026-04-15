// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import appeng.api.storage.data.IAEFluidStack;
import java.util.Map;

public interface IFluidSyncContainer
{
    void receiveFluidSlots(final Map<Integer, IAEFluidStack> p0);
}
