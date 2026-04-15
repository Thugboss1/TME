// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data;

import net.minecraft.nbt.NBTTagCompound;

public interface INbtSerializable
{
    void serNBT(final NBTTagCompound p0);
    
    void deserNBT(final NBTTagCompound p0);
}
