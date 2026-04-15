// 
// Decompiled by Procyon v0.6.0
// 

package baubles.client.gui;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraftforge.client.event.GuiScreenEvent;

public class GuiEvents
{
    @SubscribeEvent
    public void guiPostInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiPlayerExpanded) {
            final GuiContainer gui = (GuiContainer)event.getGui();
            event.getButtonList().add(new GuiBaublesButton(55, gui, 64, 9, 10, 10, I18n.func_135052_a((event.getGui() instanceof GuiInventory) ? "button.baubles" : "button.normal", new Object[0])));
        }
    }
}
