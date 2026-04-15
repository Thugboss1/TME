// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import net.minecraft.nbt.NBTTagCompound;

public interface ICraftingLink
{
    boolean isCanceled();
    
    boolean isDone();
    
    void cancel();
    
    boolean isStandalone();
    
    void writeToNBT(final NBTTagCompound p0);
    
    String getCraftingID();
}
