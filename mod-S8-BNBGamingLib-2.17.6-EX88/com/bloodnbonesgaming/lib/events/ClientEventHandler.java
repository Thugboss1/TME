// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.text.ChatType;
import net.minecraft.client.Minecraft;
import com.bloodnbonesgaming.lib.client.chat.ChatListenerCopy;
import java.util.List;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiOpenEvent;

public class ClientEventHandler
{
    private boolean registeredChatListener;
    
    public ClientEventHandler() {
        this.registeredChatListener = false;
    }
    
    @SubscribeEvent
    public void onGuiOpen(final GuiOpenEvent event) {
        if (event.getGui() instanceof GuiMainMenu && !this.registeredChatListener) {
            Minecraft.func_71410_x().field_71456_v.field_191743_I.get(ChatType.SYSTEM).add(new ChatListenerCopy());
            this.registeredChatListener = true;
        }
    }
}
