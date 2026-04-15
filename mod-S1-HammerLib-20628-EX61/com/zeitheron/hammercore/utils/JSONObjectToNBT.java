// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;

public class JSONObjectToNBT
{
    public static NBTTagCompound convert(final JSONObject obj) throws JSONException {
        final NBTTagCompound nbt = new NBTTagCompound();
        for (final String k : obj.keySet()) {
            nbt.func_74782_a(k, convertToBase(obj.get(k)));
        }
        return nbt;
    }
    
    public static NBTTagList convert(final JSONArray array) throws JSONException {
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < array.length(); ++i) {
            list.func_74742_a(convertToBase(array.get(i)));
        }
        return list;
    }
    
    public static NBTBase convertToBase(final Object obj) throws JSONException {
        if (obj instanceof JSONObject) {
            return (NBTBase)convert((JSONObject)obj);
        }
        if (obj instanceof JSONArray) {
            return (NBTBase)convert((JSONArray)obj);
        }
        NBTBase base = null;
        if (obj instanceof Byte) {
            base = (NBTBase)new NBTTagByte((byte)obj);
        }
        if (obj instanceof byte[]) {
            base = (NBTBase)new NBTTagByteArray((byte[])obj);
        }
        if (obj instanceof Double) {
            base = (NBTBase)new NBTTagDouble((double)obj);
        }
        if (obj instanceof Float) {
            base = (NBTBase)new NBTTagFloat((float)obj);
        }
        if (obj instanceof Integer) {
            base = (NBTBase)new NBTTagInt((int)obj);
        }
        if (obj instanceof int[]) {
            base = (NBTBase)new NBTTagIntArray((int[])obj);
        }
        if (obj instanceof Long) {
            base = (NBTBase)new NBTTagLong((long)obj);
        }
        if (obj instanceof Short) {
            base = (NBTBase)new NBTTagShort((short)obj);
        }
        if (obj instanceof String) {
            base = (NBTBase)new NBTTagString((String)obj);
        }
        return base;
    }
}
