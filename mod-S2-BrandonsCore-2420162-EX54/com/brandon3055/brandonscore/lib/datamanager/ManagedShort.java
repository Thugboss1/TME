// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;

public class ManagedShort extends AbstractManagedData
{
    public short value;
    private short lastTickValue;
    
    public ManagedShort(final int value) {
        final short n = (short)value;
        this.lastTickValue = n;
        this.value = n;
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
        output.writeShort((int)this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readShort();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74777_a(this.name, this.value);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74765_d(this.name);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
