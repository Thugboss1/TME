// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe;

import net.minecraft.inventory.IInventory;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import net.minecraft.item.ItemStack;

public class GridRecipe extends Recipe
{
    public int width;
    public int height;
    
    public GridRecipe(final ItemStack[] output, final int width, final int height, final Object... input) {
        super(output, input);
        this.width = width;
        this.height = height;
    }
    
    public GridRecipe(final ItemStack[] output, final int width, final int height, final InfoStack... input) {
        super(output, input);
        this.width = width;
        this.height = height;
    }
    
    public void consumeRecipe(final IInventory inventory, final int width, final int heigt) {
        this.consumeRecipe(inventory, width, heigt, 1);
    }
    
    public void consumeRecipe(final IInventory inventory, final int width, final int heigt, final int amount) {
        final ItemStack[] inv = this.getObjectInValidOrder(inventory, width, heigt);
        for (int i = 0; i < inv.length; ++i) {
            if (!inv[i].func_190926_b()) {
                final ItemStack stack = inv[i];
                final int index = Recipe.indexOf(inventory, stack);
                if (index != -1 && this.input[i].isInstance(stack)) {
                    stack.func_190918_g(this.input[i].stackSize * amount);
                    if (stack.func_190926_b()) {
                        inventory.func_70299_a(index, ItemStack.field_190927_a);
                    }
                }
            }
        }
    }
    
    public int getNumberofResults(final IInventory inventory, final int InvWidth, final int InvHeigt) {
        final ItemStack[] inv = this.getObjectInValidOrder(inventory, InvWidth, InvHeigt);
        if (this.isValidRecipe(inv)) {
            int number = Integer.MAX_VALUE;
            for (int i = 0; i < this.input.length; ++i) {
                final int uses = inv[i].func_190916_E() / this.input[i].stackSize;
                number = Math.min(uses, number);
            }
            return number;
        }
        return 0;
    }
    
    protected ItemStack[] getObjectInValidOrder(final IInventory inventory, final int InvWidth, final int InvHeigt) {
        if (InvWidth < this.width || InvHeigt < this.height) {
            return null;
        }
        int posX = 0;
        int posY = 0;
        int posX2 = -1;
        int posY2 = -1;
        boolean foundX = false;
        for (int x = 0; x < InvWidth; ++x) {
            for (int y = 0; y < InvHeigt; ++y) {
                if (!inventory.func_70301_a(x + y * InvHeigt).func_190926_b()) {
                    foundX = true;
                    posX2 = x;
                }
            }
            if (!foundX) {
                ++posX;
            }
        }
        boolean foundY = false;
        for (int y = 0; y < InvHeigt; ++y) {
            for (int x2 = 0; x2 < InvWidth; ++x2) {
                if (!inventory.func_70301_a(x2 + y * InvHeigt).func_190926_b()) {
                    foundY = true;
                    posY2 = y;
                }
            }
            if (!foundY) {
                ++posY;
            }
        }
        if (posX2 < 0 || posY2 < 0) {
            return null;
        }
        final int gridWidth = posX2 - posX + 1;
        final int gridHeight = posY2 - posY + 1;
        if (gridWidth != this.width || gridHeight != this.height) {
            return null;
        }
        final ItemStack[] inv = new ItemStack[this.input.length];
        for (int y2 = 0; y2 < this.height; ++y2) {
            for (int x3 = 0; x3 < this.width; ++x3) {
                inv[y2 * this.width + x3] = inventory.func_70301_a(x3 + y2 * InvWidth);
            }
        }
        return inv;
    }
    
    public boolean isValidRecipe(final IInventory inventory, final int InvWidth, final int InvHeigt) {
        final ItemStack[] inv = this.getObjectInValidOrder(inventory, InvWidth, InvHeigt);
        return inv != null && this.isValidRecipe(inv);
    }
    
    protected boolean isStackValid(final ItemStack stack, final InfoStack input) {
        return (stack.func_190926_b() && input == null) || (input != null && input.isInstance(stack));
    }
    
    protected boolean isValidRecipe(final ItemStack[] inv) {
        for (int i = 0; i < this.input.length; ++i) {
            if (!this.isStackValid(inv[i], this.input[i])) {
                return false;
            }
        }
        return true;
    }
}
