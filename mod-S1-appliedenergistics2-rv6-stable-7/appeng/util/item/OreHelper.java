// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import net.minecraft.item.Item;
import appeng.api.storage.data.IAEItemStack;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.HashMap;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.cache.LoadingCache;

public class OreHelper
{
    public static final OreHelper INSTANCE;
    private final LoadingCache<String, List<ItemStack>> oreDictCache;
    private final Map<ItemRef, OreReference> references;
    
    public OreHelper() {
        this.oreDictCache = (LoadingCache<String, List<ItemStack>>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<String, List<ItemStack>>() {
            public List<ItemStack> load(final String oreName) {
                return (List<ItemStack>)OreDictionary.getOres(oreName);
            }
        });
        this.references = new HashMap<ItemRef, OreReference>();
    }
    
    public Optional<OreReference> getOre(final ItemStack itemStack) {
        final ItemRef ir = new ItemRef(itemStack);
        if (!this.references.containsKey(ir)) {
            final OreReference ref = new OreReference();
            final Collection<Integer> ores = ref.getOres();
            final Collection<String> set = ref.getEquivalents();
            final Set<String> toAdd = new HashSet<String>();
            for (final String ore : OreDictionary.getOreNames()) {
                if (ore != null) {
                    if (!toAdd.contains(ore)) {
                        for (final ItemStack oreItem : (List)this.oreDictCache.getUnchecked((Object)ore)) {
                            if (OreDictionary.itemMatches(oreItem, itemStack, false)) {
                                toAdd.add(ore);
                                break;
                            }
                        }
                    }
                }
            }
            for (final String ore2 : toAdd) {
                set.add(ore2);
                ores.add(OreDictionary.getOreID(ore2));
            }
            if (!set.isEmpty()) {
                this.references.put(ir, ref);
            }
            else {
                this.references.put(ir, null);
            }
        }
        return Optional.ofNullable(this.references.get(ir));
    }
    
    boolean sameOre(final AEItemStack aeItemStack, final IAEItemStack is) {
        final OreReference a = aeItemStack.getOre().orElse(null);
        final OreReference b = aeItemStack.getOre().orElse(null);
        return this.sameOre(a, b);
    }
    
    public boolean sameOre(final OreReference a, final OreReference b) {
        if (a == null || b == null) {
            return false;
        }
        if (a == b) {
            return true;
        }
        final Collection<Integer> bOres = b.getOres();
        for (final Integer ore : a.getOres()) {
            if (bOres.contains(ore)) {
                return true;
            }
        }
        return false;
    }
    
    boolean sameOre(final AEItemStack aeItemStack, final ItemStack o) {
        return aeItemStack.getOre().map(a -> {
            a.getEquivalents().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String oreName = iterator.next();
                ((List)this.oreDictCache.getUnchecked((Object)oreName)).iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final ItemStack oreItem = iterator2.next();
                    if (OreDictionary.itemMatches(oreItem, o, false)) {
                        return true;
                    }
                }
            }
            return false;
        }).orElse(false);
    }
    
    List<ItemStack> getCachedOres(final String oreName) {
        return (List)this.oreDictCache.getUnchecked((Object)oreName);
    }
    
    static {
        INSTANCE = new OreHelper();
    }
    
    private static class ItemRef
    {
        private final Item ref;
        private final int damage;
        private final int hash;
        
        ItemRef(final ItemStack stack) {
            this.ref = stack.func_77973_b();
            if (stack.func_77973_b().func_77645_m()) {
                this.damage = 0;
            }
            else {
                this.damage = stack.func_77952_i();
            }
            this.hash = (this.ref.hashCode() ^ this.damage);
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final ItemRef other = (ItemRef)obj;
            return this.damage == other.damage && this.ref == other.ref;
        }
        
        @Override
        public String toString() {
            return "ItemRef [ref=" + this.ref.func_77658_a() + ", damage=" + this.damage + ", hash=" + this.hash + ']';
        }
    }
}
