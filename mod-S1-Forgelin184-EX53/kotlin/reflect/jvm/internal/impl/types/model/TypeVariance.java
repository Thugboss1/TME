// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import org.jetbrains.annotations.NotNull;

public enum TypeVariance
{
    IN("in"), 
    OUT("out"), 
    INV("");
    
    @NotNull
    private final String presentation;
    
    @NotNull
    @Override
    public String toString() {
        return this.presentation;
    }
    
    private TypeVariance(final String presentation) {
        this.presentation = presentation;
    }
}
