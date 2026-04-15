// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data.serialization;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;

public interface ISerializationProvider<T>
{
    Class<T> getSerializationType();
    
    void serializeNBT(final T p0, final String p1, final NBTTagCompound p2);
    
    T deserializeNBT(final String p0, final NBTTagCompound p1);
    
    void serializeBytes(final T p0, final ByteUtils.Writer p1);
    
    T deserializeBytes(final ByteUtils.Reader p0);
}
