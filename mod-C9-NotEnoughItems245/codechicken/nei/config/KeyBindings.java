// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import net.minecraftforge.client.settings.KeyConflictContext;
import codechicken.nei.jei.JEIIntegrationManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.IKeyConflictContext;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;
import java.util.Map;

public class KeyBindings
{
    private static final String categoryNameGui = "NEI (Not Enough Items) Gui";
    private static final String categoryNameWorld = "NEI (Not Enough Items) World";
    private static Map<String, KeyBinding> keyBindings;
    private static List<KeyBinding> keyBindingsToRegister;
    
    public static KeyBinding get(final String string) {
        final KeyBinding keyBinding = KeyBindings.keyBindings.get(string);
        if (keyBinding == null) {
            throw new IllegalArgumentException("There is no key binding for " + string);
        }
        return keyBinding;
    }
    
    public static void setDefaultKeyBinding(final String description, final IKeyConflictContext keyConflictContext, final KeyModifier keyModifier, final int keyCode, final String category) {
        final KeyBinding keyBinding = new KeyBinding(description, keyConflictContext, keyModifier, keyCode, category);
        KeyBindings.keyBindings.put(description, keyBinding);
        KeyBindings.keyBindingsToRegister.add(keyBinding);
    }
    
    public static void setDefaultKeyBinding(final String description, final KeyBinding keyBinding) {
        KeyBindings.keyBindings.put(description, keyBinding);
    }
    
    public static void register() {
        for (final KeyBinding keyBinding : KeyBindings.keyBindingsToRegister) {
            ClientRegistry.registerKeyBinding(keyBinding);
        }
    }
    
    static {
        KeyBindings.keyBindings = new HashMap<String, KeyBinding>();
        KeyBindings.keyBindingsToRegister = new ArrayList<KeyBinding>();
        setDefaultKeyBinding("nei.options.keys.gui.recipe", JEIIntegrationManager.getShowRecipes());
        setDefaultKeyBinding("nei.options.keys.gui.usage", JEIIntegrationManager.getShowUses());
        setDefaultKeyBinding("nei.options.keys.gui.back", JEIIntegrationManager.getRecipeBack());
        setDefaultKeyBinding("nei.options.keys.gui.enchant", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 45, "NEI (Not Enough Items) Gui");
        setDefaultKeyBinding("nei.options.keys.gui.potion", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 25, "NEI (Not Enough Items) Gui");
        setDefaultKeyBinding("nei.options.keys.gui.prev", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 201, "NEI (Not Enough Items) Gui");
        setDefaultKeyBinding("nei.options.keys.gui.next", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 209, "NEI (Not Enough Items) Gui");
        setDefaultKeyBinding("nei.options.keys.gui.hide", JEIIntegrationManager.getToggleOverlay());
        setDefaultKeyBinding("nei.options.keys.gui.search", JEIIntegrationManager.getFocusSearch());
        setDefaultKeyBinding("nei.options.keys.world.chunkoverlay", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 67, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.moboverlay", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 65, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.dawn", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.noon", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.dusk", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.midnight", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.rain", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.heal", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
        setDefaultKeyBinding("nei.options.keys.world.creative", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "NEI (Not Enough Items) World");
    }
}
