// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class IterableConcatBuilder<E>
{
    List<E> backupIterable;
    List<Iterable<? extends E>> iterables;
    
    public IterableConcatBuilder() {
        this.backupIterable = null;
        this.iterables = new ArrayList<Iterable<? extends E>>();
    }
    
    private List<E> initBackup() {
        if (this.backupIterable == null) {
            this.backupIterable = new ArrayList<E>();
            this.iterables.add((Iterable<? extends E>)this.backupIterable);
        }
        return this.backupIterable;
    }
    
    public IterableConcatBuilder<E> add(final E element) {
        this.initBackup().add(element);
        return this;
    }
    
    public IterableConcatBuilder<E> addAll(final Iterable<? extends E> elements) {
        this.iterables.add(elements);
        return this;
    }
    
    public IterableConcatBuilder<E> addArray(final E... elements) {
        Collections.addAll(this.initBackup(), elements);
        return this;
    }
    
    public IterableConcatBuilder<E> addAll(final Iterator<? extends E> elements) {
        this.iterables.add(Lists.newArrayList((Iterator)elements));
        return this;
    }
    
    public IterableConcatBuilder<E> combine(final IterableConcatBuilder<E> other) {
        if (other.backupIterable != null) {
            if (this.backupIterable == null) {
                this.backupIterable = other.backupIterable;
            }
            else {
                this.backupIterable.addAll((Collection<? extends E>)other.backupIterable);
            }
        }
        this.iterables.addAll(other.iterables);
        return this;
    }
    
    public Iterable<E> build() {
        return Iterables.concat((Iterable)this.iterables);
    }
}
