// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.common;

import java.util.Map;
import com.google.common.collect.Iterators;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import net.minecraft.util.ClassInheritanceMultiMap;

public class FoamyClassInheritanceMultiMap<T> extends ClassInheritanceMultiMap<T>
{
    public FoamyClassInheritanceMultiMap(final Class<T> p_i45909_1_) {
        super((Class)p_i45909_1_);
    }
    
    public <S> Iterable<S> func_180215_b(final Class<S> p_getByClass_1_) {
        return new Iterable<S>() {
            @Override
            public Iterator<S> iterator() {
                final Class c = FoamyClassInheritanceMultiMap.access$000(FoamyClassInheritanceMultiMap.this, p_getByClass_1_);
                final List<T> list = FoamyClassInheritanceMultiMap.this.field_180218_a.get(c);
                if (list == null) {
                    return Collections.emptyIterator();
                }
                final Iterator<T> iterator = list.iterator();
                return (Iterator<S>)((p_getByClass_1_ == c) ? iterator : Iterators.filter((Iterator)iterator, p_getByClass_1_));
            }
        };
    }
    
    static /* synthetic */ Class access$000(final FoamyClassInheritanceMultiMap x0, final Class x1) {
        return x0.func_181157_b(x1);
    }
}
