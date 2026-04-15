// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.function;

@FunctionalInterface
public interface ITriPredicate<A, B, C>
{
    boolean test(final A p0, final B p1, final C p2);
    
    default ITriPredicate<A, B, C> and(final ITriPredicate<A, B, C> o) {
        return (a, b, c) -> this.test(a, b, c) && o.test(a, b, c);
    }
    
    default ITriPredicate<A, B, C> pre(final ITriPredicate<A, B, C> o) {
        return o.and(this);
    }
}
