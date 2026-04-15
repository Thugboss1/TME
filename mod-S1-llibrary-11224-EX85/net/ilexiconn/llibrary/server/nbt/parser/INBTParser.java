// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.nbt.parser;

import net.minecraft.nbt.NBTBase;

public interface INBTParser<V, T extends NBTBase>
{
    V parseTag(final T p0);
    
    T parseValue(final V p0);
}
