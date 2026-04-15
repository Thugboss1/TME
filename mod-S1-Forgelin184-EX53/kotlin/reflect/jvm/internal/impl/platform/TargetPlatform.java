// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.platform;

import kotlin.jvm.internal.CollectionToArray;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.jvm.internal.markers.KMappedMarker;
import java.util.Collection;

public class TargetPlatform implements Collection<SimplePlatform>, KMappedMarker
{
    @NotNull
    private final Set<SimplePlatform> componentPlatforms;
    
    @NotNull
    @Override
    public String toString() {
        return PlatformUtilKt.getPresentableDescription(this);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof TargetPlatform && !(Intrinsics.areEqual(this.componentPlatforms, ((TargetPlatform)other).componentPlatforms) ^ true));
    }
    
    @Override
    public int hashCode() {
        return this.componentPlatforms.hashCode();
    }
    
    @NotNull
    public final Set<SimplePlatform> getComponentPlatforms() {
        return this.componentPlatforms;
    }
    
    public int getSize() {
        return this.componentPlatforms.size();
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    public boolean contains(@NotNull final SimplePlatform element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        return this.componentPlatforms.contains(element);
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object o) {
        return o instanceof SimplePlatform && this.contains((SimplePlatform)o);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkParameterIsNotNull(elements, "elements");
        return this.componentPlatforms.containsAll(elements);
    }
    
    @Override
    public boolean isEmpty() {
        return this.componentPlatforms.isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<SimplePlatform> iterator() {
        return this.componentPlatforms.iterator();
    }
    
    @Override
    public boolean addAll(final Collection<? extends SimplePlatform> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean removeAll(final Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean retainAll(final Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return (T[])CollectionToArray.toArray(this, a);
    }
}
