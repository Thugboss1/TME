// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.tileentity.TileEntityHopper;
import javax.annotation.Nullable;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;

public class ItemInsertionUtil
{
    public static boolean insertVanilla(final TileEntity exportFromTE, final IInventory exportFrom, final EnumFacing facing) {
        final TileEntity tileEntity = exportFromTE.func_145831_w().func_175625_s(exportFromTE.func_174877_v().func_177972_a(facing));
        if (tileEntity == null) {
            return false;
        }
        if (!tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
            return false;
        }
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            final IItemHandler handler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, f);
            for (int i = 0; i < exportFrom.func_70302_i_(); ++i) {
                final ItemStack stackInSlot = exportFrom.func_70301_a(i);
                if (stackInSlot != null) {
                    final ItemStack insert = stackInSlot.func_77946_l();
                    InterItemStack.setStackSize(insert, 1);
                    final ItemStack newStack = ItemHandlerHelper.insertItem(handler, insert, true);
                    if (newStack == null || InterItemStack.getStackSize(newStack) == 0) {
                        ItemHandlerHelper.insertItem(handler, exportFrom.func_70298_a(i, 1), false);
                        exportFromTE.func_70296_d();
                        return true;
                    }
                }
            }
        }
        return true;
    }
    
    public static boolean transferItemsOutFinal(final TileEntity exportFromTE, final IInventory exportFrom, final EnumFacing facing) {
        if (insertVanilla(exportFromTE, exportFrom, facing)) {
            return true;
        }
        final IInventory iinventory = (exportFromTE.func_145831_w().func_175625_s(exportFromTE.func_174877_v().func_177972_a(facing)) instanceof IInventory) ? exportFromTE.func_145831_w().func_175625_s(exportFromTE.func_174877_v().func_177972_a(facing)) : null;
        if (iinventory == null) {
            return false;
        }
        if (isInventoryFull(iinventory, facing)) {
            return false;
        }
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            for (int i = 0; i < exportFrom.func_70302_i_(); ++i) {
                if (exportFrom.func_70301_a(i) != null) {
                    final ItemStack itemstack = exportFrom.func_70301_a(i).func_77946_l();
                    final ItemStack itemstack2 = putStackInInventoryAllSlots(iinventory, exportFrom.func_70298_a(i, 1), f);
                    if (itemstack2 == null || InterItemStack.getStackSize(itemstack2) == 0) {
                        iinventory.func_70296_d();
                        return true;
                    }
                    exportFrom.func_70299_a(i, itemstack);
                }
            }
        }
        return false;
    }
    
    public static boolean isEmpty(final IInventory inv) {
        for (int i$ = 0; i$ < inv.func_70302_i_(); ++i$) {
            final ItemStack itemstack = inv.func_70301_a(i$);
            if (itemstack != null) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isFull(final IInventory inv) {
        for (int i$ = 0; i$ < inv.func_70302_i_(); ++i$) {
            final ItemStack itemstack = inv.func_70301_a(i$);
            if (itemstack == null || InterItemStack.getStackSize(itemstack) != itemstack.func_77976_d()) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isInventoryFull(final IInventory inv, final EnumFacing facing) {
        if (inv instanceof ISidedInventory) {
            final ISidedInventory i = (ISidedInventory)inv;
            final int[] j = i.func_180463_a(facing);
            for (int itemstack = 0; itemstack < j.length; ++itemstack) {
                final ItemStack itemstack2 = i.func_70301_a(j[itemstack]);
                if (itemstack2 == null || InterItemStack.getStackSize(itemstack2) != itemstack2.func_77976_d()) {
                    return false;
                }
            }
        }
        else {
            for (int var7 = inv.func_70302_i_(), var8 = 0; var8 < var7; ++var8) {
                final ItemStack var9 = inv.func_70301_a(var8);
                if (var9 == null || InterItemStack.getStackSize(var9) != var9.func_77976_d()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static boolean isInventoryEmpty(final IInventory inv, final EnumFacing facing) {
        if (inv instanceof ISidedInventory) {
            final ISidedInventory j = (ISidedInventory)inv;
            final int[] k = j.func_180463_a(facing);
            for (int i = 0; i < k.length; ++i) {
                if (j.func_70301_a(k[i]) != null) {
                    return false;
                }
            }
        }
        else {
            for (int var5 = inv.func_70302_i_(), var6 = 0; var6 < var5; ++var6) {
                if (inv.func_70301_a(var6) != null) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static ItemStack putStackInInventoryAllSlots(final IInventory inv, ItemStack stack, @Nullable final EnumFacing face) {
        if (inv instanceof ISidedInventory && face != null) {
            final ISidedInventory var6 = (ISidedInventory)inv;
            final int[] var7 = var6.func_180463_a(face);
            for (int k = 0; k < var7.length && stack != null && InterItemStack.getStackSize(stack) > 0; stack = insertStack(inv, stack, var7[k], face), ++k) {}
        }
        else {
            for (int i = inv.func_70302_i_(), j = 0; j < i && stack != null && InterItemStack.getStackSize(stack) > 0; stack = insertStack(inv, stack, j, face), ++j) {}
        }
        if (stack != null && InterItemStack.getStackSize(stack) == 0) {
            stack = null;
        }
        return stack;
    }
    
    public static ItemStack insertStack(final IInventory inv, ItemStack stack, final int slot, final EnumFacing face) {
        final ItemStack itemstack = inv.func_70301_a(slot);
        if (canInsertItemInSlot(inv, stack, slot, face)) {
            boolean flag = false;
            if (itemstack == null) {
                final int tileentityhopper = Math.min(stack.func_77976_d(), inv.func_70297_j_());
                if (tileentityhopper >= InterItemStack.getStackSize(stack)) {
                    inv.func_70299_a(slot, stack);
                    stack = null;
                }
                else {
                    inv.func_70299_a(slot, stack.func_77979_a(tileentityhopper));
                }
                flag = true;
            }
            else if (canCombine(itemstack, stack)) {
                final int tileentityhopper = Math.min(stack.func_77976_d(), inv.func_70297_j_());
                if (tileentityhopper > InterItemStack.getStackSize(itemstack)) {
                    final int i = tileentityhopper - InterItemStack.getStackSize(itemstack);
                    final int j = Math.min(InterItemStack.getStackSize(stack), i);
                    InterItemStack.setStackSize(stack, InterItemStack.getStackSize(stack) - j);
                    InterItemStack.setStackSize(itemstack, InterItemStack.getStackSize(itemstack) + j);
                    flag = (j > 0);
                }
            }
            if (flag) {
                if (inv instanceof TileEntityHopper) {
                    final TileEntityHopper tileentityhopper2 = (TileEntityHopper)inv;
                    if (tileentityhopper2.func_174914_o()) {
                        tileentityhopper2.func_145896_c(8);
                    }
                    inv.func_70296_d();
                }
                inv.func_70296_d();
            }
        }
        return stack;
    }
    
    public static boolean canCombine(final ItemStack stack, final ItemStack with) {
        return stack.func_77973_b() == with.func_77973_b() && stack.func_77960_j() == with.func_77960_j() && InterItemStack.getStackSize(stack) <= stack.func_77976_d() && ItemStack.func_77970_a(stack, with);
    }
    
    public static boolean canInsertItemInSlot(final IInventory inv, final ItemStack side, final int slot, final EnumFacing face) {
        return inv.func_94041_b(slot, side) && (!(inv instanceof ISidedInventory) || ((ISidedInventory)inv).func_180462_a(slot, side, face));
    }
}
