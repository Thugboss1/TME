// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyEnum<T extends Enum> extends NetPropertyAbstract<T>
{
    public NetPropertyEnum(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyEnum(final IPropertyChangeHandler handler, final T initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74768_a("Val", this.value.ordinal());
            nbt.func_74778_a("Class", this.value.getClass().getName());
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("Class") && nbt.func_74764_b("Val")) {
            try {
                final Class<T> c = (Class<T>)Class.forName(nbt.func_74779_i("Class"));
                final T[] values = (T[])c.getMethod("values", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                this.value = values[nbt.func_74762_e("Val")];
            }
            catch (final Throwable t) {}
        }
    }
}
