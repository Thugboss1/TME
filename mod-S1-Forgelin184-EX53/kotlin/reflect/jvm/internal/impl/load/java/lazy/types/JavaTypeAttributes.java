// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;

public final class JavaTypeAttributes
{
    @NotNull
    private final TypeUsage howThisTypeIsUsed;
    @NotNull
    private final JavaTypeFlexibility flexibility;
    private final boolean isForAnnotationParameter;
    @Nullable
    private final TypeParameterDescriptor upperBoundOfTypeParameter;
    
    @NotNull
    public final JavaTypeAttributes withFlexibility(@NotNull final JavaTypeFlexibility flexibility) {
        Intrinsics.checkParameterIsNotNull(flexibility, "flexibility");
        return copy$default(this, null, flexibility, false, null, 13, null);
    }
    
    @NotNull
    public final TypeUsage getHowThisTypeIsUsed() {
        return this.howThisTypeIsUsed;
    }
    
    @NotNull
    public final JavaTypeFlexibility getFlexibility() {
        return this.flexibility;
    }
    
    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }
    
    @Nullable
    public final TypeParameterDescriptor getUpperBoundOfTypeParameter() {
        return this.upperBoundOfTypeParameter;
    }
    
    public JavaTypeAttributes(@NotNull final TypeUsage howThisTypeIsUsed, @NotNull final JavaTypeFlexibility flexibility, final boolean isForAnnotationParameter, @Nullable final TypeParameterDescriptor upperBoundOfTypeParameter) {
        Intrinsics.checkParameterIsNotNull(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkParameterIsNotNull(flexibility, "flexibility");
        this.howThisTypeIsUsed = howThisTypeIsUsed;
        this.flexibility = flexibility;
        this.isForAnnotationParameter = isForAnnotationParameter;
        this.upperBoundOfTypeParameter = upperBoundOfTypeParameter;
    }
    
    @NotNull
    public final JavaTypeAttributes copy(@NotNull final TypeUsage howThisTypeIsUsed, @NotNull final JavaTypeFlexibility flexibility, final boolean isForAnnotationParameter, @Nullable final TypeParameterDescriptor upperBoundOfTypeParameter) {
        Intrinsics.checkParameterIsNotNull(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkParameterIsNotNull(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, isForAnnotationParameter, upperBoundOfTypeParameter);
    }
    
    public static /* synthetic */ JavaTypeAttributes copy$default(final JavaTypeAttributes javaTypeAttributes, TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean isForAnnotationParameter, TypeParameterDescriptor upperBoundOfTypeParameter, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            howThisTypeIsUsed = javaTypeAttributes.howThisTypeIsUsed;
        }
        if ((n & 0x2) != 0x0) {
            flexibility = javaTypeAttributes.flexibility;
        }
        if ((n & 0x4) != 0x0) {
            isForAnnotationParameter = javaTypeAttributes.isForAnnotationParameter;
        }
        if ((n & 0x8) != 0x0) {
            upperBoundOfTypeParameter = javaTypeAttributes.upperBoundOfTypeParameter;
        }
        return javaTypeAttributes.copy(howThisTypeIsUsed, flexibility, isForAnnotationParameter, upperBoundOfTypeParameter);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.howThisTypeIsUsed + ", flexibility=" + this.flexibility + ", isForAnnotationParameter=" + this.isForAnnotationParameter + ", upperBoundOfTypeParameter=" + this.upperBoundOfTypeParameter + ")";
    }
    
    @Override
    public int hashCode() {
        final TypeUsage howThisTypeIsUsed = this.howThisTypeIsUsed;
        final int n = ((howThisTypeIsUsed != null) ? howThisTypeIsUsed.hashCode() : 0) * 31;
        final JavaTypeFlexibility flexibility = this.flexibility;
        final int n2 = (n + ((flexibility != null) ? flexibility.hashCode() : 0)) * 31;
        int isForAnnotationParameter;
        if ((isForAnnotationParameter = (this.isForAnnotationParameter ? 1 : 0)) != 0) {
            isForAnnotationParameter = 1;
        }
        final int n3 = (n2 + isForAnnotationParameter) * 31;
        final TypeParameterDescriptor upperBoundOfTypeParameter = this.upperBoundOfTypeParameter;
        return n3 + ((upperBoundOfTypeParameter != null) ? upperBoundOfTypeParameter.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof JavaTypeAttributes) {
                final JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes)o;
                if (Intrinsics.areEqual(this.howThisTypeIsUsed, javaTypeAttributes.howThisTypeIsUsed) && Intrinsics.areEqual(this.flexibility, javaTypeAttributes.flexibility) && this.isForAnnotationParameter == javaTypeAttributes.isForAnnotationParameter && Intrinsics.areEqual(this.upperBoundOfTypeParameter, javaTypeAttributes.upperBoundOfTypeParameter)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
