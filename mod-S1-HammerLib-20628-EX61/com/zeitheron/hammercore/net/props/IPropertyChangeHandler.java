// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public interface IPropertyChangeHandler
{
    int registerProperty(final NetPropertyAbstract p0);
    
    void load(final int p0, final NBTTagCompound p1);
    
    void notifyOfChange(final NetPropertyAbstract p0);
    
    void sendChangesToNearby();
}
