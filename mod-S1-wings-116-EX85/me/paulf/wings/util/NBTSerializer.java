// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraft.nbt.NBTBase;

public interface NBTSerializer<T, N extends NBTBase>
{
    N serialize(final T p0);
    
    T deserialize(final N p0);
}
