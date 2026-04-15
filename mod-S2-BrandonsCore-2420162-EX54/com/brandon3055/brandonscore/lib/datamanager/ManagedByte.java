// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;

public class ManagedByte extends AbstractManagedData
{
    public byte value;
    private byte lastTickValue;
    
    public ManagedByte(final int value) {
        final byte b = (byte)value;
        this.lastTickValue = b;
        this.value = b;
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
        output.writeByte((int)this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readByte();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74774_a(this.name, this.value);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74771_c(this.name);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
