// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.tuple;

import io.github.phantamanta44.libnine.util.function.ITriFunction;
import io.github.phantamanta44.libnine.util.function.ITriConsumer;

public interface ITriple<A, B, C>
{
    A getA();
    
    B getB();
    
    C getC();
    
    default IPair<B, C> truncateA() {
        return IPair.of(this.getB(), this.getC());
    }
    
    default IPair<A, C> truncateB() {
        return IPair.of(this.getA(), this.getC());
    }
    
    default IPair<A, B> truncateC() {
        return IPair.of(this.getA(), this.getB());
    }
    
    default void sprexec(final ITriConsumer<A, B, C> executor) {
        executor.accept(this.getA(), this.getB(), this.getC());
    }
    
    default <T> T sprcall(final ITriFunction<A, B, C, T> executor) {
        return executor.apply(this.getA(), this.getB(), this.getC());
    }
    
    default <A, B, C> ITriple<A, B, C> of(final A a, final B b, final C c) {
        return new Impl<A, B, C>((Object)a, (Object)b, (Object)c);
    }
    
    public static class Impl<A, B, C> implements ITriple<A, B, C>
    {
        private final A a;
        private final B b;
        private final C c;
        
        private Impl(final A a, final B b, final C c) {
            this.a = a;
            this.b = b;
            this.c = c;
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
        public C getC() {
            return this.c;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof ITriple)) {
                return false;
            }
            final ITriple tri = (ITriple)o;
            return tri.getA().equals(this.a) && tri.getB().equals(this.b) && tri.getC().equals(this.c);
        }
        
        @Override
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode() ^ this.c.hashCode();
        }
    }
}
