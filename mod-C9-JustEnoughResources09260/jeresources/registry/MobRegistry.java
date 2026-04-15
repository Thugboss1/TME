// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.registry;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashSet;
import jeresources.entry.MobEntry;
import java.util.Set;

public class MobRegistry
{
    private Set<MobEntry> registry;
    private static MobRegistry instance;
    
    public static MobRegistry getInstance() {
        if (MobRegistry.instance == null) {
            return MobRegistry.instance = new MobRegistry();
        }
        return MobRegistry.instance;
    }
    
    private MobRegistry() {
        this.registry = new LinkedHashSet<MobEntry>();
    }
    
    public boolean registerMob(final MobEntry entry) {
        return entry != null && this.registry.add(entry);
    }
    
    public List<MobEntry> getMobs() {
        return new ArrayList<MobEntry>(this.registry);
    }
    
    public void clear() {
        this.registry.clear();
    }
}
