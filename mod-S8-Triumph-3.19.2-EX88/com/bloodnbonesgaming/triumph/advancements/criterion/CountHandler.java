// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion;

import com.bloodnbonesgaming.lib.util.JsonHelper;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.server.MinecraftServer;
import java.util.HashMap;
import java.util.Map;

public class CountHandler
{
    private static final Map<String, Map<String, Map<String, Integer>>> countMap;
    private static final Map<String, Map<String, Integer>> requiredCountMap;
    
    public static void addRequiredCount(final String advancement, final String criterionName, final int count) {
        if (!CountHandler.requiredCountMap.containsKey(advancement)) {
            CountHandler.requiredCountMap.put(advancement, new HashMap<String, Integer>());
        }
        CountHandler.requiredCountMap.get(advancement).put(criterionName, count);
    }
    
    public static boolean increment(final String playerUUID, final String advancement, final String criterionName) {
        int requiredCount = 1;
        if (CountHandler.requiredCountMap.containsKey(advancement)) {
            final Map<String, Integer> innerMap = CountHandler.requiredCountMap.get(advancement);
            final Integer requiredCountInteger = innerMap.get(criterionName);
            if (requiredCountInteger != null) {
                requiredCount = requiredCountInteger;
            }
        }
        if (requiredCount <= 1) {
            return true;
        }
        if (!CountHandler.countMap.containsKey(playerUUID)) {
            CountHandler.countMap.put(playerUUID, new HashMap<String, Map<String, Integer>>());
        }
        final Map<String, Map<String, Integer>> advancementMap = CountHandler.countMap.get(playerUUID);
        if (!advancementMap.containsKey(advancement)) {
            advancementMap.put(advancement, new HashMap<String, Integer>());
        }
        final Map<String, Integer> criterionMap = advancementMap.get(advancement);
        int count = 0;
        if (criterionMap.containsKey(criterionName)) {
            count = criterionMap.get(criterionName);
        }
        if (++count >= requiredCount) {
            criterionMap.remove(criterionName);
            if (criterionMap.isEmpty()) {
                advancementMap.remove(advancement);
                if (advancementMap.isEmpty()) {
                    CountHandler.countMap.remove(playerUUID);
                }
            }
            return true;
        }
        criterionMap.put(criterionName, count);
        return false;
    }
    
    public static void loadPlayer(final MinecraftServer server, final String uuid) {
        File file;
        if (!server.func_71262_S()) {
            file = new File(FMLCommonHandler.instance().getSavesDirectory(), server.func_71270_I() + "/advancements/triumph/" + uuid + ".json");
        }
        else {
            file = new File(FMLCommonHandler.instance().getSavesDirectory(), "world/advancements/triumph/" + uuid + ".json");
        }
        if (file.exists()) {
            final Map<String, Map<String, Integer>> map = (Map<String, Map<String, Integer>>)JsonHelper.readGson(new TypeToken<Map<String, Map<String, Integer>>>() {}.getType(), file);
            if (map != null) {
                CountHandler.countMap.put(uuid, map);
            }
        }
    }
    
    public static void savePlayer(final MinecraftServer server, final String uuid) {
        if (CountHandler.countMap.containsKey(uuid)) {
            File file;
            if (!server.func_71262_S()) {
                file = new File(FMLCommonHandler.instance().getSavesDirectory(), server.func_71270_I() + "/advancements/triumph/" + uuid + ".json");
            }
            else {
                file = new File(FMLCommonHandler.instance().getSavesDirectory(), "world/advancements/triumph/" + uuid + ".json");
            }
            file.getParentFile().mkdirs();
            JsonHelper.writeGson((Object)CountHandler.countMap.get(uuid), file);
        }
        else {
            File file;
            if (!server.func_71262_S()) {
                file = new File(FMLCommonHandler.instance().getSavesDirectory(), server.func_71270_I() + "/advancements/triumph/" + uuid + ".json");
            }
            else {
                file = new File(FMLCommonHandler.instance().getSavesDirectory(), "world/advancements/triumph/" + uuid + ".json");
            }
            if (file.exists()) {
                file.delete();
            }
        }
    }
    
    public static void onAdvancementReload() {
        CountHandler.requiredCountMap.clear();
    }
    
    public static void onServerAboutToStart() {
        CountHandler.countMap.clear();
        CountHandler.requiredCountMap.clear();
    }
    
    static {
        countMap = new HashMap<String, Map<String, Map<String, Integer>>>();
        requiredCountMap = new HashMap<String, Map<String, Integer>>();
    }
}
