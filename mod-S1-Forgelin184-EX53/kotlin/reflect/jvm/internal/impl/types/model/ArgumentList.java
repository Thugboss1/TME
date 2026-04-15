// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;

public final class ArgumentList extends ArrayList<TypeArgumentMarker> implements TypeArgumentListMarker
{
    public ArgumentList(final int initialSize) {
        super(initialSize);
    }
    
    public /* bridge */ boolean contains(final TypeArgumentMarker typeArgumentMarker) {
        return super.contains(typeArgumentMarker);
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object o) {
        return o instanceof TypeArgumentMarker && this.contains((TypeArgumentMarker)o);
    }
    
    public /* bridge */ int indexOf(final TypeArgumentMarker typeArgumentMarker) {
        return super.indexOf(typeArgumentMarker);
    }
    
    @Override
    public final /* bridge */ int indexOf(final Object o) {
        if (o instanceof TypeArgumentMarker) {
            return this.indexOf((TypeArgumentMarker)o);
        }
        return -1;
    }
    
    public /* bridge */ int lastIndexOf(final TypeArgumentMarker typeArgumentMarker) {
        return super.lastIndexOf(typeArgumentMarker);
    }
    
    @Override
    public final /* bridge */ int lastIndexOf(final Object o) {
        if (o instanceof TypeArgumentMarker) {
            return this.lastIndexOf((TypeArgumentMarker)o);
        }
        return -1;
    }
    
    public /* bridge */ boolean remove(final TypeArgumentMarker typeArgumentMarker) {
        return super.remove(typeArgumentMarker);
    }
    
    @Override
    public final /* bridge */ boolean remove(final Object o) {
        return o instanceof TypeArgumentMarker && this.remove((TypeArgumentMarker)o);
    }
    
    public /* bridge */ int getSize() {
        return super.size();
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
}
