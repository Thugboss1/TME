// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import java.util.EnumMap;

public final class JavaTypeQualifiersByElementType
{
    @NotNull
    private final EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus> nullabilityQualifiers;
    
    @Nullable
    public final JavaTypeQualifiers get(@Nullable final AnnotationTypeQualifierResolver.QualifierApplicabilityType applicabilityType) {
        final NullabilityQualifierWithMigrationStatus value = this.nullabilityQualifiers.get(applicabilityType);
        if (value != null) {
            Intrinsics.checkExpressionValueIsNotNull(value, "nullabilityQualifiers[ap\u2026ilityType] ?: return null");
            final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = value;
            return new JavaTypeQualifiers(nullabilityQualifierWithMigrationStatus.getQualifier(), null, false, nullabilityQualifierWithMigrationStatus.isForWarningOnly());
        }
        return null;
    }
    
    @NotNull
    public final EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus> getNullabilityQualifiers() {
        return this.nullabilityQualifiers;
    }
    
    public JavaTypeQualifiersByElementType(@NotNull final EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus> nullabilityQualifiers) {
        Intrinsics.checkParameterIsNotNull(nullabilityQualifiers, "nullabilityQualifiers");
        this.nullabilityQualifiers = nullabilityQualifiers;
    }
}
