// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraft.item.Item;
import java.util.Collections;
import java.util.Comparator;
import java.util.Collection;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IInventory;

public class InventoryUtils
{
    public static NBTTagCompound saveInventoryBasic(final IInventory basic) {
        final ItemStack[] stacks = new ItemStack[basic.func_70302_i_()];
        for (int i = 0; i < stacks.length; ++i) {
            stacks[i] = basic.func_70301_a(i);
        }
        return saveInventory(stacks);
    }
    
    public static NBTTagCompound saveInventory(final ItemStack[] inventory) {
        final NBTTagCompound nbtInv = new NBTTagCompound();
        for (int i = 0; i < inventory.length; ++i) {
            if (!inventory[i].func_190926_b()) {
                final NBTTagCompound newNBT = new NBTTagCompound();
                inventory[i].func_77955_b(newNBT);
                nbtInv.func_74782_a("slot" + i, (NBTBase)newNBT);
            }
        }
        nbtInv.func_74768_a("size", inventory.length);
        return nbtInv;
    }
    
    public static ItemStack[] loadInventory(final NBTTagCompound nbt) {
        final ItemStack[] inventory = new ItemStack[nbt.func_74762_e("size")];
        for (int i = 0; i < inventory.length; ++i) {
            if (nbt.func_74764_b("slot" + i)) {
                inventory[i] = new ItemStack(nbt.func_74775_l("slot" + i));
            }
            else {
                inventory[i] = ItemStack.field_190927_a;
            }
        }
        return inventory;
    }
    
    public static InventoryBasic loadInventoryBasic(final NBTTagCompound nbt) {
        return loadInventoryBasic(nbt, nbt.func_74762_e("size"));
    }
    
    public static InventoryBasic loadInventoryBasic(final NBTTagCompound nbt, final int length) {
        final InventoryBasic basic = new InventoryBasic("basic", false, length);
        if (nbt != null) {
            final ItemStack[] stacks = loadInventory(nbt);
            for (int i = 0; i < stacks.length; ++i) {
                if (length > i) {
                    basic.func_70299_a(i, stacks[i]);
                }
            }
        }
        return basic;
    }
    
