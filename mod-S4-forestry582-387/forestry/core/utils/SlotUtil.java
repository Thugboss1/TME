// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import forestry.core.gui.slots.SlotCrafter;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import forestry.core.gui.slots.SlotForestry;

public abstract class SlotUtil
{
    private static final int playerInventorySize = 36;
    private static final int playerHotbarSize = 9;
    
    public static boolean isSlotInRange(final int slotIndex, final int start, final int count) {
        return slotIndex >= start && slotIndex < start + count;
    }
    
    public static ItemStack slotClickPhantom(final SlotForestry slot, final int mouseButton, final ClickType clickTypeIn, final EntityPlayer player) {
        ItemStack stack = ItemStack.field_190927_a;
        final ItemStack stackSlot = slot.func_75211_c();
        if (!stackSlot.func_190926_b()) {
            stack = stackSlot.func_77946_l();
        }
        if (mouseButton == 2) {
            fillPhantomSlot(slot, ItemStack.field_190927_a, mouseButton);
        }
        else if (mouseButton == 0 || mouseButton == 1) {
            final InventoryPlayer playerInv = player.field_71071_by;
            final ItemStack stackHeld = playerInv.func_70445_o();
            if (stackSlot.func_190926_b()) {
                if (!stackHeld.func_190926_b() && slot.func_75214_a(stackHeld)) {
                    fillPhantomSlot(slot, stackHeld, mouseButton);
                }
            }
            else if (stackHeld.func_190926_b()) {
                adjustPhantomSlot(slot, mouseButton, clickTypeIn);
            }
            else if (slot.func_75214_a(stackHeld)) {
                if (ItemStackUtil.isIdenticalItem(stackSlot, stackHeld)) {
                    adjustPhantomSlot(slot, mouseButton, clickTypeIn);
                }
                else {
                    fillPhantomSlot(slot, stackHeld, mouseButton);
                }
            }
        }
        else if (mouseButton == 5) {
            final InventoryPlayer playerInv = player.field_71071_by;
            final ItemStack stackHeld = playerInv.func_70445_o();
            if (!slot.func_75216_d()) {
                fillPhantomSlot(slot, stackHeld, mouseButton);
            }
        }
        return stack;
    }
    
