// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import java.util.Set;
import java.util.Collection;
import java.util.List;

public interface ITaggedList<E, T> extends List<E>
{
    boolean add(final E p0, final T p1);
    
    boolean add(final E p0, final Collection<? extends T> p1);
    
    Set<T> getTags(final E p0);
    
    Set<T> getTags(final int p0);
    
    void addTag(final E p0, final T p1);
    
    void addTag(final int p0, final T p1);
    
    void removeTag(final E p0, final T p1);
    
    void removeTag(final int p0, final T p1);
    
    Set<E> getEntries(final T p0);
    
    void removeEntries(final T p0);
    
    String getTagsAsString(final E p0);
}
