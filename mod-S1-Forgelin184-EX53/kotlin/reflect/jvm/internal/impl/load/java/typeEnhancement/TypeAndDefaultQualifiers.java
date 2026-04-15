// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

final class TypeAndDefaultQualifiers
{
    @NotNull
    private final KotlinType type;
    @Nullable
    private final JavaTypeQualifiers defaultQualifiers;
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    public TypeAndDefaultQualifiers(@NotNull final KotlinType type, @Nullable final JavaTypeQualifiers defaultQualifiers) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.type = type;
        this.defaultQualifiers = defaultQualifiers;
    }
    
    @NotNull
    public final KotlinType component1() {
        return this.type;
    }
    
    @Nullable
    public final JavaTypeQualifiers component2() {
        return this.defaultQualifiers;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TypeAndDefaultQualifiers(type=" + this.type + ", defaultQualifiers=" + this.defaultQualifiers + ")";
    }
    
    @Override
    public int hashCode() {
        final KotlinType type = this.type;
        final int n = ((type != null) ? type.hashCode() : 0) * 31;
        final JavaTypeQualifiers defaultQualifiers = this.defaultQualifiers;
        return n + ((defaultQualifiers != null) ? defaultQualifiers.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof TypeAndDefaultQualifiers) {
                final TypeAndDefaultQualifiers typeAndDefaultQualifiers = (TypeAndDefaultQualifiers)o;
                if (Intrinsics.areEqual(this.type, typeAndDefaultQualifiers.type) && Intrinsics.areEqual(this.defaultQualifiers, typeAndDefaultQualifiers.defaultQualifiers)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
