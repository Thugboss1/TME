// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import codechicken.nei.util.helper.GuiHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.ClickType;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.util.NEIServerUtils;
import net.minecraft.inventory.Slot;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import java.util.HashMap;
import java.util.LinkedList;

public class FastTransferManager
{
    public LinkedList<LinkedList<Integer>> slotZones;
    public HashMap<Integer, Integer> slotZoneMap;
    
    public FastTransferManager() {
        this.slotZones = new LinkedList<LinkedList<Integer>>();
        this.slotZoneMap = new HashMap<Integer, Integer>();
    }
    
    private void generateSlotMap(final Container container, ItemStack stack) {
        stack = stack.func_77946_l();
        stack.func_190920_e(1);
        for (int slotNo = 0; slotNo < container.field_75151_b.size(); ++slotNo) {
            if (!this.slotZoneMap.containsKey(slotNo)) {
                if (container.func_75139_a(slotNo).func_75214_a(stack)) {
                    final HashSet<Integer> connectedSlots = new HashSet<Integer>();
                    this.findConnectedSlots(container, slotNo, connectedSlots);
                    final LinkedList<Integer> zoneSlots = new LinkedList<Integer>(connectedSlots);
                    zoneSlots.sort(new SlotPositionComparator(container));
                    this.slotZones.add(zoneSlots);
                    for (final int i : zoneSlots) {
                        this.slotZoneMap.put(i, this.slotZones.size() - 1);
                    }
                }
            }
        }
    }
    
    private void findConnectedSlots(final Container container, final int slotNo, final HashSet<Integer> connectedSlots) {
        connectedSlots.add(slotNo);
        final Slot slot = container.func_75139_a(slotNo);
        final int threshold = 18;
        for (int i = 0; i < container.field_75151_b.size(); ++i) {
            if (!connectedSlots.contains(i)) {
                final Slot slot2 = container.func_75139_a(i);
                if (Math.abs(slot.field_75223_e - slot2.field_75223_e) <= 18 && Math.abs(slot.field_75221_f - slot2.field_75221_f) <= 18) {
                    this.findConnectedSlots(container, i, connectedSlots);
                }
            }
        }
    }
    
    public static int findSlotWithItem(final Container container, final ItemStack teststack) {
        for (int slotNo = 0; slotNo < container.field_75151_b.size(); ++slotNo) {
            final ItemStack stack = container.func_75139_a(slotNo).func_75211_c();
            if (!stack.func_190926_b() && NEIServerUtils.areStacksSameType(stack, teststack)) {
                return slotNo;
            }
        }
        return -1;
    }
    
    public static void clearSlots(final Container container) {
        for (int slotNo = 0; slotNo < container.field_75151_b.size(); ++slotNo) {
            container.field_75151_b.get(slotNo).func_75215_d(ItemStack.field_190927_a);
        }
    }
    
    public void performMassTransfer(final GuiContainer window, final int fromSlot, final int toSlot, final ItemStack heldStack) {
        this.generateSlotMap(window.field_147002_h, heldStack);
        final Integer fromZone = this.slotZoneMap.get(fromSlot);
        final Integer toZone = this.slotZoneMap.get(toSlot);
        if (fromZone == null || toZone == null || fromZone.equals(toZone)) {
            return;
        }
        if (!NEIClientUtils.getHeldItem().func_190926_b() && !NEIServerUtils.areStacksSameType(heldStack, NEIClientUtils.getHeldItem())) {
            return;
        }
        if (!this.fillZoneWithHeldItem(window, toZone)) {
            return;
        }
        for (final int transferFrom : this.slotZones.get(fromZone)) {
            final ItemStack transferStack = window.field_147002_h.func_75139_a(transferFrom).func_75211_c();
            if (!NEIServerUtils.areStacksSameType(heldStack, transferStack)) {
                continue;
            }
            clickSlot(window, transferFrom);
            if (!this.fillZoneWithHeldItem(window, toZone)) {
                clickSlot(window, transferFrom);
            }
        }
    }
    
