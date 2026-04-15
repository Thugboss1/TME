// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

@FunctionalInterface
public interface ThrowingBiConsumer<A, B, E extends Throwable>
{
    void accept(final A p0, final B p1) throws E, Throwable;
}
