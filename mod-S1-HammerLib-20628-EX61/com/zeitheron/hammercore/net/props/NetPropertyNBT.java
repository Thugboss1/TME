// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;

public class NetPropertyNBT<T extends NBTBase> extends NetPropertyAbstract<T>
{
    public NetPropertyNBT(final IPropertyChangeHandler handler, final T initialValue) {
        super(handler, initialValue);
    }
    
    public NetPropertyNBT(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        try {
            this.value = (T)nbt.func_74781_a("Val");
        }
        catch (final ClassCastException ex) {}
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74782_a("Val", (NBTBase)this.value);
        }
        return nbt;
    }
}
