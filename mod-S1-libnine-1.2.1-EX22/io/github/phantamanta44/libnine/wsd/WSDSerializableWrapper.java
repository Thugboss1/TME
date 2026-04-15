// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.wsd;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.Virtue;
import io.github.phantamanta44.libnine.util.data.INbtSerializable;

public class WSDSerializableWrapper<T extends INbtSerializable> extends L9WSD
{
    private T value;
    
    public WSDSerializableWrapper(final Virtue virtue, final IWSDIdentity<?> identity, final T initialValue) {
        super(virtue, identity);
        this.value = initialValue;
    }
    
    public T get() {
        return this.value;
    }
    
    public void set(final T value) {
        this.value = value;
        this.func_76185_a();
    }
    
    public void serNBT(final NBTTagCompound tag) {
        this.value.serNBT(tag);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        this.value.deserNBT(tag);
    }
}
