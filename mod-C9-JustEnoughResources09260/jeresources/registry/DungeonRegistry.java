// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import jeresources.util.TranslationHelper;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import jeresources.entry.DungeonEntry;
import java.util.Map;

public class DungeonRegistry
{
    private Map<String, DungeonEntry> registry;
    public static Map<String, String> categoryToLocalKeyMap;
    private static DungeonRegistry instance;
    
    public static DungeonRegistry getInstance() {
        if (DungeonRegistry.instance == null) {
            return DungeonRegistry.instance = new DungeonRegistry();
        }
        return DungeonRegistry.instance;
    }
    
    public DungeonRegistry() {
        this.registry = new LinkedHashMap<String, DungeonEntry>();
        addCategoryMapping("chests/abandoned_mineshaft", "jer.dungeon.abandonedMineshaftChest");
        addCategoryMapping("chests/desert_pyramid", "jer.dungeon.desertPyramidChest");
        addCategoryMapping("chests/jungle_temple", "jer.dungeon.pyramidJungleChest");
        addCategoryMapping("chests/igloo_chest", "jer.dungeon.iglooChest");
        addCategoryMapping("chests/stronghold_corridor", "jer.dungeon.strongholdCorridorChest");
        addCategoryMapping("chests/stronghold_library", "jer.dungeon.strongholdLibraryChest");
        addCategoryMapping("chests/stronghold_crossing", "jer.dungeon.strongholdCrossingChest");
        addCategoryMapping("chests/village_blacksmith", "jer.dungeon.villageBlacksmithChest");
        addCategoryMapping("chests/spawn_bonus_chest", "jer.dungeon.spawnBonusChest");
        addCategoryMapping("chests/simple_dungeon", "jer.dungeon.simpleDungeonChest");
        addCategoryMapping("chests/nether_bridge", "jer.dungeon.netherBridgeChest");
        addCategoryMapping("chests/end_city_treasure", "jer.dungeon.endCityTreasureChest");
        addCategoryMapping("chests/woodland_mansion", "jer.dungeon.woodlandMansion");
    }
    
    public static boolean addCategoryMapping(final String category, final String name) {
        if (!DungeonRegistry.categoryToLocalKeyMap.containsKey(category)) {
            DungeonRegistry.categoryToLocalKeyMap.put(category, name);
            return true;
        }
        return false;
    }
    
    public void registerDungeonEntry(final DungeonEntry entry) {
        if (entry == null) {
            return;
        }
        final String name = entry.getName();
        if (this.registry.containsKey(name)) {
            return;
        }
        this.registry.put(name, entry);
    }
    
    public List<DungeonEntry> getDungeons() {
        return new ArrayList<DungeonEntry>(this.registry.values());
    }
    
    public String getNumStacks(final DungeonEntry entry) {
        final int max = entry.getMaxStacks();
        final int min = entry.getMinStacks();
        if (min == max) {
            return String.format(TranslationHelper.translateToLocal("jer.stacks"), max);
        }
        return String.format(TranslationHelper.translateToLocal("jer.stacks"), min + " - " + max);
    }
    
    public void clear() {
        this.registry.clear();
    }
    
    static {
        DungeonRegistry.categoryToLocalKeyMap = new LinkedHashMap<String, String>();
    }
}
