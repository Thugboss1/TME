// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.buttonaction;

import java.util.LinkedHashMap;
import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class ButtonActionRegistry
{
    private static final Logger LOGGER;
    protected static Map<String, ButtonActionContainer> actions;
    
    public static void registerButtonAction(final ButtonActionContainer action) {
        if (action != null) {
            if (action.getIdentifier() != null) {
                if (ButtonActionRegistry.actions.containsKey(action.getIdentifier())) {
                    ButtonActionRegistry.LOGGER.warn("[FANCYMENU] An action with the identifier '" + action.getIdentifier() + "' is already registered! Overriding action!");
                }
                final ButtonActionContainer c = getActionByName(action.getAction());
                if (c != null) {
                    ButtonActionRegistry.LOGGER.warn("[FANCYMENU] An action with the name '" + action.getAction() + "' is already registered! Overriding action!");
                    unregisterButtonAction(c.getIdentifier());
                }
                ButtonActionRegistry.actions.put(action.getIdentifier(), action);
            }
            else {
                ButtonActionRegistry.LOGGER.error("[FANCYMENU] Action identifier cannot be null for ButtonActionContainers!");
            }
        }
    }
    
    public static void unregisterButtonAction(final String actionIdentifier) {
        ButtonActionRegistry.actions.remove(actionIdentifier);
    }
    
    public static List<ButtonActionContainer> getActions() {
        final List<ButtonActionContainer> l = new ArrayList<ButtonActionContainer>();
        ButtonActionRegistry.actions.forEach((key, value) -> l.add(value));
        return l;
    }
    
    public static ButtonActionContainer getAction(final String actionIdentifier) {
        return ButtonActionRegistry.actions.get(actionIdentifier);
    }
    
    public static ButtonActionContainer getActionByName(final String actionName) {
        for (final ButtonActionContainer c : ButtonActionRegistry.actions.values()) {
            if (c.getAction() != null && c.getAction().equals(actionName)) {
                return c;
            }
        }
        return null;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        ButtonActionRegistry.actions = new LinkedHashMap<String, ButtonActionContainer>();
    }
}
