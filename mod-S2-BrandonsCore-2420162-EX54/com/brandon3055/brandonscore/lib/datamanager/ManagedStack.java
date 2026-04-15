// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.data.MCDataOutput;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ManagedStack extends AbstractManagedData
{
    @Nonnull
    public ItemStack value;
    @Nonnull
    private ItemStack lastTickValue;
    
    public ManagedStack(@Nonnull final ItemStack value) {
        this.value = value;
        this.lastTickValue = value.func_77946_l();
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
        output.writeItemStack(this.value);
    }
    
    @Override
    public void fromBytes(final MCDataInput input) {
        this.value = input.readItemStack();
    }
    
    @Override
    public void toNBT(final NBTTagCompound compound) {
        compound.func_74782_a(this.name, (NBTBase)this.value.func_77955_b(new NBTTagCompound()));
    }
    
    @Override
    public void fromNBT(final NBTTagCompound compound) {
        this.value = new ItemStack(compound.func_74775_l(this.name));
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
