// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat.mekanism;

import mekanism.api.gas.IGasItem;
import com.supermartijn642.trashcans.compat.Compatibility;
import mekanism.api.gas.GasStack;
import net.minecraft.nbt.NBTTagCompound;
import com.supermartijn642.trashcans.filter.ItemFilter;
import net.minecraft.item.ItemStack;
import com.supermartijn642.trashcans.filter.IFilterManager;

public class GasFilterManager implements IFilterManager
{
    @Override
    public ItemFilter createFilter(final ItemStack stack) {
        return new GasFilter(stack);
    }
    
    @Override
    public ItemFilter readFilter(final NBTTagCompound compound) {
        return new GasFilter(compound);
    }
    
    private static class GasFilter extends ItemFilter
    {
        GasStack stack;
        
        public GasFilter(final ItemStack stack) {
            this.stack = getGas(stack);
            if (this.stack != null) {
                this.stack = this.stack.copy();
            }
        }
        
        public GasFilter(final NBTTagCompound compound) {
            this.stack = GasStack.readFromNBT(compound);
        }
        
        @Override
        public boolean matches(final Object stack) {
            final GasStack fluid = (GasStack)((stack instanceof GasStack) ? stack : ((stack instanceof ItemStack) ? getGas((ItemStack)stack) : null));
            return fluid != null && fluid.isGasEqual(this.stack);
        }
        
        @Override
        public ItemStack getRepresentingItem() {
            return Compatibility.MEKANISM.getChemicalTankForGasStack(this.stack);
        }
        
        @Override
        public NBTTagCompound write() {
            return this.stack.write(new NBTTagCompound());
        }
        
        @Override
        public boolean isValid() {
            return this.stack != null && this.stack.amount > 0;
        }
        
        private static GasStack getGas(final ItemStack stack) {
            final GasStack gasStack = (stack.func_77973_b() instanceof IGasItem) ? ((IGasItem)stack.func_77973_b()).getGas(stack) : null;
            return (gasStack != null && gasStack.amount > 0) ? gasStack : null;
        }
    }
}
