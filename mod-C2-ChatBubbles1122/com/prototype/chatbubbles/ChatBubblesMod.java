// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.chatbubbles;

import com.prototype.chatbubbles.common.ChatBubblesManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "chatbubbles", name = "Chat Bubbles", version = "1.0", clientSideOnly = true)
public final class ChatBubblesMod
{
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new ChatBubblesManager(event.getModLog()));
    }
}
