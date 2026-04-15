// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

public class ImpossibilityRealizedException extends RuntimeException
{
    public ImpossibilityRealizedException() {
        super("Reached impossible state!");
    }
    
    public ImpossibilityRealizedException(final Throwable cause) {
        super("Reached impossible state!", cause);
    }
}
