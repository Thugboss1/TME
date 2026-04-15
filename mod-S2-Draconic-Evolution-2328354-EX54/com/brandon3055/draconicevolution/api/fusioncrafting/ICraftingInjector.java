// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface ICraftingInjector
{
    int getPedestalTier();
    
    ItemStack getStackInPedestal();
    
    void setStackInPedestal(final ItemStack p0);
    
    boolean setCraftingInventory(@Nullable final IFusionCraftingInventory p0);
    
    EnumFacing getDirection();
    
    @Deprecated
    default int getCharge() {
        return 0;
    }
    
    default long getInjectorCharge() {
        return this.getCharge();
    }
    
    void onCraft();
}
