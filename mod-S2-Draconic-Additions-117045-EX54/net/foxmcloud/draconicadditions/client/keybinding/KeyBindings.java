// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.keybinding;

import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class KeyBindings
{
    public static KeyBinding activateOverload;
    public static KeyBinding activateChaosInjection;
    
    public static void init() {
        ClientRegistry.registerKeyBinding(KeyBindings.activateOverload);
        ClientRegistry.registerKeyBinding(KeyBindings.activateChaosInjection);
    }
    
    static {
        KeyBindings.activateOverload = new KeyBinding("key.overload", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.SHIFT, 33, "Draconic Additions");
        KeyBindings.activateChaosInjection = new KeyBinding("key.chaosInjection", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.SHIFT, 34, "Draconic Additions");
    }
}
