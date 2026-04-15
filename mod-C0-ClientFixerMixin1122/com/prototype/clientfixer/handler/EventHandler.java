// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.handler;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.client.event.GuiScreenEvent;

public class EventHandler
{
    private static final String PATH0 = "textures/gui/container/crafting_table.png";
    private static final String PATH1 = "textures/gui/container/inventory.png";
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onInitGui(final GuiScreenEvent.InitGuiEvent.Post event) {
        for (final GuiButton button : event.getButtonList()) {
            if (button instanceof GuiButtonImage) {
                final GuiButtonImage buttonImage = (GuiButtonImage)button;
                final String resourceLocation = buttonImage.field_191750_o.func_110623_a();
                if (button.field_146127_k != 10 || (!"textures/gui/container/crafting_table.png".equals(resourceLocation) && !"textures/gui/container/inventory.png".equals(resourceLocation))) {
                    continue;
                }
                button.field_146125_m = false;
                Minecraft.func_71410_x().field_71439_g.func_192035_E().func_192813_a(false);
                Minecraft.func_71410_x().field_71439_g.func_192035_E().func_192810_b(false);
            }
        }
    }
}