    public static ItemStack transferStackInSlot(final List<Slot> inventorySlots, final EntityPlayer player, final int slotIndex) {
        final Slot slot = inventorySlots.get(slotIndex);
        if (slot == null || !slot.func_75216_d()) {
            return ItemStack.field_190927_a;
        }
        final boolean fromCraftingSlot = slot instanceof SlotCrafting || slot instanceof SlotCrafter;
        final int numSlots = inventorySlots.size();
        final ItemStack stackInSlot = slot.func_75211_c();
        final ItemStack originalStack = stackInSlot.func_77946_l();
        if (!shiftItemStack(inventorySlots, stackInSlot, slotIndex, numSlots, fromCraftingSlot)) {
            return ItemStack.field_190927_a;
        }
        slot.func_75220_a(stackInSlot, originalStack);
        if (stackInSlot.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        }
        else {
            slot.func_75218_e();
        }
        if (stackInSlot.func_190916_E() == originalStack.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        slot.func_190901_a(player, stackInSlot);
        return originalStack;
    }
    
    private static boolean shiftItemStack(final List<Slot> inventorySlots, final ItemStack stackInSlot, final int slotIndex, final int numSlots, final boolean fromCraftingSlot) {
        if (!isInPlayerInventory(slotIndex)) {
            return (fromCraftingSlot && shiftToMachineInventory(inventorySlots, stackInSlot, numSlots)) || shiftToPlayerInventory(inventorySlots, stackInSlot);
        }
        if (shiftToMachineInventory(inventorySlots, stackInSlot, numSlots)) {
            return true;
        }
        if (isInPlayerHotbar(slotIndex)) {
            return shiftToPlayerInventoryNoHotbar(inventorySlots, stackInSlot);
        }
        return shiftToHotbar(inventorySlots, stackInSlot);
    }
    
    private static void adjustPhantomSlot(final SlotForestry slot, final int mouseButton, final ClickType clickTypeIn) {
        if (!slot.canAdjustPhantom()) {
            return;
        }
        final ItemStack stackSlot = slot.func_75211_c();
        int stackSize;
        if (clickTypeIn == ClickType.QUICK_MOVE) {
            stackSize = ((mouseButton == 0) ? ((stackSlot.func_190916_E() + 1) / 2) : (stackSlot.func_190916_E() * 2));
        }
        else {
            stackSize = ((mouseButton == 0) ? (stackSlot.func_190916_E() - 1) : (stackSlot.func_190916_E() + 1));
        }
        if (stackSize > slot.func_75219_a()) {
            stackSize = slot.func_75219_a();
        }
        stackSlot.func_190920_e(stackSize);
        slot.func_75215_d(stackSlot);
    }
    
    private static void fillPhantomSlot(final SlotForestry slot, final ItemStack stackHeld, final int mouseButton) {
        if (!slot.canAdjustPhantom()) {
            return;
        }
        if (stackHeld.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
            return;
        }
        int stackSize = (mouseButton == 0) ? stackHeld.func_190916_E() : 1;
        if (stackSize > slot.func_75219_a()) {
            stackSize = slot.func_75219_a();
        }
        final ItemStack phantomStack = stackHeld.func_77946_l();
        phantomStack.func_190920_e(stackSize);
        slot.func_75215_d(phantomStack);
    }
    
    private static boolean shiftItemStackToRange(final List<Slot> inventorySlots, final ItemStack stackToShift, final int start, final int count) {
        boolean changed = shiftItemStackToRangeMerge(inventorySlots, stackToShift, start, count);
        changed |= shiftItemStackToRangeOpenSlots(inventorySlots, stackToShift, start, count);
        return changed;
    }
    
    private static boolean shiftItemStackToRangeMerge(final List<Slot> inventorySlots, final ItemStack stackToShift, final int start, final int count) {
        if (!stackToShift.func_77985_e() || stackToShift.func_190926_b()) {
            return false;
        }
        boolean changed = false;
        for (int slotIndex = start; !stackToShift.func_190926_b() && slotIndex < start + count; ++slotIndex) {
            final Slot slot = inventorySlots.get(slotIndex);
            final ItemStack stackInSlot = slot.func_75211_c();
            if (!stackInSlot.func_190926_b() && ItemStackUtil.isIdenticalItem(stackInSlot, stackToShift)) {
                final int resultingStackSize = stackInSlot.func_190916_E() + stackToShift.func_190916_E();
                final int max = Math.min(stackToShift.func_77976_d(), slot.func_75219_a());
                if (resultingStackSize <= max) {
                    stackToShift.func_190920_e(0);
                    stackInSlot.func_190920_e(resultingStackSize);
                    slot.func_75218_e();
                    changed = true;
                }
                else if (stackInSlot.func_190916_E() < max) {
                    stackToShift.func_190918_g(max - stackInSlot.func_190916_E());
                    stackInSlot.func_190920_e(max);
                    slot.func_75218_e();
                    changed = true;
                }
            }
        }
        return changed;
    }
    
    private static boolean shiftItemStackToRangeOpenSlots(final List<Slot> inventorySlots, final ItemStack stackToShift, final int start, final int count) {
        if (stackToShift.func_190926_b()) {
            return false;
        }
        boolean changed = false;
        for (int slotIndex = start; !stackToShift.func_190926_b() && slotIndex < start + count; ++slotIndex) {
            final Slot slot = inventorySlots.get(slotIndex);
            ItemStack stackInSlot = slot.func_75211_c();
            if (stackInSlot.func_190926_b()) {
                final int max = Math.min(stackToShift.func_77976_d(), slot.func_75219_a());
                stackInSlot = stackToShift.func_77946_l();
                stackInSlot.func_190920_e(Math.min(stackToShift.func_190916_E(), max));
                stackToShift.func_190918_g(stackInSlot.func_190916_E());
                slot.func_75215_d(stackInSlot);
                slot.func_75218_e();
                changed = true;
            }
        }
        return changed;
    }
    
    private static boolean isInPlayerInventory(final int slotIndex) {
        return slotIndex < 36;
    }
    
    private static boolean isInPlayerHotbar(final int slotIndex) {
        return isSlotInRange(slotIndex, 27, 36);
    }
    
    private static boolean shiftToPlayerInventory(final List<Slot> inventorySlots, final ItemStack stackInSlot) {
        final int playerHotbarStart = 27;
        boolean shifted = shiftItemStackToRangeMerge(inventorySlots, stackInSlot, playerHotbarStart, 9);
        shifted |= shiftItemStackToRangeMerge(inventorySlots, stackInSlot, 0, playerHotbarStart);
        shifted |= shiftItemStackToRangeOpenSlots(inventorySlots, stackInSlot, playerHotbarStart, 9);
        shifted |= shiftItemStackToRangeOpenSlots(inventorySlots, stackInSlot, 0, playerHotbarStart);
        return shifted;
    }
    
    private static boolean shiftToPlayerInventoryNoHotbar(final List<Slot> inventorySlots, final ItemStack stackInSlot) {
        final int playerHotbarStart = 27;
        return shiftItemStackToRange(inventorySlots, stackInSlot, 0, playerHotbarStart);
    }
    
    private static boolean shiftToHotbar(final List<Slot> inventorySlots, final ItemStack stackInSlot) {
        final int playerHotbarStart = 27;
        return shiftItemStackToRange(inventorySlots, stackInSlot, playerHotbarStart, 9);
    }
    
    private static boolean shiftToMachineInventory(final List<Slot> inventorySlots, final ItemStack stackToShift, final int numSlots) {
        boolean success = false;
        if (stackToShift.func_77985_e()) {
            success = shiftToMachineInventory(inventorySlots, stackToShift, numSlots, true);
        }
        if (!stackToShift.func_190926_b()) {
            success |= shiftToMachineInventory(inventorySlots, stackToShift, numSlots, false);
        }
        return success;
    }
    
    private static boolean shiftToMachineInventory(final List<Slot> inventorySlots, final ItemStack stackToShift, final int numSlots, final boolean mergeOnly) {
        for (int machineIndex = 36; machineIndex < numSlots; ++machineIndex) {
            final Slot slot = inventorySlots.get(machineIndex);
            if (!mergeOnly || !slot.func_75211_c().func_190926_b()) {
                if (slot instanceof SlotForestry) {
                    final SlotForestry slotForestry = (SlotForestry)slot;
                    if (!slotForestry.canShift()) {
                        continue;
                    }
                    if (slotForestry.isPhantom()) {
                        continue;
                    }
                }
                if (slot.func_75214_a(stackToShift)) {
                    if (shiftItemStackToRange(inventorySlots, stackToShift, machineIndex, 1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
