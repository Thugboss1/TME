// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler;

import java.util.HashMap;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;

public class MenuHandlerRegistry
{
    private static Map<String, MenuHandlerBase> handlers;
    private static MenuHandlerBase lastActiveHandler;
    
    public static void registerHandler(final MenuHandlerBase handler) {
        if (!MenuHandlerRegistry.handlers.containsKey(handler.getMenuIdentifier())) {
            MenuHandlerRegistry.handlers.put(handler.getMenuIdentifier(), handler);
            MinecraftForge.EVENT_BUS.register((Object)handler);
        }
    }
    
    public static boolean isHandlerRegistered(final String menuIdentifier) {
        return MenuHandlerRegistry.handlers.containsKey(menuIdentifier);
    }
    
    public static MenuHandlerBase getLastActiveHandler() {
        return MenuHandlerRegistry.lastActiveHandler;
    }
    
    public static void setActiveHandler(final String menuIdentifier) {
        if (menuIdentifier == null) {
            MenuHandlerRegistry.lastActiveHandler = null;
        }
        else if (isHandlerRegistered(menuIdentifier)) {
            MenuHandlerRegistry.lastActiveHandler = MenuHandlerRegistry.handlers.get(menuIdentifier);
        }
    }
    
    public static MenuHandlerBase getHandlerFor(final GuiScreen screen) {
        return MenuHandlerRegistry.handlers.get(screen.getClass().getName());
    }
    
    static {
        MenuHandlerRegistry.handlers = new HashMap<String, MenuHandlerBase>();
    }
}
