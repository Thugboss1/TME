// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IFusionCraftingInventory
{
    @Nonnull
    ItemStack getStackInCore(final int p0);
    
    void setStackInCore(final int p0, @Nonnull final ItemStack p1);
    
    List<ICraftingInjector> getInjectors();
    
    @Deprecated
    default int getRequiredCharge() {
        return 0;
    }
    
    default long getIngredientEnergyCost() {
        return this.getRequiredCharge();
    }
    
    boolean craftingInProgress();
    
    int getCraftingStage();
}
