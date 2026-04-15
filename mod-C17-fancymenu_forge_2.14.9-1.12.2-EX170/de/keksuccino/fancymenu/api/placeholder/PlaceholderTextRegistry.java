// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.placeholder;

import java.util.LinkedHashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.Map;

@Deprecated
public class PlaceholderTextRegistry
{
    private static Map<String, PlaceholderTextContainer> placeholders;
    
    @Deprecated
    public static void registerPlaceholder(final PlaceholderTextContainer placeholder) {
        if (placeholder != null) {
            if (placeholder.getIdentifier() != null) {
                if (PlaceholderTextRegistry.placeholders.containsKey(placeholder.getIdentifier())) {
                    FancyMenu.LOGGER.warn("[FANCYMENU] WARNING! A placeholder text with the identifier '" + placeholder.getIdentifier() + "' is already registered! Overriding item!");
                }
                PlaceholderTextRegistry.placeholders.put(placeholder.getIdentifier(), placeholder);
            }
            else {
                FancyMenu.LOGGER.error("[FANCYMENU] ERROR! Placeholder identifier cannot be null for PlaceholderTextContainers!");
            }
        }
    }
    
    @Deprecated
    public static void unregisterPlaceholder(final String placeholderIdentifier) {
        PlaceholderTextRegistry.placeholders.remove(placeholderIdentifier);
    }
    
    @Deprecated
    public static List<PlaceholderTextContainer> getPlaceholders() {
        final List<PlaceholderTextContainer> l = new ArrayList<PlaceholderTextContainer>();
        l.addAll(PlaceholderTextRegistry.placeholders.values());
        return l;
    }
    
    @Deprecated
    public static PlaceholderTextContainer getPlaceholder(final String placeholderIdentifier) {
        return PlaceholderTextRegistry.placeholders.get(placeholderIdentifier);
    }
    
    static {
        PlaceholderTextRegistry.placeholders = new LinkedHashMap<String, PlaceholderTextContainer>();
    }
}
