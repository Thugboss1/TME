// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyByteArray extends NetPropertyAbstract<byte[]>
{
    public NetPropertyByteArray(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyByteArray(final IPropertyChangeHandler handler, final byte[] initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.value = (T)(Object)nbt.func_74770_j("Val");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74773_a("Val", (byte[])(Object)this.value);
        }
        return nbt;
    }
}
