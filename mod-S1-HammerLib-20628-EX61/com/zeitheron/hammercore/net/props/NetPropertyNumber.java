// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import com.zeitheron.hammercore.utils.NBTUtils;
import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyNumber<T extends Number> extends NetPropertyAbstract<T>
{
    public NetPropertyNumber(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyNumber(final IPropertyChangeHandler handler, final T initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        NBTUtils.writeNumberToNBT("Val", nbt, this.value);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("Val") && nbt.func_74764_b("val")) {
            this.value = (T)NBTUtils.readNumberFromNBT("val", nbt);
        }
        else {
            this.value = (T)NBTUtils.readNumberFromNBT("Val", nbt);
        }
    }
    
    @Override
    public T get() {
        final T t = super.get();
        return (T)((t != null) ? t : Integer.valueOf(0));
    }
}
