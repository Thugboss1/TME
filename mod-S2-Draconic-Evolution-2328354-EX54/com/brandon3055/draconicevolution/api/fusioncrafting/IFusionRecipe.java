// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IFusionRecipe
{
    ItemStack getRecipeOutput(@Nullable final ItemStack p0);
    
    boolean isRecipeCatalyst(final ItemStack p0);
    
    List getRecipeIngredients();
    
    int getRecipeTier();
    
    ItemStack getRecipeCatalyst();
    
    boolean matches(final IFusionCraftingInventory p0, final World p1, final BlockPos p2);
    
    void craft(final IFusionCraftingInventory p0, final World p1, final BlockPos p2);
    
    @Deprecated
    default int getEnergyCost() {
        return 0;
    }
    
    default long getIngredientEnergyCost() {
        return this.getEnergyCost();
    }
    
    void onCraftingTick(final IFusionCraftingInventory p0, final World p1, final BlockPos p2);
    
    String canCraft(final IFusionCraftingInventory p0, final World p1, final BlockPos p2);
}
