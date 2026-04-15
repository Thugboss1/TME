// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background;

import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;

public class MenuBackgroundTypeRegistry
{
    protected static Map<String, MenuBackgroundType> backgroundTypes;
    private static boolean initialized;
    
    public static void init() {
        if (!MenuBackgroundTypeRegistry.initialized) {
            MinecraftForge.EVENT_BUS.register((Object)new MenuBackgroundTypeRegistry());
            MenuBackgroundTypeRegistry.initialized = true;
        }
    }
    
    public static void registerBackgroundType(final MenuBackgroundType type) {
        if (type != null) {
            if (type.getIdentifier() != null) {
                if (MenuBackgroundTypeRegistry.backgroundTypes.containsKey(type.getIdentifier())) {
                    FancyMenu.LOGGER.warn("[FANCYMENU] WARNING! A menu background type with the identifier '" + type.getIdentifier() + "' is already registered! Overriding type!");
                }
                MenuBackgroundTypeRegistry.backgroundTypes.put(type.getIdentifier(), type);
                type.loadBackgrounds();
            }
            else {
                FancyMenu.LOGGER.error("[FANCYMENU] ERROR! Identifier cannot be null for MenuBackgroundTypes!");
            }
        }
        else {
            FancyMenu.LOGGER.error("[FANCYMENU] ERROR: registerBackgroundType: Menu background type cannot be null!");
        }
    }
    
    public static void unregisterBackgroundType(final String typeIdentifier) {
        MenuBackgroundTypeRegistry.backgroundTypes.remove(typeIdentifier);
    }
    
    public static List<MenuBackgroundType> getBackgroundTypes() {
        final List<MenuBackgroundType> l = new ArrayList<MenuBackgroundType>();
        l.addAll(MenuBackgroundTypeRegistry.backgroundTypes.values());
        return l;
    }
    
    public static Map<String, MenuBackgroundType> getBackgroundTypesAsMap() {
        return MenuBackgroundTypeRegistry.backgroundTypes;
    }
    
    public static MenuBackgroundType getBackgroundTypeByIdentifier(final String typeIdentifier) {
        return MenuBackgroundTypeRegistry.backgroundTypes.get(typeIdentifier);
    }
    
    @SubscribeEvent
    public void onReload(final MenuReloadedEvent e) {
        for (final MenuBackgroundType t : MenuBackgroundTypeRegistry.backgroundTypes.values()) {
            t.loadBackgrounds();
        }
    }
    
    static {
        MenuBackgroundTypeRegistry.backgroundTypes = new LinkedHashMap<String, MenuBackgroundType>();
        MenuBackgroundTypeRegistry.initialized = false;
    }
}
