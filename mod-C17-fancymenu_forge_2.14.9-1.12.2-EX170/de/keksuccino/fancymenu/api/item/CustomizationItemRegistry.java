// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item;

import java.util.LinkedHashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.Map;

public class CustomizationItemRegistry
{
    protected static Map<String, CustomizationItemContainer> customizationItems;
    
    public static void registerItem(final CustomizationItemContainer item) {
        if (item != null) {
            if (item.getIdentifier() != null) {
                if (CustomizationItemRegistry.customizationItems.containsKey(item.getIdentifier())) {
                    FancyMenu.LOGGER.warn("[FANCYMENU] WARNING! A customization item with the identifier '" + item.getIdentifier() + "' is already registered! Overriding item!");
                }
                CustomizationItemRegistry.customizationItems.put(item.getIdentifier(), item);
            }
            else {
                FancyMenu.LOGGER.error("[FANCYMENU] ERROR! Item identifier cannot be null for CustomizationItemContainers!");
            }
        }
    }
    
    public static void unregisterItem(final String itemIdentifier) {
        CustomizationItemRegistry.customizationItems.remove(itemIdentifier);
    }
    
    public static List<CustomizationItemContainer> getItems() {
        final List<CustomizationItemContainer> l = new ArrayList<CustomizationItemContainer>();
        l.addAll(CustomizationItemRegistry.customizationItems.values());
        return l;
    }
    
    public static CustomizationItemContainer getItem(final String itemIdentifier) {
        return CustomizationItemRegistry.customizationItems.get(itemIdentifier);
    }
    
    static {
        CustomizationItemRegistry.customizationItems = new LinkedHashMap<String, CustomizationItemContainer>();
    }
}
