// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.ModAPIManager;
import net.minecraftforge.fml.common.Loader;
import com.rwtema.extrautils2.modcompat.ModCompatibility;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import net.minecraft.item.crafting.IRecipe;
import java.util.Collection;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import java.util.Set;
import java.util.Iterator;
import com.google.common.collect.Maps;
import net.minecraftforge.common.config.Configuration;
import java.util.HashMap;
import java.util.List;

public class EntryHandler
{
    public static List<Entry> entries;
    public static List<Entry> activeEntries;
    public static HashMap<String, Entry> entryHashMap;
    public static List<IItemStackMaker> stackEntries;
    
    public static void loadConfig(final Configuration config) {
        final HashMap<String, Boolean> configEntries = Maps.newHashMap();
        for (final Entry entry : EntryHandler.entries) {
            EntryHandler.entryHashMap.put(entry.name.toLowerCase(), entry);
            configEntries.put(entry.name, config.get("Enabled", entry.getConfigLabel(), entry.isEnabledByDefault()).getBoolean());
            entry.loadAdditionalConfig(config);
        }
        for (final Entry entry : EntryHandler.entries) {
            entry.enabled = configEntries.get(entry.name);
            if (entry.enabled) {
                final Set<Entry> dependencies = entry.getDependencies();
                for (final Entry dependency : dependencies) {
                    if (!configEntries.get(dependency.name)) {
                        entry.enabled = false;
                        break;
                    }
                }
            }
            if (entry.enabled) {
                EntryHandler.activeEntries.add(entry);
                if (!(entry instanceof IItemStackMaker)) {
                    continue;
                }
                EntryHandler.stackEntries.add(entry);
            }
        }
    }
    
    public static void preInit() {
        for (final Entry activeEntry : EntryHandler.activeEntries) {
            activeEntry.preInitLoad();
        }
        for (final Entry activeEntry : EntryHandler.activeEntries) {
            activeEntry.preInitRegister();
        }
        for (final Entry entry : EntryHandler.entries) {
            entry.addAchievements();
        }
        for (final Entry activeEntry : EntryHandler.activeEntries) {
            activeEntry.registerOres();
        }
        for (final Entry entry : EntryHandler.activeEntries) {
            CraftingHelper.recipeCallback.set(entry.recipes);
            entry.addRecipes();
            CraftingHelper.recipeCallback.set(null);
        }
        AchievementHelper.bake();
    }
    
    public static void init() {
        for (final Entry entry : EntryHandler.activeEntries) {
            entry.init();
        }
    }
    
    public static void postInit() {
        for (final Entry entry : EntryHandler.activeEntries) {
            entry.postInit();
        }
    }
    
    public static void loadModEntries(final ASMDataTable asmData) {
        for (final ASMDataTable.ASMData data : asmData.getAll(ModCompatibility.class.getName())) {
            final String mod = data.getAnnotationInfo().get("mod");
            if (!Loader.isModLoaded(mod)) {
                if (!ModAPIManager.INSTANCE.hasAPI(mod)) {
                    continue;
                }
            }
            try {
                Class.forName(data.getClassName()).newInstance();
            }
            catch (final ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                e.printStackTrace();
            }
        }
    }
    
    static {
        EntryHandler.entries = Lists.newArrayList();
        EntryHandler.activeEntries = Lists.newArrayList();
        EntryHandler.entryHashMap = new HashMap<String, Entry>();
        EntryHandler.stackEntries = Lists.newArrayList();
    }
}
