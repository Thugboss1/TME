// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTBase;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;

public class ManagedNBT extends AbstractManagedData
{
    public NBTTagCompound value;
    private NBTTagCompound lastTickValue;
    
    public ManagedNBT(@Nonnull final NBTTagCompound value) {
        this.value = value;
        this.lastTickValue = value.func_74737_b();
    }
    
    @Override
    public boolean detectChanges() {
        if (this.value.equals((Object)this.lastTickValue)) {
            this.lastTickValue = this.value.func_74737_b();
            return true;
        }
        return false;
    }
    
    @Override
    public void toBytes(final MCDataOutput output) {
        output.writeNBTTagCompound(this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readNBTTagCompound();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74782_a(this.name, (NBTBase)this.value);
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74775_l(this.name);
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
