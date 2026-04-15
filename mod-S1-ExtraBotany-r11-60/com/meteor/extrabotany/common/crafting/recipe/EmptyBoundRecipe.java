// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting.recipe;

import net.minecraft.nbt.NBTTagList;
import vazkii.botania.common.crafting.recipe.HelmRevealingRecipe;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.item.IRelic;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class EmptyBoundRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundRelic = false;
        boolean foundItem = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IRelic && !foundRelic) {
                    foundRelic = true;
                }
                else if (!foundItem) {
                    if (stack.func_77973_b() != ModItems.material || stack.func_77960_j() != 7) {
                        return false;
                    }
                    foundItem = true;
                }
            }
        }
        return foundRelic && foundItem;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack item = ItemStack.field_190927_a;
        ItemStack cloth = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IRelic) {
                item = stack;
            }
            if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.material && stack.func_77960_j() == 7) {
                cloth = stack;
            }
        }
        if (item.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copy = item.func_77946_l();
        if (!ItemNBTHelper.getString(cloth, "uuid", "").isEmpty()) {
            ItemNBTHelper.setString(copy, "soulbindUUID", ItemNBTHelper.getString(cloth, "uuid", ""));
        }
        else {
            ItemNBTHelper.setString(copy, "soulbindUUID", "");
        }
        final NBTTagList enchList = ItemNBTHelper.getList(item, "ench", 10, true);
        if (enchList != null) {
            ItemNBTHelper.setList(copy, "ench", enchList);
        }
        HelmRevealingRecipe.copyTCData(item, copy);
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
