// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import java.util.function.Predicate;

public class Inversion<T> implements Predicate<T>
{
    private final Predicate<T> predicate;
    
    public Inversion(final Predicate<T> predicate) {
        this.predicate = predicate;
    }
    
    public static <T> Predicate<T> of(final Predicate<T> predicate) {
        if (predicate instanceof Inversion) {
            return predicate.negate();
        }
        return new Inversion<T>(predicate);
    }
    
    @Override
    public boolean test(final T t) {
        return !this.predicate.test(t);
    }
    
    @Override
    public Predicate<T> negate() {
        return this.predicate;
    }
}
