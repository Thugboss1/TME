// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import jeresources.api.drop.PlantDrop;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import jeresources.util.MapKeys;
import java.util.LinkedHashMap;
import jeresources.entry.PlantEntry;
import java.util.Map;

public class PlantRegistry
{
    private Map<String, PlantEntry> registry;
    private static PlantRegistry instance;
    
    public static PlantRegistry getInstance() {
        if (PlantRegistry.instance == null) {
            return PlantRegistry.instance = new PlantRegistry();
        }
        return PlantRegistry.instance;
    }
    
    public PlantRegistry() {
        this.registry = new LinkedHashMap<String, PlantEntry>();
        this.registerPlant(PlantEntry.registerGrass());
    }
    
    public boolean registerPlant(final PlantEntry entry) {
        final String key = MapKeys.getKey(entry.getPlantItemStack());
        if (key == null || this.contains(key)) {
            return false;
        }
        this.registry.put(key, entry);
        return true;
    }
    
    private boolean contains(final String key) {
        return this.registry.containsKey(key);
    }
    
    public List<PlantEntry> getAllPlants() {
        return new ArrayList<PlantEntry>(this.registry.values());
    }
    
    public void addDrops(final ItemStack itemStack, final PlantDrop[] drops) {
        final String key = MapKeys.getKey(itemStack);
        if (key == null || this.contains(key)) {
            for (final PlantDrop drop : drops) {
                this.registry.get(key).add(drop);
            }
        }
    }
    
    public void clear() {
        this.registry.clear();
    }
}
