// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaTypeQualifiers
{
    @Nullable
    private final NullabilityQualifier nullability;
    @Nullable
    private final MutabilityQualifier mutability;
    private final boolean isNotNullTypeParameter;
    private final boolean isNullabilityQualifierForWarning;
    @NotNull
    private static final JavaTypeQualifiers NONE;
    public static final Companion Companion;
    
    @Nullable
    public final NullabilityQualifier getNullability() {
        return this.nullability;
    }
    
    @Nullable
    public final MutabilityQualifier getMutability() {
        return this.mutability;
    }
    
    public final boolean isNotNullTypeParameter() {
        return this.isNotNullTypeParameter;
    }
    
    public final boolean isNullabilityQualifierForWarning() {
        return this.isNullabilityQualifierForWarning;
    }
    
    public JavaTypeQualifiers(@Nullable final NullabilityQualifier nullability, @Nullable final MutabilityQualifier mutability, final boolean isNotNullTypeParameter, final boolean isNullabilityQualifierForWarning) {
        this.nullability = nullability;
        this.mutability = mutability;
        this.isNotNullTypeParameter = isNotNullTypeParameter;
        this.isNullabilityQualifierForWarning = isNullabilityQualifierForWarning;
    }
    
    static {
        Companion = new Companion(null);
        NONE = new JavaTypeQualifiers(null, null, false, false, 8, null);
    }
    
    public static final /* synthetic */ JavaTypeQualifiers access$getNONE$cp() {
        return JavaTypeQualifiers.NONE;
    }
    
    public static final class Companion
    {
        @NotNull
        public final JavaTypeQualifiers getNONE() {
            return JavaTypeQualifiers.access$getNONE$cp();
        }
        
        private Companion() {
        }
    }
}
