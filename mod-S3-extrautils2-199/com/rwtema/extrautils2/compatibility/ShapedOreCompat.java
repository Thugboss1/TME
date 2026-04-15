// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedOreCompat extends ShapedOreRecipe implements RecipeCompat
{
    public ShapedOreCompat(final ResourceLocation location, @Nonnull final ItemStack result, final Object... recipe) {
        super(location, result, recipe);
        this.setRegistryName(location);
    }
    
    public final NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final ItemStack[] remainingItemsBase = this.getRemainingItemsBase(inv);
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(remainingItemsBase.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < remainingItemsBase.length; ++i) {
            stacks.set(i, (Object)remainingItemsBase[i]);
        }
        return stacks;
    }
    
    @Nonnull
    public ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting inv) {
        return (ItemStack[])ForgeHooks.defaultRecipeGetRemainingItems(inv).toArray((Object[])new ItemStack[inv.func_70302_i_()]);
    }
    
    public void setInput(final Object[] input) {
        throw new IllegalStateException();
    }
}
