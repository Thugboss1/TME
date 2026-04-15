// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.itemsearch.integration;

import slimeknights.mantle.client.gui.GuiMultiModule;
import at.feldim2425.moreoverlays.api.itemsearch.IViewSlot;
import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;
import at.feldim2425.moreoverlays.api.itemsearch.IOverrideSlotPos;

public class MantleGuiModuleOverride implements IOverrideSlotPos
{
    @Override
    public IViewSlot getSlot(final GuiContainer gui, final Slot slot) {
        if (gui instanceof GuiMultiModule) {
            return new GuiModuleSlotView(slot, (GuiMultiModule)gui);
        }
        return null;
    }
    
    public static class GuiModuleSlotView implements IViewSlot
    {
        private Slot slot;
        private GuiMultiModule gui;
        
        public GuiModuleSlotView(final Slot slot, final GuiMultiModule gui) {
            this.slot = slot;
            this.gui = gui;
        }
        
        @Override
        public Slot getSlot() {
            return this.slot;
        }
        
        @Override
        public int getRenderPosX(final int guiLeft, final int guiTop) {
            return -guiLeft + this.gui.cornerX + this.slot.field_75223_e;
        }
        
        @Override
        public int getRenderPosY(final int guiLeft, final int guiTop) {
            return -guiTop + this.gui.cornerY + this.slot.field_75221_f;
        }
        
        @Override
        public boolean canSearch() {
            return this.slot.field_75224_c.func_70302_i_() > this.slot.getSlotIndex();
        }
    }
}
