// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeRevolver extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        ItemStack revolver = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (!revolver.func_190926_b() || !OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemRevolver, 1, 32767), stackInSlot, false) || stackInSlot.func_77952_i() == 1) {
                    return false;
                }
                revolver = stackInSlot;
            }
        }
        return !revolver.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack revolver = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (!revolver.func_190926_b() || !OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemRevolver, 1, 32767), stackInSlot, false) || stackInSlot.func_77952_i() == 1) {
                    return ItemStack.field_190927_a;
                }
                revolver = stackInSlot.func_77946_l();
            }
        }
        return revolver;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
