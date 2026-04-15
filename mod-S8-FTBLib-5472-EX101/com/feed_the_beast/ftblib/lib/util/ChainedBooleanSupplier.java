// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.util.function.BooleanSupplier;

@FunctionalInterface
public interface ChainedBooleanSupplier extends BooleanSupplier
{
    public static final ChainedBooleanSupplier TRUE = () -> true;
    public static final ChainedBooleanSupplier FALSE = () -> false;
    
    default ChainedBooleanSupplier not() {
        return () -> !this.getAsBoolean();
    }
    
    default ChainedBooleanSupplier or(final BooleanSupplier supplier) {
        return () -> this.getAsBoolean() || supplier.getAsBoolean();
    }
    
    default ChainedBooleanSupplier and(final BooleanSupplier supplier) {
        return () -> this.getAsBoolean() && supplier.getAsBoolean();
    }
    
    default ChainedBooleanSupplier xor(final BooleanSupplier supplier) {
        return () -> this.getAsBoolean() != supplier.getAsBoolean();
    }
}
