// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.tuple;

import java.util.function.BiFunction;
import java.util.function.BiConsumer;

public interface IPair<A, B>
{
    A getA();
    
    B getB();
    
    default <T> ITriple<T, A, B> promoteA(final T value) {
        return ITriple.of(value, this.getA(), this.getB());
    }
    
    default <T> ITriple<A, T, B> promoteB(final T value) {
        return ITriple.of(this.getA(), value, this.getB());
    }
    
    default <T> ITriple<A, B, T> promoteC(final T value) {
        return ITriple.of(this.getA(), this.getB(), value);
    }
    
    default void sprexec(final BiConsumer<A, B> executor) {
        executor.accept(this.getA(), this.getB());
    }
    
    default <T> T sprcall(final BiFunction<A, B, T> executor) {
        return executor.apply(this.getA(), this.getB());
    }
    
    default <A, B> IPair<A, B> of(final A a, final B b) {
        return new Impl<A, B>((Object)a, (Object)b);
    }
    
    public static class Impl<A, B> implements IPair<A, B>
    {
        private final A a;
        private final B b;
        
        private Impl(final A a, final B b) {
            this.a = a;
            this.b = b;
        }
        
        @Override
        public A getA() {
            return this.a;
        }
        
        @Override
        public B getB() {
            return this.b;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof IPair)) {
                return false;
            }
            final IPair pair = (IPair)o;
            return pair.getA().equals(this.a) && pair.getB().equals(this.b);
        }
        
        @Override
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }
    }
}
