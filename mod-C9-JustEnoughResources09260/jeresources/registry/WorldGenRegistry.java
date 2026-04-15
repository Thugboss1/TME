// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import jeresources.api.drop.LootDrop;
import net.minecraft.item.ItemStack;
import jeresources.util.MapKeys;
import java.util.HashMap;
import jeresources.entry.WorldGenEntry;
import java.util.Map;

public class WorldGenRegistry
{
    private Map<String, WorldGenEntry> worldGenMap;
    private static WorldGenRegistry instance;
    
    public static WorldGenRegistry getInstance() {
        if (WorldGenRegistry.instance == null) {
            WorldGenRegistry.instance = new WorldGenRegistry();
        }
        return WorldGenRegistry.instance;
    }
    
    private WorldGenRegistry() {
        this.worldGenMap = new HashMap<String, WorldGenEntry>();
    }
    
    public void registerEntry(final WorldGenEntry entry) {
        if (this.worldGenMap.containsKey(MapKeys.getKey(entry))) {
            final WorldGenEntry existing = this.worldGenMap.get(MapKeys.getKey(entry));
            existing.merge(entry);
        }
        else {
            this.worldGenMap.put(MapKeys.getKey(entry), entry);
        }
    }
    
    public void addDrops(final ItemStack block, final LootDrop... drops) {
        this.worldGenMap.entrySet().stream().filter(entry -> {
            final String key = MapKeys.getKey(block);
            return key != null && entry.getKey().startsWith(key);
        }).forEach(entry -> entry.getValue().addDrops(drops));
    }
    
    public List<WorldGenEntry> getWorldGen() {
        return new ArrayList<WorldGenEntry>(this.worldGenMap.values());
    }
    
    public void clear() {
        this.worldGenMap.clear();
    }
}
