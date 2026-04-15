// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import java.util.HashMap;
import java.util.Map;

public class ManagedEnum<T extends Enum<T>> extends AbstractManagedData
{
    public T value;
    public T lastTickValue;
    public Map<Integer, T> indexToValue;
    public Map<T, Integer> valueToIndex;
    
    public ManagedEnum(final T value) {
        this.indexToValue = new HashMap<Integer, T>();
        this.valueToIndex = new HashMap<T, Integer>();
        this.lastTickValue = value;
        this.value = value;
        final T[] v = value.getDeclaringClass().getEnumConstants();
        if (v.length > 255) {
            throw new RuntimeException("Max enum size supported by SyncableEnum is 255");
        }
        for (int i = 0; i < v.length; ++i) {
            this.indexToValue.put(i, v[i]);
            this.valueToIndex.put(v[i], i);
        }
    }
    
    @Override
    public boolean detectChanges() {
        if (this.value != this.lastTickValue) {
            this.lastTickValue = this.value;
            return true;
        }
        return false;
    }
    
    @Override
    public void toBytes(final MCDataOutput output) {
        output.writeByte((int)this.valueToIndex.get(this.value).byteValue());
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = this.indexToValue.get(input.readByte() & 0xFF);
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74774_a(this.name, this.valueToIndex.get(this.value).byteValue());
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = this.indexToValue.get(compound.func_74771_c(this.name) & 0xFF);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
