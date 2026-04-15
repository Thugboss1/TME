// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import forestry.api.apiculture.IHiveDrop;
import forestry.api.apiculture.hives.IHiveDescription;
import java.util.HashMap;
import java.util.Map;
import forestry.api.apiculture.hives.IHiveRegistry;

public class HiveRegistry implements IHiveRegistry
{
    private final Map<String, Hive> hives;
    
    public HiveRegistry() {
        this.hives = new HashMap<String, Hive>();
    }
    
    @Override
    public void registerHive(final String hiveName, final IHiveDescription hiveDescription) {
        if (this.hives.containsKey(hiveName)) {
            throw new IllegalArgumentException("Hive already exists with name: " + hiveName);
        }
        final Hive hive = new Hive(hiveDescription);
        this.hives.put(hiveName, hive);
    }
    
    @Override
    public void addDrops(final String hiveName, final IHiveDrop... drops) {
        this.addDrops(hiveName, Arrays.asList(drops));
    }
    
    @Override
    public void addDrops(final String hiveName, final List<IHiveDrop> drops) {
        final Hive hive = this.hives.get(hiveName);
        if (hive == null) {
            throw new IllegalArgumentException("No hive registered with name: " + hiveName);
        }
        hive.addDrops(drops);
    }
    
    public List<Hive> getHives() {
        return new ArrayList<Hive>(this.hives.values());
    }
    
    public List<IHiveDrop> getDrops(final String hiveName) {
        final Hive hive = this.hives.get(hiveName);
        if (hive == null) {
            throw new IllegalArgumentException("No hive registered with name: " + hiveName);
        }
        return hive.getDrops();
    }
}
