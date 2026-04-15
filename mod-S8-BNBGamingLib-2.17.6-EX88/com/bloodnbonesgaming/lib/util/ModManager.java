// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import com.google.common.collect.Lists;
import java.util.List;
import com.google.common.collect.Maps;
import com.bloodnbonesgaming.lib.BNBGamingMod;
import java.util.Map;

public class ModManager
{
    private static Map<String, BNBGamingMod> registeredMods;
    
    public static boolean registerMod(final String modID, final BNBGamingMod mod) {
        if (ModManager.registeredMods.containsKey(modID)) {
            return false;
        }
        ModManager.registeredMods.put(modID, mod);
        return true;
    }
    
    public static Map<String, BNBGamingMod> getRegistredModsMap() {
        return Maps.newLinkedHashMap((Map)ModManager.registeredMods);
    }
    
    public static List<BNBGamingMod> getRegisteredMods() {
        return Lists.newArrayList((Iterable)ModManager.registeredMods.values());
    }
    
    static {
        ModManager.registeredMods = Maps.newLinkedHashMap();
    }
}
