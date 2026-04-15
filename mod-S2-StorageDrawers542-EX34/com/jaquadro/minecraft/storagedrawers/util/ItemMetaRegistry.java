// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import java.util.Set;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraft.item.Item;
import java.util.Map;

public class ItemMetaRegistry<E>
{
    private Map<Item, Map<Integer, E>> registry;
    private boolean compactTopLevel;
    
    public ItemMetaRegistry() {
        this.registry = new HashMap<Item, Map<Integer, E>>();
    }
    
    public ItemMetaRegistry(final boolean compactTopLevel) {
        this();
        this.compactTopLevel = compactTopLevel;
    }
    
    public void register(final Item item, final int meta, final E entry) {
        Map<Integer, E> metamap = this.registry.get(item);
        if (metamap == null) {
            metamap = new HashMap<Integer, E>();
            this.registry.put(item, metamap);
        }
        metamap.put(meta, entry);
    }
    
    public E getEntry(final Item item, final int meta) {
        final Map<Integer, E> metamap = this.registry.get(item);
        if (metamap == null) {
            return null;
        }
        return metamap.get(meta);
    }
    
    public void remove(final Item item, final int meta) {
        final Map<Integer, E> metamap = this.registry.get(item);
        if (metamap == null) {
            return;
        }
        metamap.remove(meta);
        if (this.compactTopLevel && metamap.isEmpty()) {
            this.registry.remove(item);
        }
    }
    
    public void clear(final Item item) {
        final Map<Integer, E> metamap = this.registry.get(item);
        if (metamap == null) {
            return;
        }
        metamap.clear();
        if (this.compactTopLevel) {
            this.registry.remove(item);
        }
    }
    
    public void clear() {
        if (this.compactTopLevel) {
            this.registry.clear();
        }
        else {
            for (final Item item : this.registry.keySet()) {
                this.clear(item);
            }
        }
    }
    
    public Set<Map.Entry<Item, Map<Integer, E>>> entrySet() {
        return this.registry.entrySet();
    }
    
    public Set<Map.Entry<Integer, E>> entrySet(final Item item) {
        Map<Integer, E> metamap = this.registry.get(item);
        if (metamap == null) {
            metamap = new HashMap<Integer, E>();
            this.registry.put(item, metamap);
        }
        return metamap.entrySet();
    }
}
