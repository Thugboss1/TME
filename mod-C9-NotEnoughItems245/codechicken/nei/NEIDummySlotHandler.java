// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import net.minecraft.inventory.Slot;
import codechicken.nei.network.NEIClientPacketHandler;
import codechicken.nei.util.NEIClientUtils;
import codechicken.lib.inventory.container.ContainerExtended;
import codechicken.lib.inventory.container.SlotDummy;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.api.INEIGuiHandler;

public class NEIDummySlotHandler implements INEIGuiHandler
{
    @Override
    public boolean handleDragNDrop(final GuiContainer gui, final int mouseX, final int mouseY, final ItemStack draggedStack, final int button) {
        final Slot slot = gui.func_146975_c(mouseX, mouseY);
        if (slot instanceof SlotDummy && slot.func_75214_a(draggedStack) && gui.field_147002_h instanceof ContainerExtended) {
            ((SlotDummy)slot).slotClick(draggedStack, button, NEIClientUtils.shiftKey());
            NEIClientPacketHandler.sendDummySlotSet(slot.field_75222_d, slot.func_75211_c());
            return true;
        }
        return false;
    }
}
