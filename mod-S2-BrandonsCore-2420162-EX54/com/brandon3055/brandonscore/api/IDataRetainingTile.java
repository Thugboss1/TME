// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.api;

import net.minecraft.nbt.NBTTagCompound;

public interface IDataRetainingTile
{
    void writeToItemStack(final NBTTagCompound p0, final boolean p1);
    
    void readFromItemStack(final NBTTagCompound p0);
    
    default boolean saveToItem() {
        return true;
    }
}