    public int findShiftClickDestinationSlot(final Container container, final int fromSlot) {
        final LinkedList<ItemStack> save = this.saveContainer(container);
        final Slot slot = container.func_75139_a(fromSlot);
        final ItemStack stack = slot.func_75211_c();
        if (stack.func_190926_b()) {
            return -1;
        }
        stack.func_190920_e(1);
        slot.func_75215_d(stack.func_77946_l());
        final LinkedList<ItemStack> compareBefore = this.saveContainer(container);
        container.func_184996_a(fromSlot, 0, ClickType.QUICK_MOVE, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        final LinkedList<ItemStack> compareAfter = this.saveContainer(container);
        try {
            for (int i = 0; i < compareBefore.size(); ++i) {
                if (i != fromSlot) {
                    final ItemStack before = compareBefore.get(i);
                    final ItemStack after = compareAfter.get(i);
                    if (!NEIServerUtils.areStacksIdentical(before, after) && !after.func_190926_b()) {
                        if (before.func_190926_b()) {
                            if (!NEIServerUtils.areStacksSameType(stack, after)) {
                                continue;
                            }
                        }
                        else if (!NEIServerUtils.areStacksSameType(stack, after) || after.func_190916_E() - before.func_190916_E() <= 0) {
                            continue;
                        }
                        return i;
                    }
                }
            }
            return -1;
        }
        finally {
            this.restoreContainer(container, save);
        }
    }
    
    public LinkedList<ItemStack> saveContainer(final Container container) {
        final LinkedList<ItemStack> stacks = new LinkedList<ItemStack>();
        for (int i = 0; i < container.field_75151_b.size(); ++i) {
            stacks.add(NEIServerUtils.copyStack(container.func_75139_a(i).func_75211_c()));
        }
        return stacks;
    }
    
    public void restoreContainer(final Container container, final LinkedList<ItemStack> items) {
        for (int i = 0; i < container.field_75151_b.size(); ++i) {
            container.func_75139_a(i).func_75215_d((ItemStack)items.get(i));
        }
        container.func_184996_a(-999, 0, ClickType.PICKUP, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
    }
    
    public void transferItem(final GuiContainer window, final int fromSlot) {
        final int toSlot = this.findShiftClickDestinationSlot(window.field_147002_h, fromSlot);
        if (toSlot == -1) {
            return;
        }
        final Slot from = window.field_147002_h.func_75139_a(fromSlot);
        if (from.func_75214_a(from.func_75211_c())) {
            this.moveOneItem(window, fromSlot, toSlot);
        }
        else {
            this.moveOutputSet(window, fromSlot, toSlot);
        }
    }
    
    public void moveOutputSet(final GuiContainer window, final int fromSlot, final int toSlot) {
        if (!NEIClientUtils.getHeldItem().func_190926_b()) {
            return;
        }
        clickSlot(window, fromSlot);
        if (NEIClientUtils.getHeldItem().func_190926_b()) {
            return;
        }
        clickSlot(window, toSlot);
    }
    
    public void moveOneItem(final GuiContainer window, final int fromSlot, final int toSlot) {
        clickSlot(window, fromSlot);
        clickSlot(window, toSlot, 1);
        clickSlot(window, fromSlot);
    }
    
    public void retrieveItem(final GuiContainer window, final int toSlot) {
        final Slot slot = window.field_147002_h.func_75139_a(toSlot);
        final ItemStack slotStack = slot.func_75211_c();
        if (slotStack.func_190926_b() || slotStack.func_190916_E() == slot.func_75219_a() || slotStack.func_190916_E() == slotStack.func_77976_d()) {
            return;
        }
        this.generateSlotMap(window.field_147002_h, slotStack);
        final Integer destZone = this.slotZoneMap.get(toSlot);
        if (destZone == null) {
            return;
        }
        final int firstZoneSlot = this.findShiftClickDestinationSlot(window.field_147002_h, toSlot);
        int firstZone = -1;
        if (firstZoneSlot != -1) {
            final Integer integer = this.slotZoneMap.get(firstZoneSlot);
            if (integer != null) {
                firstZone = integer;
                if (this.retrieveItemFromZone(window, firstZone, toSlot)) {
                    return;
                }
            }
        }
        for (int zone = 0; zone < this.slotZones.size(); ++zone) {
            if (zone != destZone) {
                if (zone != firstZone) {
                    if (this.retrieveItemFromZone(window, zone, toSlot)) {
                        return;
                    }
                }
            }
        }
        this.retrieveItemFromZone(window, destZone, toSlot);
    }
    
    private boolean retrieveItemFromZone(final GuiContainer window, final int zone, final int toSlot) {
        final ItemStack stack = window.field_147002_h.func_75139_a(toSlot).func_75211_c();
        for (final int i : this.slotZones.get(zone)) {
            if (i == toSlot) {
                continue;
            }
            final Slot slot = window.field_147002_h.func_75139_a(i);
            final ItemStack stack2 = slot.func_75211_c();
            if (NEIServerUtils.areStacksSameType(stack, stack2) && stack2.func_190916_E() != slot.func_75219_a() && stack2.func_190916_E() != stack2.func_77976_d()) {
                this.moveOneItem(window, i, toSlot);
                return true;
            }
        }
        for (final int i : this.slotZones.get(zone)) {
            if (i == toSlot) {
                continue;
            }
            final Slot slot = window.field_147002_h.func_75139_a(i);
            final ItemStack stack2 = slot.func_75211_c();
            if (NEIServerUtils.areStacksSameType(stack, stack2)) {
                this.moveOneItem(window, i, toSlot);
                return true;
            }
        }
        return false;
    }
    
    public static void clickSlot(final GuiContainer window, final int slotIndex) {
        clickSlot(window, slotIndex, 0);
    }
    
    public static void clickSlot(final GuiContainer window, final int slotIndex, final int button) {
        clickSlot(window, slotIndex, button, ClickType.PICKUP);
    }
    
    public static void clickSlot(final GuiContainer window, final int slotIndex, final int button, final ClickType clickType) {
        GuiHelper.clickSlot(window, slotIndex, button, clickType);
    }
    
    private boolean fillZoneWithHeldItem(final GuiContainer window, final int zoneIndex) {
        for (final int transferTo : this.slotZones.get(zoneIndex)) {
            final ItemStack held = NEIClientUtils.getHeldItem();
            if (held.func_190926_b()) {
                break;
            }
            final ItemStack inToSlot = window.field_147002_h.func_75139_a(transferTo).func_75211_c();
            if (!NEIServerUtils.areStacksSameType(inToSlot, held)) {
                continue;
            }
            clickSlot(window, transferTo);
        }
        for (final int transferTo : this.slotZones.get(zoneIndex)) {
            final ItemStack held = NEIClientUtils.getHeldItem();
            if (held.func_190926_b()) {
                break;
            }
            final ItemStack inToSlot = window.field_147002_h.func_75139_a(transferTo).func_75211_c();
            if (!inToSlot.func_190926_b()) {
                continue;
            }
            clickSlot(window, transferTo);
        }
        return NEIClientUtils.getHeldItem().func_190926_b();
    }
    
    public void throwAll(final GuiContainer window, final int pickedUpFromSlot) {
        final ItemStack held = NEIClientUtils.getHeldItem();
        if (held.func_190926_b()) {
            return;
        }
        clickSlot(window, -999);
        this.generateSlotMap(window.field_147002_h, held);
        final Integer zone = this.slotZoneMap.get(pickedUpFromSlot);
        if (zone == null) {
            return;
        }
        for (final int slotIndex : this.slotZones.get(zone)) {
            final Slot slot = window.field_147002_h.func_75139_a(slotIndex);
            if (NEIServerUtils.areStacksSameType(held, slot.func_75211_c())) {
                clickSlot(window, slotIndex);
                clickSlot(window, -999);
            }
        }
    }
    
    public static class SlotPositionComparator implements Comparator<Integer>
    {
        Container container;
        
        public SlotPositionComparator(final Container c) {
            this.container = c;
        }
        
        @Override
        public int compare(final Integer arg0, final Integer arg1) {
            final Slot slot1 = this.container.func_75139_a((int)arg0);
            final Slot slot2 = this.container.func_75139_a((int)arg1);
            if (slot2.field_75221_f != slot1.field_75221_f) {
                return slot1.field_75221_f - slot2.field_75221_f;
            }
            return slot1.field_75223_e - slot2.field_75223_e;
        }
    }
}
