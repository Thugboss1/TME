// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.inventory.Slot;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;

public final class BasicRecipeTransferHandlerServer
{
    private BasicRecipeTransferHandlerServer() {
    }
    
    public static void setItems(final EntityPlayer player, final Map<Integer, Integer> slotIdMap, final List<Integer> craftingSlots, final List<Integer> inventorySlots, final boolean maxTransfer, final boolean requireCompleteSets) {
        final Container container = player.field_71070_bA;
        final Map<Integer, ItemStack> slotMap = new HashMap<Integer, ItemStack>(slotIdMap.size());
        for (final Map.Entry<Integer, Integer> entry : slotIdMap.entrySet()) {
            final Slot slot = container.func_75139_a((int)entry.getValue());
            final ItemStack slotStack = slot.func_75211_c();
            if (slotStack.func_190926_b()) {
                return;
            }
            final ItemStack stack = slotStack.func_77946_l();
            stack.func_190920_e(1);
            slotMap.put(entry.getKey(), stack);
        }
        final boolean transferAsCompleteSets = requireCompleteSets || !maxTransfer;
        final Map<Integer, ItemStack> toTransfer = removeItemsFromInventory(container, slotMap, craftingSlots, inventorySlots, transferAsCompleteSets, maxTransfer);
        if (toTransfer.isEmpty()) {
            return;
        }
        int minSlotStackLimit = Integer.MAX_VALUE;
        final List<ItemStack> clearedCraftingItems = new ArrayList<ItemStack>();
        for (int craftingSlotNumberIndex = 0; craftingSlotNumberIndex < craftingSlots.size(); ++craftingSlotNumberIndex) {
            final int craftingSlotNumber = craftingSlots.get(craftingSlotNumberIndex);
            final Slot craftingSlot = container.func_75139_a(craftingSlotNumber);
            if (craftingSlot.func_75216_d()) {
                final ItemStack craftingItem = craftingSlot.func_75209_a(Integer.MAX_VALUE);
                clearedCraftingItems.add(craftingItem);
            }
            if (requireCompleteSets) {
                final ItemStack transferItem = toTransfer.get(craftingSlotNumberIndex);
                if (transferItem != null) {
                    final int slotStackLimit = craftingSlot.func_178170_b(transferItem);
                    minSlotStackLimit = Math.min(slotStackLimit, minSlotStackLimit);
                }
            }
        }
        for (final Map.Entry<Integer, ItemStack> entry2 : toTransfer.entrySet()) {
            final Integer craftNumber = entry2.getKey();
            final Integer slotNumber = craftingSlots.get(craftNumber);
            final Slot slot2 = container.func_75139_a((int)slotNumber);
            final ItemStack stack2 = entry2.getValue();
            if (slot2.func_75214_a(stack2)) {
                if (stack2.func_190916_E() > minSlotStackLimit) {
                    final ItemStack remainder = stack2.func_77979_a(stack2.func_190916_E() - minSlotStackLimit);
                    clearedCraftingItems.add(remainder);
                }
                slot2.func_75215_d(stack2);
            }
            else {
                clearedCraftingItems.add(stack2);
            }
        }
        for (final ItemStack oldCraftingItem : clearedCraftingItems) {
            final int added = addStack(container, inventorySlots, oldCraftingItem);
            if (added < oldCraftingItem.func_190916_E() && !player.field_71071_by.func_70441_a(oldCraftingItem)) {
                player.func_71019_a(oldCraftingItem, false);
            }
        }
        container.func_75142_b();
    }
    
