// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;

public interface IManagedData
{
    void setName(final String p0);
    
    String getName();
    
    void setIndex(final int p0);
    
    int getIndex();
    
    boolean detectChanges();
    
    void toBytes(final MCDataOutput p0);
    
    void fromBytes(final MCDataInput p0);
    
    void toNBT(final NBTTagCompound p0);
    
    void fromNBT(final NBTTagCompound p0);
}
