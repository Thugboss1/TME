// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2;

import java.util.LinkedHashMap;
import org.apache.logging.log4j.LogManager;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class PlaceholderRegistry
{
    private static final Logger LOGGER;
    private static Map<String, Placeholder> placeholders;
    
    public static void registerPlaceholder(final Placeholder placeholder) {
        if (placeholder != null) {
            if (!PlaceholderRegistry.placeholders.containsKey(placeholder.getIdentifier())) {
                PlaceholderRegistry.placeholders.put(placeholder.getIdentifier(), placeholder);
            }
            else {
                PlaceholderRegistry.LOGGER.error("[FANCYMENU] Unable to register placeholder! Placeholder ID already registered: " + placeholder.getIdentifier());
            }
        }
        else {
            PlaceholderRegistry.LOGGER.error("[FANCYMENU] Unable to register placeholder! Placeholder was NULL!");
        }
    }
    
    @Nullable
    public static Placeholder getPlaceholderForIdentifier(final String identifier) {
        return PlaceholderRegistry.placeholders.get(identifier);
    }
    
    public static Map<String, Placeholder> getPlaceholders() {
        return PlaceholderRegistry.placeholders;
    }
    
    public static List<Placeholder> getPlaceholdersList() {
        final List<Placeholder> l = new ArrayList<Placeholder>();
        l.addAll(PlaceholderRegistry.placeholders.values());
        return l;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        PlaceholderRegistry.placeholders = new LinkedHashMap<String, Placeholder>();
    }
}
