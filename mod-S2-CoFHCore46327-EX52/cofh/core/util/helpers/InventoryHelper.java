// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import cofh.core.gui.slot.SlotFalseCopy;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;

public class InventoryHelper
{
    private InventoryHelper() {
    }
    
    public static boolean addItemStackToInventory(final ItemStack[] inventory, ItemStack stack, final int startIndex, final int endIndex) {
        if (stack.func_190926_b()) {
            return true;
        }
        int openSlot = -1;
        for (int i = startIndex; i <= endIndex; ++i) {
            if (ItemHelper.itemsEqualForCrafting(stack, inventory[i]) && inventory[i].func_77976_d() > inventory[i].func_190916_E()) {
                final int hold = inventory[i].func_77976_d() - inventory[i].func_190916_E();
                if (hold >= stack.func_190916_E()) {
                    inventory[i].func_190917_f(stack.func_190916_E());
                    stack = ItemStack.field_190927_a;
                    return true;
                }
                stack.func_190918_g(hold);
                inventory[i].func_190917_f(hold);
            }
            else if (inventory[i].func_190926_b() && openSlot == -1) {
                openSlot = i;
            }
        }
        if (openSlot > -1) {
            inventory[openSlot] = stack;
            return true;
        }
        return false;
    }
    
    public static boolean addItemStackToInventory(final ItemStack[] inventory, final ItemStack stack, final int startIndex) {
        return addItemStackToInventory(inventory, stack, startIndex, inventory.length - 1);
    }
    
    public static boolean addItemStackToInventory(final ItemStack[] inventory, final ItemStack stack) {
        return addItemStackToInventory(inventory, stack, 0);
    }
    
    public static ItemStack insertStackIntoInventory(final IItemHandler handler, final ItemStack stack, final boolean simulate) {
        return insertStackIntoInventory(handler, stack, simulate, false);
    }
    
    public static ItemStack insertStackIntoInventory(final IItemHandler handler, final ItemStack stack, final boolean simulate, final boolean forceEmptySlot) {
        return forceEmptySlot ? ItemHandlerHelper.insertItem(handler, stack, simulate) : ItemHandlerHelper.insertItemStacked(handler, stack, simulate);
    }
    
    public static boolean mergeItemStack(final List<Slot> slots, final ItemStack stack, final int start, final int length, final boolean reverse) {
        return mergeItemStack(slots, stack, start, length, reverse, true);
    }
    
    public static boolean mergeItemStack(final List<Slot> slots, final ItemStack stack, final int start, final int length, final boolean r, final boolean limit) {
        boolean successful = false;
        int i = r ? (length - 1) : start;
        final int iterOrder = r ? -1 : 1;
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0 && ((!r && i < length) || (r && i >= start))) {
                final Slot slot = slots.get(i);
                if (slot instanceof SlotFalseCopy) {
                    i += iterOrder;
                }
                else {
                    final ItemStack existingStack = slot.func_75211_c();
                    if (!existingStack.func_190926_b()) {
                        final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                        final int rmv = Math.min(maxStack, stack.func_190916_E());
                        if (slot.func_75214_a(ItemHelper.cloneStack(stack, rmv)) && existingStack.func_77973_b().equals(stack.func_77973_b()) && (!stack.func_77981_g() || stack.func_77952_i() == existingStack.func_77952_i()) && ItemStack.func_77970_a(stack, existingStack)) {
                            final int existingSize = existingStack.func_190916_E() + stack.func_190916_E();
                            if (existingSize <= maxStack) {
                                stack.func_190920_e(0);
                                existingStack.func_190920_e(existingSize);
                                slot.func_75215_d(existingStack);
                                successful = true;
                            }
                            else if (existingStack.func_190916_E() < maxStack) {
                                stack.func_190918_g(maxStack - existingStack.func_190916_E());
                                existingStack.func_190920_e(maxStack);
                                slot.func_75215_d(existingStack);
                                successful = true;
                            }
                        }
                    }
                    i += iterOrder;
                }
            }
        }
        if (stack.func_190916_E() > 0) {
            for (i = (r ? (length - 1) : start); stack.func_190916_E() > 0 && ((!r && i < length) || (r && i >= start)); i += iterOrder) {
                final Slot slot = slots.get(i);
                if (!(slot instanceof SlotFalseCopy)) {
                    ItemStack existingStack = slot.func_75211_c();
                    if (existingStack.func_190926_b()) {
                        final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                        final int rmv = Math.min(maxStack, stack.func_190916_E());
                        if (slot.func_75214_a(ItemHelper.cloneStack(stack, rmv))) {
                            existingStack = stack.func_77979_a(rmv);
                            slot.func_75215_d(existingStack);
                            successful = true;
                        }
                    }
                }
            }
        }
        return successful;
    }
    
    public static boolean isAccessibleInput(final TileEntity tile, final EnumFacing side) {
        return hasItemHandlerCap(tile, side.func_176734_d()) && getItemHandlerCap(tile, side.func_176734_d()).getSlots() > 0;
    }
    
    public static boolean isAccessibleOutput(final TileEntity tile, final EnumFacing side) {
        return hasItemHandlerCap(tile, side.func_176734_d()) && getItemHandlerCap(tile, side.func_176734_d()).getSlots() > 0;
    }
    
    public static ItemStack addToInventory(final TileEntity tile, final EnumFacing side, ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (hasItemHandlerCap(tile, side.func_176734_d())) {
            stack = insertStackIntoInventory(getItemHandlerCap(tile, side.func_176734_d()), stack, false);
        }
        return stack;
    }
    
    public static boolean hasItemHandlerCap(final TileEntity tileEntity, final EnumFacing face) {
        return tileEntity != null && (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face) || tileEntity instanceof ISidedInventory || tileEntity instanceof IInventory);
    }
    
    public static IItemHandler getItemHandlerCap(final TileEntity tileEntity, final EnumFacing face) {
        if (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face)) {
            return (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, face);
        }
        if (tileEntity instanceof ISidedInventory && face != null) {
            return (IItemHandler)new SidedInvWrapper((ISidedInventory)tileEntity, face);
        }
        if (tileEntity instanceof IInventory) {
            return (IItemHandler)new InvWrapper((IInventory)tileEntity);
        }
        return EmptyHandler.INSTANCE;
    }
    
    public static boolean isEmpty(final ItemStack[] inventory) {
        for (final ItemStack stack : inventory) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
}
