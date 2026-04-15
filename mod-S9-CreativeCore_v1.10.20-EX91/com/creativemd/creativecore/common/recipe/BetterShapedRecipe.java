// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BetterShapedRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe, IRecipeInfo
{
    public InfoStack[] info;
    public ItemStack output;
    public int width;
    public int height;
    
    public BetterShapedRecipe(final int width, final InfoStack[] info, final ItemStack output) {
        this.info = info;
        this.output = output;
        this.width = width;
        this.height = this.info.length / this.width;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        for (int x = 0; x <= 3 - this.width; ++x) {
            for (int y = 0; y <= 3 - this.height; ++y) {
                if (this.checkMatch(inv, x, y, false)) {
                    return true;
                }
                if (this.checkMatch(inv, x, y, true)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean checkMatch(final InventoryCrafting inv, final int startX, final int startY, final boolean mirror) {
        for (int x = 0; x < 3; ++x) {
            for (int y = 0; y < 3; ++y) {
                final int subX = x - startX;
                final int subY = y - startY;
                InfoStack target = null;
                if (subX >= 0 && subY >= 0 && subX < this.width && subY < this.height) {
                    if (mirror) {
                        target = this.info[this.width - subX - 1 + subY * this.width];
                    }
                    else {
                        target = this.info[subX + subY * this.width];
                    }
                }
                final ItemStack slot = inv.func_70463_b(x, y);
                if (target == null && !slot.func_190926_b()) {
                    return false;
                }
                if (target != null && slot.func_190926_b()) {
                    return false;
                }
                if (target != null && !slot.func_190926_b() && !target.isInstanceIgnoreSize(slot)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        return this.output.func_77946_l();
    }
    
    public ItemStack func_77571_b() {
        return this.output.func_77946_l();
    }
    
    public ItemStack[] getInput() {
        final ItemStack[] stacks = new ItemStack[this.info.length];
        for (int i = 0; i < stacks.length; ++i) {
            if (this.info[i] != null) {
                stacks[i] = this.info[i].getItemStack();
            }
        }
        return stacks;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> nonnulllist = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < nonnulllist.size(); ++i) {
            final ItemStack itemstack = inv.func_70301_a(i);
            nonnulllist.set(i, (Object)ForgeHooks.getContainerItem(itemstack));
        }
        return nonnulllist;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= this.width && height >= this.height;
    }
}
