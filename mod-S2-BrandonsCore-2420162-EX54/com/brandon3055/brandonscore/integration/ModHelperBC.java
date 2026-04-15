// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.integration;

import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class ModHelperBC
{
    private static boolean initialized;
    private static List<String> loadedMods;
    private static Map<String, String> modNameMap;
    private static Map<String, String> modVersionMap;
    public static boolean isJEIInstalled;
    public static boolean isPIInstalled;
    
    public static void init() {
        if (ModHelperBC.initialized) {
            return;
        }
        ModHelperBC.loadedMods = Collections.synchronizedList(new ArrayList<String>());
        ModHelperBC.modNameMap = Collections.synchronizedMap(new HashMap<String, String>());
        ModHelperBC.modVersionMap = Collections.synchronizedMap(new HashMap<String, String>());
        for (final ModContainer mod : Loader.instance().getModList()) {
            ModHelperBC.loadedMods.add(mod.getModId());
            ModHelperBC.modNameMap.put(mod.getModId(), mod.getName());
            String version = mod.getVersion();
            if (version.equals("${mod_version}")) {
                version = "9.9.9.9";
            }
            ModHelperBC.modVersionMap.put(mod.getModId(), version);
        }
        ModHelperBC.isJEIInstalled = Loader.isModLoaded("jei");
        ModHelperBC.isPIInstalled = Loader.isModLoaded("projectintelligence");
        ModHelperBC.initialized = true;
    }
    
    public static List<String> getLoadedMods() {
        init();
        return (List<String>)ImmutableList.copyOf((Collection)ModHelperBC.loadedMods);
    }
    
    public static Map<String, String> getModNameMap() {
        init();
        return (Map<String, String>)ImmutableMap.copyOf((Map)ModHelperBC.modNameMap);
    }
    
    public static Map<String, String> getModVersionMap() {
        init();
        return (Map<String, String>)ImmutableMap.copyOf((Map)ModHelperBC.modVersionMap);
    }
    
    public static String getModName(final String modid) {
        return getModNameMap().get(modid);
    }
    
    public static String getModVersion(final String modid) {
        return getModVersionMap().get(modid);
    }
    
    static {
        ModHelperBC.initialized = false;
        ModHelperBC.loadedMods = null;
        ModHelperBC.modNameMap = null;
        ModHelperBC.modVersionMap = null;
    }
}
