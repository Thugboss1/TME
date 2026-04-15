// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import com.google.common.collect.HashBiMap;
import java.util.Map;
import com.google.common.collect.BiMap;

public class GuiRegistry
{
    public static BiMap<String, Integer> guiMap;
    
    public static void registerGui(final String name) {
        registerGui(name, GuiRegistry.guiMap.size() - 1);
    }
    
    public static void registerGuis(final String... names) {
        for (final String s : names) {
            registerGui(s, GuiRegistry.guiMap.size() - 1);
        }
    }
    
    public static void registerGui(final String name, final int ID) {
        GuiRegistry.guiMap.put((Object)name, (Object)ID);
    }
    
    public static int getID(final String name) {
        return (int)GuiRegistry.guiMap.getOrDefault((Object)name, (Object)Integer.MIN_VALUE);
    }
    
    public static String getName(final int id) {
        return (String)GuiRegistry.guiMap.inverse().get((Object)id);
    }
    
    public static Map<String, Integer> getGuiMap() {
        return (Map<String, Integer>)GuiRegistry.guiMap;
    }
    
    static {
        GuiRegistry.guiMap = (BiMap<String, Integer>)HashBiMap.create();
    }
}
