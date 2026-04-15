// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public enum Variance
{
    INVARIANT("", true, true, 0), 
    IN_VARIANCE("in", true, false, -1), 
    OUT_VARIANCE("out", false, true, 1);
    
    @NotNull
    private final String label;
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final int superpositionFactor;
    
    @NotNull
    @Override
    public String toString() {
        return this.label;
    }
    
    @NotNull
    public final String getLabel() {
        return this.label;
    }
    
    public final boolean getAllowsOutPosition() {
        return this.allowsOutPosition;
    }
    
    private Variance(final String label, final boolean allowsInPosition, final boolean allowsOutPosition, final int superpositionFactor) {
        this.label = label;
        this.allowsInPosition = allowsInPosition;
        this.allowsOutPosition = allowsOutPosition;
        this.superpositionFactor = superpositionFactor;
    }
}