    public static List<ItemStack> asList(final IInventory inventory) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b()) {
                stacks.add(stack);
            }
        }
        return stacks;
    }
    
    public static List<ItemStack> copy(final IInventory inventory) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b()) {
                stacks.add(stack.func_77946_l());
            }
        }
        return stacks;
    }
    
    public static boolean isItemStackEqual(final ItemStack stackA, final ItemStack stackB) {
        return (stackA.func_190926_b() && stackB.func_190926_b()) || (!stackA.func_190926_b() && !stackB.func_190926_b() && stackA.func_77973_b() == stackB.func_77973_b() && stackA.func_77969_a(stackB) && (stackA.func_77942_o() || !stackB.func_77942_o()) && (!stackA.func_77942_o() || stackA.func_77978_p().equals((Object)stackB.func_77978_p())) && stackA.areCapsCompatible(stackB));
    }
    
    public static boolean consumeItemStack(final IInventory inventory, final ItemStack stack) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (isItemStackEqual(inventory.func_70301_a(i), stack)) {
                final int amount = Math.min(stack.func_190916_E(), inventory.func_70301_a(i).func_190916_E());
                if (amount > 0) {
                    inventory.func_70301_a(i).func_190918_g(amount);
                    stack.func_190918_g(amount);
                }
                if (stack.func_190926_b()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean consumeItemStack(final List<ItemStack> inventory, final ItemStack stack) {
        final Iterator iterator = inventory.iterator();
        while (iterator.hasNext()) {
            final ItemStack invStack = iterator.next();
            if (isItemStackEqual(invStack, stack)) {
                final int amount = Math.min(stack.func_190916_E(), invStack.func_190916_E());
                if (amount > 0) {
                    invStack.func_190918_g(amount);
                    stack.func_190918_g(amount);
                }
                if (invStack.func_190926_b()) {
                    iterator.remove();
                }
                if (stack.func_190926_b()) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    public static boolean addItemStackToInventory(final ItemStack[] inventory, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return true;
        }
        for (int i = 0; i < inventory.length; ++i) {
            if (isItemStackEqual(inventory[i], stack)) {
                final int amount = Math.min(stack.func_77976_d() - inventory[i].func_190916_E(), stack.func_190916_E());
                if (amount > 0) {
                    final ItemStack newStack = stack.func_77946_l();
                    newStack.func_190920_e(inventory[i].func_190916_E() + amount);
                    inventory[i] = newStack;
                    stack.func_190918_g(amount);
                    if (stack.func_190926_b()) {
                        return true;
                    }
                }
            }
        }
        for (int i = 0; i < inventory.length; ++i) {
            if (inventory[i] == null || inventory[i].func_190926_b()) {
                inventory[i] = stack;
                return true;
            }
        }
        return false;
    }
    
    public static boolean addItemStackToInventory(final IInventory inventory, final ItemStack stack) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (isItemStackEqual(inventory.func_70301_a(i), stack)) {
                final int amount = Math.min(stack.func_77976_d() - inventory.func_70301_a(i).func_190916_E(), stack.func_190916_E());
                if (amount > 0) {
                    final ItemStack newStack = stack.func_77946_l();
                    newStack.func_190920_e(inventory.func_70301_a(i).func_190916_E() + amount);
                    inventory.func_70299_a(i, newStack);
                    stack.func_190918_g(amount);
                    if (stack.func_190926_b()) {
                        return true;
                    }
                }
            }
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (inventory.func_70301_a(i).func_190926_b()) {
                inventory.func_70299_a(i, stack);
                return true;
            }
        }
        return false;
    }
    
    public static int getAmount(final IInventory inventory, final ItemStack stack) {
        int amount = 0;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (isItemStackEqual(inventory.func_70301_a(i), stack)) {
                amount += inventory.func_70301_a(i).func_190916_E();
            }
        }
        return amount;
    }
    
    public static void cleanInventory(final IInventory inventory) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack != null && stack.func_190926_b()) {
                inventory.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    public static int consumeInfoStack(final InfoStack info, final IInventory inventory) {
        return consumeInfoStack(info, inventory, null);
    }
    
    public static int consumeInfoStack(final InfoStack info, final IInventory inventory, final ArrayList<ItemStack> consumed) {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        int stackSize = info.stackSize;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b() && info.isInstanceIgnoreSize(stack)) {
                final int used = Math.min(stackSize, stack.func_190916_E());
                stack.func_190918_g(used);
                stackSize -= used;
                final ItemStack stackCopy = stack.func_77946_l();
                stackCopy.func_190920_e(used);
                stacks.add(stackCopy);
                if (stackSize <= 0) {
                    break;
                }
            }
        }
        if (consumed != null) {
            consumed.addAll(stacks);
        }
        return stackSize;
    }
    
    public static void sortInventory(final IInventory inventory, final boolean alphabetical) {
        final List<ItemStack> sorting = new ArrayList<ItemStack>();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b()) {
                sorting.add(stack);
            }
        }
        if (alphabetical) {
            Collections.sort(sorting, new Comparator<ItemStack>() {
                @Override
                public int compare(final ItemStack arg0, final ItemStack arg1) {
                    return arg0.func_82833_r().compareToIgnoreCase(arg1.func_82833_r());
                }
            });
        }
        else {
            Collections.sort(sorting, new Comparator<ItemStack>() {
                @Override
                public int compare(final ItemStack arg0, final ItemStack arg1) {
                    final int id0 = Item.func_150891_b(arg0.func_77973_b());
                    final int id2 = Item.func_150891_b(arg1.func_77973_b());
                    if (id0 < id2) {
                        return -1;
                    }
                    if (id0 > id2) {
                        return 1;
                    }
                    if (arg0.func_77960_j() < arg1.func_77960_j()) {
                        return -1;
                    }
                    if (arg0.func_77960_j() > arg1.func_77960_j()) {
                        return 1;
                    }
                    return arg0.func_82833_r().compareToIgnoreCase(arg1.func_82833_r());
                }
            });
        }
        final int maxStackSize = inventory.func_70297_j_();
        for (int j = 0; j < sorting.size() - 1; ++j) {
            final ItemStack stack2 = sorting.get(j);
            final ItemStack stack3 = sorting.get(j + 1);
            if (isItemStackEqual(stack2, stack3)) {
                final int maxStack = Math.min(maxStackSize, stack2.func_77976_d());
                final int use = Math.min(maxStack - stack2.func_190916_E(), stack3.func_190916_E());
                if (use > 0) {
                    stack2.func_190917_f(use);
                    stack3.func_190918_g(use);
                    if (stack3.func_190926_b()) {
                        sorting.remove(j + 1);
                    }
                    --j;
                }
            }
        }
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            inventory.func_70299_a(j, (j < sorting.size()) ? sorting.get(j) : ItemStack.field_190927_a);
        }
    }
}
