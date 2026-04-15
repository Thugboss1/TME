// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.config;

import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class KeyBindings
{
    public static KeyBinding carpetForwardKey;
    public static KeyBinding carpetBackwardKey;
    private static final String KEY_CATEGORY = "key.categories.thaumicwonders";
    
    public static void init() {
        ClientRegistry.registerKeyBinding(KeyBindings.carpetForwardKey = new KeyBinding("key.carpet_forward", 17, "key.categories.thaumicwonders"));
        ClientRegistry.registerKeyBinding(KeyBindings.carpetBackwardKey = new KeyBinding("key.carpet_backward", 31, "key.categories.thaumicwonders"));
    }
}
