// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.Objects;

public abstract class UnorderedPair<T>
{
    public static <E> UnorderedPair<E> of(final E a, final E b) {
        if (Objects.equals(a, b)) {
            return new Unary<E>((Object)a);
        }
        return new Diff<E>(a, b);
    }
    
    public abstract T getA();
    
    public abstract T getB();
    
    private static class Unary<T> extends UnorderedPair<T>
    {
        final T key;
        
        private Unary(final T key) {
            this.key = key;
        }
        
        @Override
        public T getA() {
            return this.key;
        }
        
        @Override
        public T getB() {
            return this.key;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Unary)) {
                return false;
            }
            final Unary<?> unary = (Unary<?>)o;
            return (this.key != null) ? this.key.equals(unary.key) : (unary.key == null);
        }
        
        @Override
        public int hashCode() {
            return (this.key != null) ? this.key.hashCode() : 0;
        }
    }
    
    private static class Diff<T> extends UnorderedPair<T>
    {
        final T a;
        final T b;
        
        protected Diff(final T a, final T b) {
            this.a = a;
            this.b = b;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Diff)) {
                return false;
            }
            final Diff<?> that = (Diff<?>)o;
            return (Objects.equals(this.a, that.a) && Objects.equals(this.b, that.b)) || (Objects.equals(this.a, that.b) && Objects.equals(this.b, that.a));
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.a) + Objects.hashCode(this.b);
        }
        
        @Override
        public T getA() {
            return this.a;
        }
        
        @Override
        public T getB() {
            return this.b;
        }
    }
}
