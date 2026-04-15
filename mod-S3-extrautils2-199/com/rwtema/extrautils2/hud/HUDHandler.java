// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.hud;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.ArrayList;

public class HUDHandler
{
    static ArrayList<IHudHandler> handlers;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new HUDHandler());
    }
    
    public static void register(final IHudHandler handler) {
        HUDHandler.handlers.add(handler);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void hudDraw(final RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        final GuiIngameForge currentScreen = (GuiIngameForge)Minecraft.func_71410_x().field_71456_v;
        for (final IHudHandler handler : HUDHandler.handlers) {
            handler.render(currentScreen, event.getResolution(), event.getPartialTicks());
        }
    }
    
    static {
        HUDHandler.handlers = new ArrayList<IHudHandler>();
    }
}
