// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.utils;

import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagInt;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class NBTUtil
{
    public static NBTBase getTag(final String key, final NBTTagCompound tag) {
        final String[] path = key.split("\\.");
        NBTTagCompound deepTag = tag;
        for (final String i : path) {
            if (!deepTag.func_74764_b(i)) {
                return null;
            }
            if (!(deepTag.func_74781_a(i) instanceof NBTTagCompound)) {
                return deepTag.func_74781_a(i);
            }
            deepTag = deepTag.func_74775_l(i);
        }
        return (NBTBase)deepTag;
    }
    
    public static NBTTagCompound setTag(final String key, final NBTTagCompound targetTag, final NBTBase addedTag) {
        final String[] path = key.split("\\.");
        NBTTagCompound deepTag = targetTag;
        for (int i = 0; i < path.length - 1; ++i) {
            if (!deepTag.func_74764_b(path[i])) {
                deepTag.func_74782_a(path[i], (NBTBase)new NBTTagCompound());
            }
            deepTag = deepTag.func_74775_l(path[i]);
        }
        deepTag.func_74782_a(path[path.length - 1], addedTag);
        return targetTag;
    }
    
    public static NBTTagCompound createTag(final NBTTagCompound inTag, final Set<String> keys) {
        if (keys.contains("*")) {
            return inTag;
        }
        NBTTagCompound outTag = new NBTTagCompound();
        for (final String key : keys) {
            final NBTBase tagToAdd = getTag(key, inTag);
            if (tagToAdd != null) {
                outTag = setTag(key, outTag, tagToAdd);
            }
        }
        return outTag;
    }
    
    public static int getNBTInteger(final NBTTagCompound tag, final String keyname) {
        final NBTBase subtag = tag.func_74781_a(keyname);
        if (subtag instanceof NBTTagInt) {
            return tag.func_74762_e(keyname);
        }
        if (subtag instanceof NBTTagShort) {
            return tag.func_74765_d(keyname);
        }
        if (subtag instanceof NBTTagByte) {
            return tag.func_74771_c(keyname);
        }
        return 0;
    }
}
