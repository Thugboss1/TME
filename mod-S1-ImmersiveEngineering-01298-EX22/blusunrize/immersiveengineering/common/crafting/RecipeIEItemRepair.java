// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.RecipeRepairItem;

public class RecipeIEItemRepair extends RecipeRepairItem
{
    private Ingredient tool;
    
    public RecipeIEItemRepair(final Ingredient tool) {
        this.tool = tool;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        return this.getRelevantStacks(inv) != null;
    }
    
    @Nonnull
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final int[] relevant = this.getRelevantStacks(inv);
        if (relevant == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack first = inv.func_70301_a(relevant[0]);
        final ItemStack second = inv.func_70301_a(relevant[1]);
        final IEItemInterfaces.IItemDamageableIE firstDamage = (IEItemInterfaces.IItemDamageableIE)first.func_77973_b();
        final IEItemInterfaces.IItemDamageableIE secondDamage = (IEItemInterfaces.IItemDamageableIE)second.func_77973_b();
        final int j = firstDamage.getMaxDamageIE(first) - firstDamage.getItemDamageIE(first);
        final int k = firstDamage.getMaxDamageIE(first) - secondDamage.getItemDamageIE(second);
        final int l = j + k + firstDamage.getMaxDamageIE(first) * 5 / 100;
        int i1 = firstDamage.getMaxDamageIE(first) - l;
        if (i1 < 0) {
            i1 = 0;
        }
        final ItemStack ret = new ItemStack(first.func_77973_b(), 1, first.func_77960_j());
        ItemNBTHelper.setInt(ret, "Damage", i1);
        return ret;
    }
    
    @Nonnull
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)super.func_179532_b(inv);
        final int[] relevantStacks = this.getRelevantStacks(inv);
        if (relevantStacks != null) {
            ret.set(relevantStacks[0], (Object)ItemStack.field_190927_a);
            ret.set(relevantStacks[1], (Object)ItemStack.field_190927_a);
        }
        return ret;
    }
    
    private int[] getRelevantStacks(final InventoryCrafting inv) {
        final int[] ret = new int[2];
        int indexInRet = 0;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack curr = inv.func_70301_a(i);
            if (this.tool.apply(curr) && curr.func_77973_b() instanceof IEItemInterfaces.IItemDamageableIE) {
                if (indexInRet > 1) {
                    return null;
                }
                ret[indexInRet] = i;
                ++indexInRet;
            }
            else if (!curr.func_190926_b()) {
                return null;
            }
        }
        return (int[])((indexInRet == 2) ? ret : null);
    }
}
