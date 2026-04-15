// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import com.brandon3055.brandonscore.lib.functions.TriPredicate;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class InventoryUtils
{
    public static boolean hasStack(final ItemStack stack, final IInventory inventory) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack s = inventory.func_70301_a(i);
            if (ItemStack.func_179545_c(stack, s) && stack.func_77952_i() == s.func_77952_i() && s.func_190916_E() >= stack.func_190916_E()) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean consumeStack(final ItemStack stack, final IInventory inventory) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack s = inventory.func_70301_a(i);
            if (!s.func_190926_b()) {
                if (ItemStack.func_179545_c(stack, s) && stack.func_77952_i() == s.func_77952_i() && s.func_190916_E() >= stack.func_190916_E()) {
                    s.func_190918_g(stack.func_190916_E());
                    inventory.func_70296_d();
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void handleHeldStackTransfer(final int slot, final IInventory inventory, final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        if (!inventory.func_70301_a(slot).func_190926_b()) {
            if (player.func_184614_ca().func_190926_b()) {
                player.func_184611_a(EnumHand.MAIN_HAND, inventory.func_70301_a(slot));
            }
            else {
                givePlayerStack(player, inventory.func_70301_a(slot));
            }
            inventory.func_70299_a(slot, ItemStack.field_190927_a);
        }
        else {
            DataUtils.forEach(EnumHand.values(), enumHand -> {
                final ItemStack stack = player.func_184586_b(enumHand);
                if (!stack.func_190926_b() && inventory.func_94041_b(slot, stack) && inventory.func_70301_a(slot).func_190926_b()) {
                    inventory.func_70299_a(slot, stack);
                    player.func_184611_a(enumHand, ItemStack.field_190927_a);
                }
            });
        }
    }
    
    public static void consumeHeldItem(final EntityPlayer player, final ItemStack stack, final EnumHand hand) {
        stack.func_190918_g(1);
        player.func_184611_a(hand, (stack.func_190916_E() > 0) ? stack.func_77946_l() : ItemStack.field_190927_a);
    }
    
    public static void givePlayerStack(final EntityPlayer player, final ItemStack stack) {
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        player.field_71071_by.func_70441_a(stack);
        if (stack.func_190916_E() > 0) {
            dropItemNoDelay(stack, player.field_70170_p, Vector3.fromEntity((Entity)player));
        }
    }
    
    public static void dropItemNoDelay(final ItemStack stack, final World world, final Vector3 dropLocation) {
        final EntityItem item = new EntityItem(world, dropLocation.x, dropLocation.y, dropLocation.z, stack);
        item.field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
        item.field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.20000000298023224;
        item.field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
        world.func_72838_d((Entity)item);
        item.func_174867_a(0);
    }
    
    public static int findMatchingStack(final IItemHandler itemHandler, final TriPredicate<IItemHandler, ItemStack, Integer> predicate) {
        for (int i = 0; i < itemHandler.getSlots(); ++i) {
            if (predicate.test(itemHandler, itemHandler.getStackInSlot(i), i)) {
                return i;
            }
        }
        return -1;
    }
}
