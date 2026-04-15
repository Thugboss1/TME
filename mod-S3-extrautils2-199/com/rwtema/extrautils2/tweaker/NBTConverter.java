// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagInt;
import crafttweaker.api.data.IData;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.data.IDataConverter;

public class NBTConverter implements IDataConverter<NBTBase>
{
    public static final NBTConverter INSTANCE;
    
    public static NBTBase from(final IData data) {
        return (NBTBase)data.convert((IDataConverter)NBTConverter.INSTANCE);
    }
    
    public NBTBase fromBool(final boolean value) {
        return (NBTBase)new NBTTagInt((int)(value ? 1 : 0));
    }
    
    public NBTBase fromByte(final byte value) {
        return (NBTBase)new NBTTagByte(value);
    }
    
    public NBTBase fromShort(final short value) {
        return (NBTBase)new NBTTagShort(value);
    }
    
    public NBTBase fromInt(final int value) {
        return (NBTBase)new NBTTagInt(value);
    }
    
    public NBTBase fromLong(final long value) {
        return (NBTBase)new NBTTagLong(value);
    }
    
    public NBTBase fromFloat(final float value) {
        return (NBTBase)new NBTTagFloat(value);
    }
    
    public NBTBase fromDouble(final double value) {
        return (NBTBase)new NBTTagDouble(value);
    }
    
    public NBTBase fromString(final String value) {
        return (NBTBase)new NBTTagString(value);
    }
    
    public NBTBase fromList(final List<IData> values) {
        final NBTTagList result = new NBTTagList();
        for (final IData value : values) {
            result.func_74742_a(from(value));
        }
        return (NBTBase)result;
    }
    
    public NBTBase fromMap(final Map<String, IData> values) {
        final NBTTagCompound result = new NBTTagCompound();
        for (final Map.Entry<String, IData> entry : values.entrySet()) {
            result.func_74782_a((String)entry.getKey(), from(entry.getValue()));
        }
        return (NBTBase)result;
    }
    
    public NBTBase fromByteArray(final byte[] value) {
        return (NBTBase)new NBTTagByteArray(value);
    }
    
    public NBTBase fromIntArray(final int[] value) {
        return (NBTBase)new NBTTagIntArray(value);
    }
    
    static {
        INSTANCE = new NBTConverter();
    }
}
