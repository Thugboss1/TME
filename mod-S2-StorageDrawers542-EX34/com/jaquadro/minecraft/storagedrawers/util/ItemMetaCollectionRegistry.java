// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.item.Item;
import java.util.Collection;

public class ItemMetaCollectionRegistry<E>
{
    private ItemMetaRegistry<Collection<E>> registry;
    private boolean compactTopLevel;
    
    public ItemMetaCollectionRegistry() {
        this(false);
    }
    
    public ItemMetaCollectionRegistry(final boolean compactTopLevel) {
        this.registry = new ItemMetaRegistry<Collection<E>>(compactTopLevel);
        this.compactTopLevel = compactTopLevel;
    }
    
    public void register(final Item item, final int meta, final E entry) {
        Collection<E> list = this.registry.getEntry(item, meta);
        if (list == null) {
            list = new TreeSet<E>();
            this.registry.register(item, meta, list);
        }
        list.add(entry);
    }
    
    public Collection<E> getEntries(final Item item, final int meta) {
        return this.registry.getEntry(item, meta);
    }
    
    public void remove(final Item item, final int meta) {
        this.registry.remove(item, meta);
    }
    
    public void clear(final Item item, final int meta) {
        final Collection<E> list = this.registry.getEntry(item, meta);
        if (list != null) {
            list.clear();
        }
    }
    
    public void clear(final Item item) {
        for (final Map.Entry<Integer, Collection<E>> map : this.registry.entrySet(item)) {
            map.getValue().clear();
        }
    }
    
    public void clear() {
        for (final Map.Entry<Item, Map<Integer, Collection<E>>> map : this.registry.entrySet()) {
            for (final Collection<E> list : map.getValue().values()) {
                list.clear();
            }
        }
    }
    
    public Set<Map.Entry<Item, Map<Integer, Collection<E>>>> entrySet() {
        return this.registry.entrySet();
    }
}
