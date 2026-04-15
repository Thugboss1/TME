// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyIntArray extends NetPropertyAbstract<int[]>
{
    public NetPropertyIntArray(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyIntArray(final IPropertyChangeHandler handler, final int[] initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.value = (T)(Object)nbt.func_74759_k("Val");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74783_a("Val", (int[])(Object)this.value);
        }
        return nbt;
    }
}
