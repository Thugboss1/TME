// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;

public class ManagedInt extends AbstractManagedData
{
    public int value;
    private int lastTickValue;
    
    public ManagedInt(final int value) {
        this.lastTickValue = value;
        this.value = value;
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
        output.writeInt(this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readInt();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74768_a(this.name, this.value);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74762_e(this.name);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
