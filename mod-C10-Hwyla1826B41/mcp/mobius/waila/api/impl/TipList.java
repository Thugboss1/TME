// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import com.google.common.collect.Maps;
import java.util.Set;
import java.util.Map;
import mcp.mobius.waila.api.ITaggedList;
import java.util.ArrayList;

public class TipList<E, T> extends ArrayList<E> implements ITaggedList<E, T>
{
    Map<E, Set<T>> tags;
    
    public TipList() {
        this.tags = Maps.newHashMap();
    }
    
    @Override
    public boolean add(final E e, final T tag) {
        if (!this.tags.containsKey(e)) {
            this.tags.put(e, new HashSet<T>());
        }
        this.tags.get(e).add(tag);
        return super.add(e);
    }
    
    @Override
    public boolean add(final E e, final Collection<? extends T> taglst) {
        if (!this.tags.containsKey(e)) {
            this.tags.put(e, new HashSet<T>());
        }
        this.tags.get(e).addAll(taglst);
        return super.add(e);
    }
    
    @Override
    public Set<T> getTags(final E e) {
        Set<T> ret = this.tags.get(e);
        if (ret == null && this.contains(e)) {
            this.tags.put(e, new HashSet<T>());
            ret = this.tags.get(e);
        }
        return ret;
    }
    
    @Override
    public Set<T> getTags(final int index) {
        return this.getTags(this.get(index));
    }
    
    @Override
    public void addTag(final E e, final T tag) {
        if (this.contains(e) && !this.tags.containsKey(e)) {
            this.tags.put(e, new HashSet<T>());
        }
        this.tags.get(e).add(tag);
    }
    
    @Override
    public void addTag(final int index, final T tag) {
        this.addTag(this.get(index), tag);
    }
    
    @Override
    public void removeTag(final E e, final T tag) {
        if (this.contains(e) && !this.tags.containsKey(e)) {
            this.tags.put(e, new HashSet<T>());
        }
        this.tags.get(e).remove(tag);
    }
    
    @Override
    public void removeTag(final int index, final T tag) {
        this.removeTag(this.get(index), tag);
    }
    
    @Override
    public Set<E> getEntries(final T tag) {
        final Set<E> ret = new HashSet<E>();
        for (final Map.Entry<E, Set<T>> s : this.tags.entrySet()) {
            if (s.getValue().contains(tag)) {
                ret.add(s.getKey());
            }
        }
        return ret;
    }
    
    @Override
    public void removeEntries(final T tag) {
        for (final E e : this.getEntries(tag)) {
            this.remove(e);
        }
    }
    
    @Override
    public String getTagsAsString(final E e) {
        String ret = "";
        for (final T s : this.tags.get(e)) {
            ret = ret + s.toString() + ",";
        }
        if (ret.length() > 0) {
            ret = ret.substring(0, ret.length() - 1);
        }
        return ret;
    }
    
    @Override
    public void clear() {
        this.tags.clear();
        super.clear();
    }
    
    @Override
    public E set(final int index, final E element) {
        this.tags.remove(this.get(index));
        return super.set(index, element);
    }
    
    @Override
    public E remove(final int index) {
        this.tags.remove(this.get(index));
        return super.remove(index);
    }
    
    @Override
    public boolean remove(final Object o) {
        this.tags.remove(o);
        return super.remove(o);
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        for (final Object o : c) {
            this.tags.remove(o);
        }
        return super.removeAll(c);
    }
    
    @Override
    protected void removeRange(final int fromIndex, final int toIndex) {
        for (int i = fromIndex; i < toIndex; ++i) {
            this.tags.remove(this.get(i));
        }
        super.removeRange(fromIndex, toIndex);
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        for (final E e : this.tags.keySet()) {
            if (!c.contains(e)) {
                this.tags.remove(e);
            }
        }
        return super.retainAll(c);
    }
}
