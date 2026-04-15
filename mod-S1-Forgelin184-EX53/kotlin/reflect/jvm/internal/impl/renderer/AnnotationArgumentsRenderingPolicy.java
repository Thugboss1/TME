// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

public enum AnnotationArgumentsRenderingPolicy
{
    NO_ARGUMENTS(false, false, 3, (DefaultConstructorMarker)null), 
    UNLESS_EMPTY(true, false, 2, (DefaultConstructorMarker)null), 
    ALWAYS_PARENTHESIZED(true, true);
    
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;
    
    public final boolean getIncludeAnnotationArguments() {
        return this.includeAnnotationArguments;
    }
    
    public final boolean getIncludeEmptyAnnotationArguments() {
        return this.includeEmptyAnnotationArguments;
    }
    
    private AnnotationArgumentsRenderingPolicy(final boolean includeAnnotationArguments, final boolean includeEmptyAnnotationArguments) {
        this.includeAnnotationArguments = includeAnnotationArguments;
        this.includeEmptyAnnotationArguments = includeEmptyAnnotationArguments;
    }
}
