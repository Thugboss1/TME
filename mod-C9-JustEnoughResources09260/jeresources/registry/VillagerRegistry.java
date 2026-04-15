// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import java.util.LinkedList;
import jeresources.entry.VillagerEntry;
import java.util.List;

public class VillagerRegistry
{
    private static VillagerRegistry instance;
    private List<VillagerEntry> villagers;
    
    public static VillagerRegistry getInstance() {
        if (VillagerRegistry.instance == null) {
            VillagerRegistry.instance = new VillagerRegistry();
        }
        return VillagerRegistry.instance;
    }
    
    private VillagerRegistry() {
        this.villagers = new LinkedList<VillagerEntry>();
    }
    
    public void addVillagerEntry(final VillagerEntry entry) {
        this.villagers.add(entry);
    }
    
    public List<VillagerEntry> getVillagers() {
        return this.villagers;
    }
    
    public void clear() {
        this.villagers.clear();
    }
}
