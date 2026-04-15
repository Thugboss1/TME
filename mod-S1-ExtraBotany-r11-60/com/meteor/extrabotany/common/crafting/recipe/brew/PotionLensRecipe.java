// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting.recipe.brew;

import vazkii.botania.api.brew.Brew;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import com.meteor.extrabotany.common.item.lens.ItemLens;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.brew.ItemBrewFlask;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class PotionLensRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundLens = false;
        boolean foundItem = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == ModItems.lens && !foundLens) {
                    foundLens = true;
                }
                else if (!foundItem) {
                    if (!(stack.func_77973_b() instanceof ItemBrewFlask)) {
                        return false;
                    }
                    foundItem = true;
                }
            }
        }
        return foundLens && foundItem;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack item = ItemStack.field_190927_a;
        ItemStack lens = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBrewFlask && item.func_190926_b()) {
                item = stack;
            }
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemLens && item.func_190926_b()) {
                lens = stack;
            }
        }
        if (item.func_190926_b() || lens.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final Brew brew = BotaniaAPI.getBrewFromKey(ItemNBTHelper.getString(item, "brewKey", ""));
        final ItemStack copy = lens.func_77946_l();
        final ItemLens bb = (ItemLens)copy.func_77973_b();
        ItemLens.setBrew(copy, brew.getKey());
        return copy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
