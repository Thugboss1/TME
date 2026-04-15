// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.nbt;

import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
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
    
    private static Result copyAndHash(final NBTBase base) {
        final byte id = base.func_74732_a();
        switch (id) {
            case 1: {
                final NBTTagByte cache = NBTCache.toCachedByte((NBTTagByte)base);
                return new Result((NBTBase)cache, cache.hashCode());
            }
            case 2: {
                final NBTTagShort cache2 = NBTCache.toCachedShort((NBTTagShort)base);
                return new Result((NBTBase)cache2, cache2.hashCode());
            }
            case 3: {
                final NBTTagInt cache3 = NBTCache.toCachedInt((NBTTagInt)base);
                return new Result((NBTBase)cache3, cache3.hashCode());
            }
            case 4: {
                final NBTTagLong cache4 = NBTCache.toCachedLong((NBTTagLong)base);
                return new Result((NBTBase)cache4, cache4.hashCode());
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
            case 5: {
                final NBTTagFloat cache5 = NBTCache.toCachedFloat((NBTTagFloat)base);
                return new Result((NBTBase)cache5, cache5.hashCode());
            }
            case 6: {
                final NBTTagDouble cache6 = NBTCache.toCachedDouble((NBTTagDouble)base);
                return new Result((NBTBase)cache6, cache6.hashCode());
            }
            default: {
                return new Result(base.func_74737_b(), base.hashCode());
            }
        }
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
    
    private static class Result
    {
        public final NBTBase base;
        public final int hash;
        
        public Result(final NBTBase base, final int hash) {
            this.base = base;
            this.hash = hash;
        }
    }
}
