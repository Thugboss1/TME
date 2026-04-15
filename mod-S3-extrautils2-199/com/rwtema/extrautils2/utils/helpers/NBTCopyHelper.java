// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import org.apache.commons.lang3.Validate;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import java.util.Set;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;

public class NBTCopyHelper
{
    public static ResultNBT copyAndHashNBT(final NBTTagCompound tag) {
        int hash = 10;
        final NBTTagCompound copy = new NBTTagCompound();
        for (final String s : tag.func_150296_c()) {
            final Result result = copyAndHash(tag.func_74781_a(s));
            hash += (s.hashCode() ^ result.hash);
            copy.func_74782_a(s, result.base);
        }
        return new ResultNBT(copy, hash);
    }
    
    public static Result copyAndHash(final NBTBase base) {
        final byte id = base.func_74732_a();
        switch (id) {
            case 1: {
                final NBTTagByte cache = Cache.getCachedByte(((NBTTagByte)base).func_150290_f());
                return new Result((NBTBase)cache, cache.hashCode());
            }
            case 3: {
                final NBTTagInt cache2 = Cache.toCachedInt((NBTTagInt)base);
                return new Result((NBTBase)cache2, cache2.hashCode());
            }
            case 10: {
                int hash = 10;
                final NBTTagCompound copy = new NBTTagCompound();
                final NBTTagCompound tag = (NBTTagCompound)base;
                for (final String s : tag.func_150296_c()) {
                    final Result result = copyAndHash(tag.func_74781_a(s));
                    hash += (s.hashCode() ^ result.hash);
                    copy.func_74782_a(s, result.base);
                }
                return new Result((NBTBase)copy, hash);
            }
            case 9: {
                final NBTTagList list = (NBTTagList)base;
                final int tagType = list.func_150303_d();
                if (tagType == 0) {
                    return new Result((NBTBase)list.func_74737_b(), list.hashCode());
                }
                final NBTTagList copy2 = new NBTTagList();
                int hash2 = 9;
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final Result result = copyAndHash(list.func_179238_g(i));
                    hash2 = hash2 * 31 + result.hash;
                    copy2.func_74742_a(result.base);
                }
                return new Result((NBTBase)copy2, hash2);
            }
            case 7:
            case 11: {
                return new Result(base.func_74737_b(), base.hashCode());
            }
            default: {
                return new Result(base, base.hashCode());
            }
        }
    }
    
    public static boolean equal(final NBTBase a, final NBTBase b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        final byte id = a.func_74732_a();
        if (id != b.func_74732_a()) {
            return false;
        }
        if (id == 10) {
            return equalNBT((NBTTagCompound)a, (NBTTagCompound)b);
        }
        if (id == 9) {
            return equalTagList((NBTTagList)a, (NBTTagList)b);
        }
        return a.equals((Object)b);
    }
    
    public static boolean equalTagList(final NBTTagList a, final NBTTagList b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        final int tagCount = a.func_74745_c();
        if (tagCount != b.func_74745_c()) {
            return false;
        }
        if (a.func_150303_d() != b.func_150303_d()) {
            return false;
        }
        for (int i = 0; i < tagCount; ++i) {
            if (!equal(a.func_179238_g(i), b.func_179238_g(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equalNBT(final NBTTagCompound a, final NBTTagCompound b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        final Set<String> aKeys = a.func_150296_c();
        final Set<String> bKeys = b.func_150296_c();
        if (aKeys.size() != bKeys.size()) {
            return false;
        }
        for (final String aKey : aKeys) {
            if (!equal(a.func_74781_a(aKey), b.func_74781_a(aKey))) {
                return false;
            }
        }
        return true;
    }
    
    public static class ResultNBT
    {
        public final NBTTagCompound copy;
        public final int hash;
        
        public ResultNBT(final NBTTagCompound copy, final int hash) {
            this.copy = copy;
            this.hash = hash;
        }
    }
    
    public static class Result
    {
        public final NBTBase base;
        public final int hash;
        
        public Result(final NBTBase base, final int hash) {
            this.base = base;
            this.hash = hash;
        }
    }
    
    public static class Cache
    {
        public static final NBTTagByte FALSE;
        public static final NBTTagByte TRUE;
        private static final NumbersCache[] NUM_CACHE;
        
        public static NBTTagByte getCachedByte(final byte b) {
            return Cache.NUM_CACHE[b + 128].byteValue;
        }
        
        public static NBTTagInt toCachedInt(final NBTTagInt original) {
            final int i = original.func_150287_d();
            return (i >= -128 && i <= 127) ? Cache.NUM_CACHE[i + 128].intValue : original;
        }
        
        public static NBTTagInt getInt(final int i) {
            return (i >= -128 && i <= 127) ? Cache.NUM_CACHE[i + 128].intValue : new NBTTagInt(i);
        }
        
        static {
            NUM_CACHE = new NumbersCache[256];
            for (int i = 0; i < 256; ++i) {
                Cache.NUM_CACHE[i] = new NumbersCache(i - 128);
            }
            FALSE = getCachedByte((byte)0);
            TRUE = getCachedByte((byte)1);
        }
        
        private static class NumbersCache
        {
            final NBTTagByte byteValue;
            final NBTTagShort shortValue;
            final NBTTagInt intValue;
            final NBTTagLong longValue;
            
            private NumbersCache(final int n) {
                Validate.isTrue(n >= -128 && n <= 127);
                this.byteValue = new NBTTagByte((byte)n);
                this.shortValue = new NBTTagShort((short)n);
                this.intValue = new NBTTagInt(n);
                this.longValue = new NBTTagLong((long)n);
            }
        }
    }
}
