// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.function.Function;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import javax.annotation.Nonnull;
import java.util.HashSet;
import java.util.List;
import java.util.HashMap;
import java.util.Set;
import com.google.common.collect.ForwardingSet;

public class TypeSet<V> extends ForwardingSet<V>
{
    private final ISetMaker supplier;
    private final Set<V> mainCollection;
    private final Class<V> baseClazz;
    private final HashMap<Class<? extends V>, Set<V>> subCollections;
    private final HashMap<Class<? extends V>, List<Class<? extends V>>> parentage;
    
    public TypeSet(final Class<V> baseClazz) {
        this(HashSet::new, baseClazz);
    }
    
    public TypeSet(final ISetMaker supplier, final Class<V> baseClazz) {
        this.subCollections = new HashMap<Class<? extends V>, Set<V>>();
        this.parentage = new HashMap<Class<? extends V>, List<Class<? extends V>>>();
        this.supplier = supplier;
        this.mainCollection = supplier.get();
        this.baseClazz = baseClazz;
    }
    
    public boolean add(@Nonnull final V element) {
        if (element == null) {
            throw new NullPointerException();
        }
        final boolean add = super.add((Object)element);
        if (add) {
            final List<Class<? extends V>> classList = this.parentage.computeIfAbsent((Class<? extends V>)element.getClass(), clazz -> {
                final LinkedList<Class<? extends V>> classList2 = new LinkedList<Class<? extends V>>();
                final LinkedList<Class> toProcess = new LinkedList<Class>();
                toProcess.add(clazz);
                while (true) {
                    final Class clazz2 = toProcess.poll();
                    final Class processing;
                    if ((processing = clazz2) != null) {
                        if (this.baseClazz.isAssignableFrom(processing)) {
                            classList2.add(processing);
                            if (clazz.getSuperclass() != null) {
                                toProcess.add(clazz.getSuperclass());
                            }
                            Collections.addAll(toProcess, clazz.getInterfaces());
                        }
                        else {
                            continue;
                        }
                    }
                    else {
                        break;
                    }
                }
                classList2.remove(this.baseClazz);
                return ImmutableList.copyOf((Collection)classList2);
            });
            for (final Class<? extends V> aClass : classList) {
                this.subCollections.computeIfAbsent(aClass, this.supplier::get).add(element);
            }
            return true;
        }
        return false;
    }
    
    public boolean addAll(@Nonnull final Collection<? extends V> collection) {
        return this.standardAddAll((Collection)collection);
    }
    
    public <K extends V> Set<K> getSubTypes(final Class<K> clazz) {
        final Set<K> vs = (Set<K>)this.subCollections.get(clazz);
        if (vs == null) {
            return (Set<K>)ImmutableSet.of();
        }
        return (Set<K>)ImmutableSet.copyOf((Collection)vs);
    }
    
    protected Set<V> delegate() {
        return this.mainCollection;
    }
    
    public interface ISetMaker
    {
         <E> Set<E> get();
        
        default <E> Set<E> get(final Class<? extends E> clazz) {
            return this.get();
        }
    }
}
