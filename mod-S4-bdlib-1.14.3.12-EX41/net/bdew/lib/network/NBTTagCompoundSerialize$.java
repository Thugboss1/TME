// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.minecraft.nbt.NBTTagCompound;
import scala.Serializable;

public final class NBTTagCompoundSerialize$ implements Serializable
{
    public static final NBTTagCompoundSerialize$ MODULE$;
    
    static {
        new NBTTagCompoundSerialize$();
    }
    
    public NBTTagCompound ser2content(final NBTTagCompoundSerialize v) {
        return v.tag();
    }
    
    public NBTTagCompoundSerialize content2ser(final NBTTagCompound v) {
        return new NBTTagCompoundSerialize(v);
    }
    
    public NBTTagCompound $lessinit$greater$default$1() {
        return new NBTTagCompound();
    }
    
    private Object readResolve() {
        return NBTTagCompoundSerialize$.MODULE$;
    }
    
    private NBTTagCompoundSerialize$() {
        MODULE$ = this;
    }
}
