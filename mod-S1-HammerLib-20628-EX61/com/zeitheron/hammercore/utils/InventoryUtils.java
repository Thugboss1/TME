// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class InventoryUtils
{
    @Deprecated
    public static ItemStack cycleItemStack(final Object input) {
        return ItemStackUtil.cycleItemStack(input);
    }
    
    public static int takeItemsMax(final ItemStack stack, final int maxTake, final IInventory inv) {
        int remaining = maxTake;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            if (equals(stack, inv.func_70301_a(i), false)) {
                while (remaining > 0 && InterItemStack.getStackSize(inv.func_70301_a(i)) > 0) {
                    --remaining;
                    final ItemStack j = inv.func_70301_a(i);
                    InterItemStack.setStackSize(j, InterItemStack.getStackSize(j) - 1);
                }
                if (InterItemStack.getStackSize(inv.func_70301_a(i)) < 1) {
                    inv.func_70299_a(i, InterItemStack.NULL_STACK);
                }
                if (remaining < 1) {
                    return maxTake;
                }
            }
        }
        return maxTake - remaining;
    }
    
    public static boolean isInRange(final World world, final BlockPos pos, final Block block, final int rad) {
        if (block == null) {
            return true;
        }
        for (int x = -rad; x <= rad; ++x) {
            for (int y = -rad; y <= rad; ++y) {
                for (int z = -rad; z <= rad; ++z) {
                    if (world.func_180495_p(pos.func_177982_a(x, y, z)).func_177230_c() == block) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static boolean containsAll(final EntityPlayer player, final ItemStack... stacks) {
        for (final ItemStack stack : stacks) {
            if (getTotalItemCount(player, stack) < InterItemStack.getStackSize(stack)) {
                return false;
            }
        }
        return true;
    }
    
    public static int getTotalItemCount(final EntityPlayer player, final ItemStack stack) {
        if (stack == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack2 = player.field_71071_by.func_70301_a(i);
            if (stack2 != null && equals(stack, stack2, false)) {
                total += InterItemStack.getStackSize(stack2);
            }
        }
        return total;
    }
    
    public static boolean equals(final ItemStack a, final ItemStack b, final boolean ignoreNBT) {
        if (InterItemStack.isStackNull(a) && InterItemStack.isStackNull(b)) {
            return true;
        }
        if (InterItemStack.isStackNull(a) || InterItemStack.isStackNull(b)) {
            return false;
        }
        boolean nbt = false;
        nbt = ((a.func_77978_p() == null && b.func_77978_p() == null) || (a.func_77978_p() != null && b.func_77978_p() != null && a.func_77978_p().equals((Object)b.func_77978_p())));
        return a.func_77973_b() == b.func_77973_b() && a.func_77952_i() == b.func_77952_i() && (ignoreNBT || nbt);
    }
}
