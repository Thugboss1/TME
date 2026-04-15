// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.ContainerForestry;

public abstract class ContainerBeeHelper
{
    public static <T extends IInventory & IFilterSlotDelegate> void addSlots(final ContainerForestry container, final T inventory, final boolean hasFrames) {
        container.func_75146_a(new SlotFiltered((T)inventory, 0, 29, 39));
        container.func_75146_a(new SlotFiltered((T)inventory, 1, 29, 65));
        if (hasFrames) {
            int slotFrames = 9;
            container.func_75146_a(new SlotFiltered((T)inventory, slotFrames++, 66, 23));
            container.func_75146_a(new SlotFiltered((T)inventory, slotFrames++, 66, 52));
            container.func_75146_a(new SlotFiltered((T)inventory, slotFrames, 66, 81));
        }
        int slotProduct = 2;
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 116, 52));
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 137, 39));
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 137, 65));
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 116, 78));
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 95, 65));
        container.func_75146_a(new SlotOutput(inventory, slotProduct++, 95, 39));
        container.func_75146_a(new SlotOutput(inventory, slotProduct, 116, 26));
    }
}
