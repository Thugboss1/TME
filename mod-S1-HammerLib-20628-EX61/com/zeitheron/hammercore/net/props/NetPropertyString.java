// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyString extends NetPropertyAbstract<String>
{
    public NetPropertyString(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyString(final IPropertyChangeHandler handler, final String initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null && !((String)this.value).isEmpty()) {
            nbt.func_74778_a("Val", (String)this.value);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("Val") && nbt.func_74764_b("val")) {
            this.value = (T)nbt.func_74779_i("val");
        }
        else {
            this.value = (T)nbt.func_74779_i("Val");
        }
    }
    
    @Override
    public String get() {
        final String s = super.get();
        return (s == null) ? "" : s;
    }
}
