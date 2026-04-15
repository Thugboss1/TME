// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class LambdaHelper
{
    private static Predicate<?> ALWAYS_TRUE;
    private static Predicate<?> ALWAYS_FALSE;
    
    public static <T> Consumer<T> ifelse(final Predicate<T> predicate, final Consumer<T> ifTrue, final Consumer<T> ifFalse) {
        return o -> (predicate.test(o) ? ifTrue : ifFalse).accept(o);
    }
    
    public static <T> Predicate<T> alwaysFalse() {
        return (Predicate<T>)LambdaHelper.ALWAYS_FALSE;
    }
    
    public static <T> Predicate<T> alwaysTrue() {
        return (Predicate<T>)LambdaHelper.ALWAYS_TRUE;
    }
    
    static {
        LambdaHelper.ALWAYS_TRUE = new Predicate<Object>() {
            @Override
            public boolean test(final Object o) {
                return true;
            }
            
            @Override
            public Predicate<Object> and(final Predicate<? super Object> other) {
                return (Predicate<Object>)other;
            }
            
            @Override
            public Predicate<Object> negate() {
                return (Predicate<Object>)LambdaHelper.ALWAYS_TRUE;
            }
            
            @Override
            public Predicate<Object> or(final Predicate<? super Object> other) {
                return this;
            }
        };
        LambdaHelper.ALWAYS_FALSE = new Predicate<Object>() {
            @Override
            public boolean test(final Object o) {
                return false;
            }
            
            @Override
            public Predicate<Object> and(final Predicate<? super Object> other) {
                return this;
            }
            
            @Override
            public Predicate<Object> negate() {
                return (Predicate<Object>)LambdaHelper.ALWAYS_TRUE;
            }
            
            @Override
            public Predicate<Object> or(final Predicate<? super Object> other) {
                return (Predicate<Object>)other;
            }
        };
    }
}
