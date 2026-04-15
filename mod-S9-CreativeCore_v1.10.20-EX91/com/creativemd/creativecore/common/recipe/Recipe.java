// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe;

import java.util.Collection;
import java.util.Arrays;
import net.minecraft.inventory.IInventory;
import java.util.ArrayList;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import net.minecraft.item.ItemStack;

public class Recipe
{
    public ItemStack[] output;
    public InfoStack[] input;
    
    public Recipe(final ItemStack output, final Object... input) {
        this(new ItemStack[] { output }, input);
    }
    
    public Recipe(final ItemStack[] output, final InfoStack[] info) {
        this.output = output;
        this.input = info;
    }
    
    public Recipe(final ItemStack[] output, final Object... input) {
        final ArrayList<InfoStack> info = new ArrayList<InfoStack>();
        for (int i = 0; i < input.length; ++i) {
            if (input[i] != null) {
                if (input[i] instanceof InfoStack) {
                    info.add((InfoStack)input[i]);
                }
                else {
                    final InfoStack infoStack = InfoStack.parseObject(input[i]);
                    if (infoStack != null) {
                        info.add(infoStack);
                    }
                }
            }
        }
        this.output = output;
        this.input = info.toArray(new InfoStack[0]);
    }
    
    public ItemStack[] getInputStacks() {
        final ItemStack[] stacks = new ItemStack[this.input.length];
        for (int i = 0; i < stacks.length; ++i) {
            if (this.input[i] != null) {
                stacks[i] = this.input[i].getItemStack();
            }
        }
        return stacks;
    }
    
    public void consumeRecipe(final IInventory inventory) {
        this.consumeRecipe(inventory, 1);
    }
    
    public void consumeRecipe(final IInventory inventory, final int amount) {
        final ArrayList<InfoStack> info = new ArrayList<InfoStack>(Arrays.asList(this.input));
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack != null) {
                for (int j = 0; j < info.size(); ++j) {
                    if (info.get(j).isInstance(stack)) {
                        stack.func_190918_g(info.get(j).stackSize * amount);
                        if (stack.func_190926_b()) {
                            inventory.func_70299_a(i, ItemStack.field_190927_a);
                        }
                        info.remove(j);
                        break;
                    }
                }
            }
        }
    }
    
    public ItemStack[] getCraftingResult(final IInventory inventory) {
        return this.output;
    }
    
    public int getNumberofResults(final IInventory inventory) {
        int limit = 1;
        final ArrayList<InfoStack> info = new ArrayList<InfoStack>(Arrays.asList(this.input));
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack != null) {
                boolean found = false;
                for (int j = 0; j < info.size(); ++j) {
                    if (info.get(i).isInstance(stack)) {
                        limit = Math.min(limit, info.get(i).getAmount(stack));
                        found = true;
                        info.remove(j);
                        break;
                    }
                }
                if (!found) {
                    return 0;
                }
            }
        }
        return (info.size() == 0) ? limit : 0;
    }
    
    public boolean isValidRecipe(final IInventory inventory) {
        final ArrayList<InfoStack> info = new ArrayList<InfoStack>(Arrays.asList(this.input));
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack != null) {
                boolean found = false;
                for (int j = 0; j < info.size(); ++j) {
                    if (info.get(j).isInstance(stack)) {
                        found = true;
                        info.remove(j);
                        break;
                    }
                }
                if (!found) {
                    return false;
                }
            }
        }
        return info.size() == 0;
    }
    
    public static int indexOf(final IInventory inventory, final ItemStack stack) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (inventory.func_70301_a(i) == stack) {
                return i;
            }
        }
        return -1;
    }
}
