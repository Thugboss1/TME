// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.nbt.NBTTagCompound;

public class SensitiveTagCompound extends NBTTagCompound
{
    private boolean changed;
    private Set<String> changedTags;
    
    public SensitiveTagCompound() {
        this.changed = false;
        this.changedTags = new HashSet<String>();
    }
    
    public void func_74774_a(final String key, final byte value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagByte(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagByte && ((NBTTagByte)b).func_150290_f() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74773_a(final String key, final byte[] value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagByteArray(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagByteArray && ((NBTTagByteArray)b).func_150292_c() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74780_a(final String key, final double value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagDouble(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagDouble && ((NBTTagDouble)b).func_150286_g() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74776_a(final String key, final float value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagFloat(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagFloat && ((NBTTagFloat)b).func_150288_h() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74783_a(final String key, final int[] value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagIntArray(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagIntArray && ((NBTTagIntArray)b).func_150302_c() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74768_a(final String key, final int value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagInt(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagInt && ((NBTTagInt)b).func_150287_d() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74772_a(final String key, final long value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagLong(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagLong && ((NBTTagLong)b).func_150291_c() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74777_a(final String key, final short value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagShort(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagShort && ((NBTTagShort)b).func_150289_e() != value) {
            this.updateChanged(key);
        }
    }
    
    public void func_74778_a(final String key, final String value) {
        final NBTBase b = this.field_74784_a.put(key, new NBTTagString(value));
        if (b == null) {
            this.updateChanged(key);
        }
        else if (b instanceof NBTTagString && !((NBTTagString)b).func_150285_a_().equals(value)) {
            this.updateChanged(key);
        }
    }
    
    public void func_74782_a(final String key, final NBTBase value) {
        final NBTBase b = this.field_74784_a.put(key, value);
        if (b == null) {
            this.updateChanged(key);
        }
        else if (!b.equals((Object)value)) {
            this.updateChanged(key);
        }
    }
    
    public void updateChanged(final String key) {
        this.changedTags.add(key);
        this.changed = true;
    }
    
    public NBTTagCompound getChangedCopy() {
        final NBTTagCompound tag = new NBTTagCompound();
        for (final String s : this.changedTags) {
            tag.field_74784_a.put(s, this.field_74784_a.get(s));
        }
        return tag;
    }
    
    public boolean hasChanged() {
        return this.changed;
    }
    
    public void reset() {
        this.changed = false;
        this.changedTags.clear();
    }
}
