// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.keybinding;

import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class KeyBindings
{
    public static KeyBinding placeItem;
    public static KeyBinding toolConfig;
    public static KeyBinding toolProfileChange;
    public static KeyBinding armorProfileChange;
    public static KeyBinding toggleFlight;
    public static KeyBinding toggleDislocator;
    public static KeyBinding cycleDigAOE;
    public static KeyBinding cycleAttackAOE;
    public static KeyBinding toggleShields;
    
    public static void init() {
        ClientRegistry.registerKeyBinding(KeyBindings.placeItem);
        ClientRegistry.registerKeyBinding(KeyBindings.toolConfig);
        ClientRegistry.registerKeyBinding(KeyBindings.toolProfileChange);
        ClientRegistry.registerKeyBinding(KeyBindings.armorProfileChange);
        ClientRegistry.registerKeyBinding(KeyBindings.toggleFlight);
        ClientRegistry.registerKeyBinding(KeyBindings.toggleDislocator);
        ClientRegistry.registerKeyBinding(KeyBindings.cycleDigAOE);
        ClientRegistry.registerKeyBinding(KeyBindings.cycleAttackAOE);
        ClientRegistry.registerKeyBinding(KeyBindings.toggleShields);
    }
    
    static {
        KeyBindings.placeItem = new KeyBinding("key.draconicevolution.placeItem", (IKeyConflictContext)KeyConflictContext.IN_GAME, 25, "Draconic Evolution");
        KeyBindings.toolConfig = new KeyBinding("key.draconicevolution.toolConfig", (IKeyConflictContext)KeyConflictContext.IN_GAME, 46, "Draconic Evolution");
        KeyBindings.toolProfileChange = new KeyBinding("key.draconicevolution.toolProfileChange", (IKeyConflictContext)KeyConflictContext.IN_GAME, 43, "Draconic Evolution");
        KeyBindings.armorProfileChange = new KeyBinding("key.draconicevolution.armorProfileChange", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.ALT, 43, "Draconic Evolution");
        KeyBindings.toggleFlight = new KeyBinding("key.draconicevolution.toggleFlight", (IKeyConflictContext)KeyConflictContext.IN_GAME, 0, "Draconic Evolution");
        KeyBindings.toggleDislocator = new KeyBinding("key.draconicevolution.toggleDislocator", (IKeyConflictContext)KeyConflictContext.IN_GAME, 0, "Draconic Evolution");
        KeyBindings.cycleDigAOE = new KeyBinding("key.draconicevolution.cycleDigAOE", (IKeyConflictContext)KeyConflictContext.IN_GAME, 0, "Draconic Evolution");
        KeyBindings.cycleAttackAOE = new KeyBinding("key.draconicevolution.cycleAttackAOE", (IKeyConflictContext)KeyConflictContext.IN_GAME, 0, "Draconic Evolution");
        KeyBindings.toggleShields = new KeyBinding("key.draconicevolution.toggleShields", (IKeyConflictContext)KeyConflictContext.IN_GAME, 0, "Draconic Evolution");
    }
}
