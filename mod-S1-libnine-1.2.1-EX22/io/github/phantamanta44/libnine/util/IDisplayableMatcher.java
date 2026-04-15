// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

import java.util.Collections;
import java.util.function.Supplier;
import java.util.List;
import java.util.function.Predicate;

public interface IDisplayableMatcher<T> extends Predicate<T>
{
    List<T> getVisuals();
    
    default T getVisual() {
        return this.getVisuals().get(0);
    }
    
    default <T> IDisplayableMatcher<T> ofMany(final Supplier<List<T>> display, final Predicate<T> matcher) {
        return new IDisplayableMatcher<T>() {
            @Override
            public List<T> getVisuals() {
                return display.get();
            }
            
            @Override
            public boolean test(final T t) {
                return matcher.test(t);
            }
        };
    }
    
    default <T> IDisplayableMatcher<T> of(final Supplier<T> display, final Predicate<T> matcher) {
        return (IDisplayableMatcher<T>)ofMany(() -> Collections.singletonList(display.get()), (Predicate<Object>)matcher);
    }
}
