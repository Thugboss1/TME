// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class ItemStackUtil
{
    @Nonnull
    public static ItemStack decrIInventoryStackSize(final IInventory inv, final int slot, final int amt) {
        ItemStack stack = inv.func_70301_a(slot);
        if (!stack.func_190926_b()) {
            if (stack.func_190916_E() <= amt) {
                inv.func_70299_a(slot, ItemStack.field_190927_a);
            }
            else {
                stack = stack.func_77979_a(amt);
                if (stack.func_190926_b()) {
                    inv.func_70299_a(slot, ItemStack.field_190927_a);
                }
            }
            return stack;
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean doesStackContain(@Nonnull final ItemStack stackA, @Nonnull final ItemStack stackB) {
        return stackB.func_190926_b() || (!stackA.func_190926_b() && areStacksEqualIgnoreAmount(stackA, stackB) && stackA.func_190916_E() >= stackB.func_190916_E());
    }
    
    public static boolean areStacksEqualIgnoreAmount(@Nonnull final ItemStack stackA, @Nonnull final ItemStack stackB) {
        return (stackA.func_190926_b() && stackB.func_190926_b()) || (!stackA.func_190926_b() && !stackB.func_190926_b() && stackA.func_77973_b() == stackB.func_77973_b() && stackA.func_77952_i() == stackB.func_77952_i() && ItemStack.func_77970_a(stackA, stackB));
    }
}
