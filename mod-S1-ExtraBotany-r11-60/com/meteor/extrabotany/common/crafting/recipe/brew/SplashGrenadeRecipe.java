// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting.recipe.brew;

import vazkii.botania.api.brew.Brew;
import com.meteor.extrabotany.common.item.brew.ItemBrewSplashGrenade;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.brew.ItemBrewCocktail;
import net.minecraft.init.Items;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class SplashGrenadeRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundManadrink = false;
        boolean foundItem = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == Items.field_185162_cT && !foundManadrink) {
                    foundManadrink = true;
                }
                else if (!foundItem) {
                    if (!(stack.func_77973_b() instanceof ItemBrewCocktail)) {
                        return false;
                    }
                    foundItem = true;
                }
            }
        }
        return foundManadrink && foundItem;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack item = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBrewCocktail && item.func_190926_b()) {
                item = stack;
            }
        }
        final Brew brew = BotaniaAPI.getBrewFromKey(ItemNBTHelper.getString(item, "brewKey", ""));
        final ItemStack copy = new ItemStack(ModItems.splashgrenade, 8);
        final ItemBrewSplashGrenade bb = (ItemBrewSplashGrenade)copy.func_77973_b();
        ItemBrewSplashGrenade.setBrew(copy, brew.getKey());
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
