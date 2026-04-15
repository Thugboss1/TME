// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;

public interface ICraftingJob
{
    boolean isSimulation();
    
    long getByteTotal();
    
    void populatePlan(final IItemList<IAEItemStack> p0);
    
    IAEItemStack getOutput();
}
