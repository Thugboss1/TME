// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;

public class AnvilRecipe extends XUShapedRecipe
{
    public AnvilRecipe(final ResourceLocation location, final Block result, final Object... recipe) {
        super(location, result, recipe);
    }
    
    public AnvilRecipe(final ResourceLocation location, final Item result, final Object... recipe) {
        super(location, result, recipe);
    }
    
    public AnvilRecipe(final ResourceLocation location, final ItemStack result, final Object... recipe) {
        super(location, result, recipe);
    }
    
    @Nonnull
    @Override
    public ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting inv) {
        final ItemStack[] remainingItemsBase = super.getRemainingItemsBase(inv);
        for (int i = 0; i < remainingItemsBase.length; ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (StackHelper.isNonNull(stackInSlot) && stackInSlot.func_77973_b() == Item.func_150898_a(Blocks.field_150467_bQ)) {
                final ItemStack copy = stackInSlot.func_77946_l();
                StackHelper.setStackSize(copy, 1);
                remainingItemsBase[i] = copy;
            }
        }
        return remainingItemsBase;
    }
}
