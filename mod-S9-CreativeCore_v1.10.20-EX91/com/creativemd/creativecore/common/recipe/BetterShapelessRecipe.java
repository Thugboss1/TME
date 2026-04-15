// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import java.util.ArrayList;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BetterShapelessRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe, IRecipeInfo
{
    public ArrayList<InfoStack> info;
    public ItemStack output;
    public int width;
    
    public BetterShapelessRecipe(final ArrayList<InfoStack> info, final ItemStack output) {
        this.info = info;
        this.output = output;
        this.width = Math.min(info.size(), 3);
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        final ArrayList<InfoStack> list = new ArrayList<InfoStack>(this.info);
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final ItemStack itemstack = inv.func_70463_b(j, i);
                if (!itemstack.func_190926_b()) {
                    boolean flag = false;
                    for (final InfoStack stackInfo : list) {
                        if (stackInfo.isInstanceIgnoreSize(itemstack)) {
                            flag = true;
                            list.remove(stackInfo);
                            break;
                        }
                    }
                    if (!flag) {
                        return false;
                    }
                }
            }
        }
        return list.isEmpty();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        return this.output.func_77946_l();
    }
    
    public ItemStack func_77571_b() {
        return this.output.func_77946_l();
    }
    
    public ItemStack[] getInput() {
        final ItemStack[] stacks = new ItemStack[this.info.size()];
        for (int i = 0; i < stacks.length; ++i) {
            if (this.info.get(i) != null) {
                stacks[i] = this.info.get(i).getItemStack();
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
        return width * height >= this.info.size();
    }
}
