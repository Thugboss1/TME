// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class a
{
    public static KeyBinding a;
    public static KeyBinding b;
    public static KeyBinding c;
    public static KeyBinding d;
    public static KeyBinding e;
    
    public static void a() {
        ClientRegistry.registerKeyBinding(com.github.hexomod.worldeditcuife2.a.a);
        ClientRegistry.registerKeyBinding(com.github.hexomod.worldeditcuife2.a.b);
        ClientRegistry.registerKeyBinding(com.github.hexomod.worldeditcuife2.a.c);
        ClientRegistry.registerKeyBinding(com.github.hexomod.worldeditcuife2.a.d);
        ClientRegistry.registerKeyBinding(com.github.hexomod.worldeditcuife2.a.e);
    }
    
    private static KeyBinding a(final String name, final int key) {
        return new KeyBinding("worldeditcuife2.key." + name, key, "worldeditcuife2.keys.category");
    }
    
    static {
        com.github.hexomod.worldeditcuife2.a.a = a("cui.options", 0);
        com.github.hexomod.worldeditcuife2.a.b = a("cui.toggle.visibility", 0);
        com.github.hexomod.worldeditcuife2.a.c = a("cui.clear.selection", 0);
        com.github.hexomod.worldeditcuife2.a.d = a("chunk.toggle.visibility", 62);
        com.github.hexomod.worldeditcuife2.a.e = a("distance.toggle.visibility", 37);
    }
}
