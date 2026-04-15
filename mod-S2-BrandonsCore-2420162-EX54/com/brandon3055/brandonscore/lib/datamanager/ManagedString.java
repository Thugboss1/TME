// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import javax.annotation.Nonnull;

public class ManagedString extends AbstractManagedData
{
    public String value;
    private String lastTickValue;
    
    public ManagedString(@Nonnull final String value) {
        this.lastTickValue = value;
        this.value = value;
    }
    
    @Override
    public boolean detectChanges() {
        if (!this.value.equals(this.lastTickValue)) {
            this.lastTickValue = this.value;
            return true;
        }
        return false;
    }
    
    @Override
    public void toBytes(final MCDataOutput output) {
        output.writeString(this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readString();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74778_a(this.name, this.value);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74779_i(this.name);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
