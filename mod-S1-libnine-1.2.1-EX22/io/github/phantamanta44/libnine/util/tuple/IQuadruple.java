// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.tuple;

import io.github.phantamanta44.libnine.util.function.IQuadFunction;
import io.github.phantamanta44.libnine.util.function.IQuadConsumer;

public interface IQuadruple<A, B, C, D>
{
    A getA();
    
    B getB();
    
    C getC();
    
    D getD();
    
    default ITriple<B, C, D> truncateA() {
        return ITriple.of(this.getB(), this.getC(), this.getD());
    }
    
    default ITriple<A, C, D> truncateB() {
        return ITriple.of(this.getA(), this.getC(), this.getD());
    }
    
    default ITriple<A, B, D> truncateC() {
        return ITriple.of(this.getA(), this.getB(), this.getD());
    }
    
    default ITriple<A, B, C> truncateD() {
        return ITriple.of(this.getA(), this.getB(), this.getC());
    }
    
    default void sprexec(final IQuadConsumer<A, B, C, D> executor) {
        executor.accept(this.getA(), this.getB(), this.getC(), this.getD());
    }
    
    default <T> T sprcall(final IQuadFunction<A, B, C, D, T> executor) {
        return executor.apply(this.getA(), this.getB(), this.getC(), this.getD());
    }
    
    default <A, B, C, D> IQuadruple<A, B, C, D> of(final A a, final B b, final C c, final D d) {
        return new Impl<A, B, C, D>((Object)a, (Object)b, (Object)c, (Object)d);
    }
    
    public static class Impl<A, B, C, D> implements IQuadruple<A, B, C, D>
    {
        private final A a;
        private final B b;
        private final C c;
        private final D d;
        
        private Impl(final A a, final B b, final C c, final D d) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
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
        public D getD() {
            return this.d;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof IQuadruple)) {
                return false;
            }
            final IQuadruple quad = (IQuadruple)o;
            return quad.getA().equals(this.a) && quad.getB().equals(this.b) && quad.getC().equals(this.c) && quad.getD().equals(this.d);
        }
        
        @Override
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode() ^ (this.c.hashCode() & this.d.hashCode());
        }
    }
}
