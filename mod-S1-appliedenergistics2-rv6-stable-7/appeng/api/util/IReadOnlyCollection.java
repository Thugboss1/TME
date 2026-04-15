// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

public interface IReadOnlyCollection<T> extends Iterable<T>
{
    int size();
    
    boolean isEmpty();
    
    boolean contains(final Object p0);
}
