// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;

public class NetPropertyBool extends NetPropertyAbstract<Boolean>
{
    public NetPropertyBool(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyBool(final IPropertyChangeHandler handler, final boolean initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74757_a("Val", this.value == Boolean.TRUE);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("Val") && nbt.func_74764_b("val")) {
            this.value = (T)Boolean.valueOf(nbt.func_74767_n("val"));
        }
        else {
            this.value = (T)Boolean.valueOf(nbt.func_74767_n("Val"));
        }
    }
    
    @Nonnull
    @Override
    public Boolean get() {
        return super.get() == Boolean.TRUE;
    }
    
    @Override
    public void set(final Boolean val) {
        super.set(val == Boolean.TRUE);
    }
}
