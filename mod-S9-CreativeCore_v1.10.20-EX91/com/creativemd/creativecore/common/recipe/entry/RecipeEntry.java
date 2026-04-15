// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe.entry;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public abstract class RecipeEntry
{
    public abstract boolean isEntry(final ItemStack p0);
    
    public abstract int getStackSize(final ItemStack p0);
    
    public void consumeItemStack(final int amount, final int index, final IInventory inventory) {
        final ItemStack stack = inventory.func_70301_a(index);
        stack.func_190918_g(amount * this.getStackSize(stack));
        if (stack.func_190926_b()) {
            inventory.func_70299_a(index, (ItemStack)null);
        }
    }
    
    public static boolean isObject(final ItemStack stack, final Object object) {
        if (stack == null) {
            return object == null;
        }
        if (object instanceof Block) {
            return Block.func_149634_a(stack.func_77973_b()) == object;
        }
        if (object instanceof Item) {
            return stack.func_77973_b() == object;
        }
        if (object instanceof ItemStack) {
            final ItemStack input = (ItemStack)object;
            return stack.func_77973_b() == input.func_77973_b() && stack.func_77960_j() == input.func_77960_j() && (stack.func_77978_p() == input.func_77978_p() || (stack.func_77942_o() && input.func_77942_o() && stack.func_77978_p().equals((Object)input.func_77978_p())));
        }
        if (object instanceof String) {
            final int[] ores = OreDictionary.getOreIDs(stack);
            final int id = OreDictionary.getOreID((String)object);
            for (int i = 0; i < ores.length; ++i) {
                if (ores[i] == id) {
                    return true;
                }
            }
            return false;
        }
        return stack == null;
    }
}
