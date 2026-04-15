// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry.internal;

import com.google.common.collect.Lists;
import java.util.HashMap;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.List;
import java.lang.reflect.Type;
import java.util.Map;

public class InternalRegistryPrimer
{
    private Map<Type, List<IForgeRegistryEntry<?>>> primed;
    
    public InternalRegistryPrimer() {
        this.primed = new HashMap<Type, List<IForgeRegistryEntry<?>>>();
    }
    
    public <V extends IForgeRegistryEntry<V>> V register(final V entry) {
        final Class<V> type = entry.getRegistryType();
        List<IForgeRegistryEntry<?>> entries = this.primed.get(type);
        if (entries == null) {
            entries = Lists.newLinkedList();
            this.primed.put(type, entries);
        }
        entries.add(entry);
        return entry;
    }
    
     <T extends IForgeRegistryEntry<T>> List<?> getEntries(final Class<T> type) {
        return this.primed.get(type);
    }
    
    void wipe(final Type type) {
        this.primed.remove(type);
    }
}
