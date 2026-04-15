// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.nbt.NBTTagList;

public interface ISustainedInventory
{
    void setInventory(final NBTTagList p0, final Object... p1);
    
    NBTTagList getInventory(final Object... p0);
}
