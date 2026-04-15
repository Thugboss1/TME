// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;

public interface RecipeCompat extends IRecipe
{
    default ItemStack[] defaultRecipeGetRemainingItems(final InventoryCrafting inv) {
        return (ItemStack[])ForgeHooks.defaultRecipeGetRemainingItems(inv).toArray((Object[])new ItemStack[inv.func_70302_i_()]);
    }
    
    default int getRecipeSize(final IRecipe compat) {
        return 9;
    }
    
    @Nonnull
    ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting p0);
    
    @Nonnull
    default NonNullList<ItemStack> func_179532_b(@Nonnull final InventoryCrafting inv) {
        final ItemStack[] remainingItemsBase = this.getRemainingItemsBase(inv);
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(remainingItemsBase.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < remainingItemsBase.length; ++i) {
            stacks.set(i, (Object)remainingItemsBase[i]);
        }
        return stacks;
    }
    
    default int func_77570_a() {
        return this.getRecipeSize();
    }
    
    default int getRecipeSize() {
        return 9;
    }
}
