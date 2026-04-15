// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.witty;

import java.util.HashMap;
import java.util.Collection;
import java.util.Map;

public class SplashModPool
{
    private static Map<String, String> mods;
    
    public static void link(final String modid, final String name) {
        SplashModPool.mods.put(modid, name);
    }
    
    public static Collection<String> modIds() {
        return SplashModPool.mods.keySet();
    }
    
    public static String getName(final String modid) {
        return SplashModPool.mods.get(modid);
    }
    
    static {
        SplashModPool.mods = new HashMap<String, String>();
        link("botania", "Botania");
        link("jei", "Just Enough Items");
        link("waila", "WAILA");
        link("solarfluxreborn", "Solar Flux Reborn");
        link("thaumcraft", "Thaumcraft VI");
        link("embers", "Embers");
        link("astralsorcery", "Astral Sorcery");
        link("ic2", "Industrial Craft");
        link("actuallyadditions", "Actually Additions");
    }
}
