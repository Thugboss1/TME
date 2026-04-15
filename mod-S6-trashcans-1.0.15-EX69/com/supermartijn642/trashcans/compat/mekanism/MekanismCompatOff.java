// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat.mekanism;

import java.util.function.Supplier;
import com.supermartijn642.trashcans.filter.ItemFilter;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;

public class MekanismCompatOff
{
    public boolean isInstalled() {
        return false;
    }
    
    public Capability<?> getGasHandlerCapability() {
        return null;
    }
    
    public boolean doesItemHaveGasStored(final ItemStack stack) {
        return false;
    }
    
    public boolean drainGasFromItem(final ItemStack stack) {
        return false;
    }
    
    public <R> R getGasHandler(final ArrayList<ItemFilter> filters, final Supplier<Boolean> whitelist) {
        return null;
    }
    
    public boolean isGasStack(final Object obj) {
        return false;
    }
    
    public ItemStack getChemicalTankForGasStack(final Object gasStack) {
        return ItemStack.field_190927_a;
    }
}
