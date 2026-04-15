// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.blamejared.ctgui.api.GuiRegistry;
import com.blamejared.ctgui.MTRecipe;
import com.blamejared.ctgui.reference.Reference;
import com.blamejared.ctgui.api.events.CTGUIEvent;

public class CommonEventHandler
{
    @SubscribeEvent
    public void onCTGUI(final CTGUIEvent event) {
        if (Reference.GUI_HANDLED.contains(event.getGuiName())) {
            event.getPlayer().openGui((Object)MTRecipe.INSTANCE, GuiRegistry.getID(event.getGuiName()), event.getWorld(), 0, 0, 0);
        }
    }
}