    @Nonnull
    private static Map<Integer, ItemStack> removeItemsFromInventory(final Container container, final Map<Integer, ItemStack> required, final List<Integer> craftingSlots, final List<Integer> inventorySlots, final boolean transferAsCompleteSets, final boolean maxTransfer) {
        final Map<Integer, ItemStack> result = new HashMap<Integer, ItemStack>(required.size());
    Label_0437:
        while (true) {
            Map<Slot, ItemStack> originalSlotContents = null;
            if (transferAsCompleteSets) {
                originalSlotContents = new HashMap<Slot, ItemStack>();
            }
            final Map<Integer, ItemStack> foundItemsInSet = new HashMap<Integer, ItemStack>(required.size());
            boolean noItemsFound = true;
            for (final Map.Entry<Integer, ItemStack> entry : required.entrySet()) {
                final ItemStack requiredStack = entry.getValue().func_77946_l();
                final Slot slot = getSlotWithStack(container, requiredStack, craftingSlots, inventorySlots);
                final boolean itemFound = slot != null && !slot.func_75211_c().func_190926_b();
                final ItemStack resultItemStack = result.get(entry.getKey());
                final boolean resultItemStackLimitReached = resultItemStack != null && resultItemStack.func_190916_E() == resultItemStack.func_77976_d();
                if (!itemFound || resultItemStackLimitReached) {
                    if (transferAsCompleteSets) {
                        for (final Map.Entry<Slot, ItemStack> slotEntry : originalSlotContents.entrySet()) {
                            final ItemStack stack = slotEntry.getValue();
                            slotEntry.getKey().func_75215_d(stack);
                        }
                        break Label_0437;
                    }
                    continue;
                }
                else {
                    if (originalSlotContents != null && !originalSlotContents.containsKey(slot)) {
                        originalSlotContents.put(slot, slot.func_75211_c().func_77946_l());
                    }
                    final ItemStack removedItemStack = slot.func_75209_a(1);
                    foundItemsInSet.put(entry.getKey(), removedItemStack);
                    noItemsFound = false;
                }
            }
            for (final Map.Entry<Integer, ItemStack> entry : foundItemsInSet.entrySet()) {
                final ItemStack resultItemStack2 = result.get(entry.getKey());
                if (resultItemStack2 == null) {
                    result.put(entry.getKey(), entry.getValue());
                }
                else {
                    resultItemStack2.func_190917_f(1);
                }
            }
            if (!maxTransfer) {
                break;
            }
            if (noItemsFound) {
                break;
            }
        }
        return result;
    }
    
    @Nullable
    private static Slot getSlotWithStack(final Container container, final ItemStack stack, final List<Integer> craftingSlots, final List<Integer> inventorySlots) {
        Slot slot = getSlotWithStack(container, craftingSlots, stack);
        if (slot == null) {
            slot = getSlotWithStack(container, inventorySlots, stack);
        }
        return slot;
    }
    
    private static int addStack(final Container container, final Collection<Integer> slotIndexes, final ItemStack stack) {
        int added = 0;
        for (final Integer slotIndex : slotIndexes) {
            if (slotIndex >= 0 && slotIndex < container.field_75151_b.size()) {
                final Slot slot = container.func_75139_a((int)slotIndex);
                final ItemStack inventoryStack = slot.func_75211_c();
                if (inventoryStack.func_190926_b() || !inventoryStack.func_77985_e() || !inventoryStack.func_77969_a(stack) || !ItemStack.func_77970_a(inventoryStack, stack)) {
                    continue;
                }
                final int remain = stack.func_190916_E() - added;
                final int maxStackSize = Math.min(slot.func_178170_b(inventoryStack), inventoryStack.func_77976_d());
                final int space = maxStackSize - inventoryStack.func_190916_E();
                if (space <= 0) {
                    continue;
                }
                if (space >= remain) {
                    inventoryStack.func_190917_f(remain);
                    return stack.func_190916_E();
                }
                inventoryStack.func_190920_e(inventoryStack.func_77976_d());
                added += space;
            }
        }
        if (added >= stack.func_190916_E()) {
            return added;
        }
        for (final Integer slotIndex : slotIndexes) {
            if (slotIndex >= 0 && slotIndex < container.field_75151_b.size()) {
                final Slot slot = container.func_75139_a((int)slotIndex);
                final ItemStack inventoryStack = slot.func_75211_c();
                if (inventoryStack.func_190926_b()) {
                    final ItemStack stackToAdd = stack.func_77946_l();
                    stackToAdd.func_190920_e(stack.func_190916_E() - added);
                    slot.func_75215_d(stackToAdd);
                    return stack.func_190916_E();
                }
                continue;
            }
        }
        return added;
    }
    
    @Nullable
    private static Slot getSlotWithStack(final Container container, final Iterable<Integer> slotNumbers, final ItemStack itemStack) {
        for (final Integer slotNumber : slotNumbers) {
            if (slotNumber >= 0 && slotNumber < container.field_75151_b.size()) {
                final Slot slot = container.func_75139_a((int)slotNumber);
                final ItemStack slotStack = slot.func_75211_c();
                if (ItemStack.func_179545_c(itemStack, slotStack) && ItemStack.func_77970_a(itemStack, slotStack)) {
                    return slot;
                }
                continue;
            }
        }
        return null;
    }
}
