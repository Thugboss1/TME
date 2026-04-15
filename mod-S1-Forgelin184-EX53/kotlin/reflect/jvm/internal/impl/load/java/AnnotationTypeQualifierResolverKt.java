// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.TuplesKt;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.NullabilityQualifierWithApplicability;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class AnnotationTypeQualifierResolverKt
{
    @NotNull
    private static final FqName TYPE_QUALIFIER_NICKNAME_FQNAME;
    @NotNull
    private static final FqName TYPE_QUALIFIER_FQNAME;
    @NotNull
    private static final FqName TYPE_QUALIFIER_DEFAULT_FQNAME;
    @NotNull
    private static final FqName MIGRATION_ANNOTATION_FQNAME;
    @NotNull
    private static final Map<FqName, NullabilityQualifierWithApplicability> BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> BUILT_IN_TYPE_QUALIFIER_FQ_NAMES;
    
    @NotNull
    public static final FqName getTYPE_QUALIFIER_NICKNAME_FQNAME() {
        return AnnotationTypeQualifierResolverKt.TYPE_QUALIFIER_NICKNAME_FQNAME;
    }
    
    @NotNull
    public static final FqName getTYPE_QUALIFIER_DEFAULT_FQNAME() {
        return AnnotationTypeQualifierResolverKt.TYPE_QUALIFIER_DEFAULT_FQNAME;
    }
    
    @NotNull
    public static final FqName getMIGRATION_ANNOTATION_FQNAME() {
        return AnnotationTypeQualifierResolverKt.MIGRATION_ANNOTATION_FQNAME;
    }
    
    @NotNull
    public static final Map<FqName, NullabilityQualifierWithApplicability> getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS() {
        return AnnotationTypeQualifierResolverKt.BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    }
    
    private static final boolean isAnnotatedWithTypeQualifier(@NotNull final ClassDescriptor $this$isAnnotatedWithTypeQualifier) {
        return AnnotationTypeQualifierResolverKt.BUILT_IN_TYPE_QUALIFIER_FQ_NAMES.contains(DescriptorUtilsKt.getFqNameSafe($this$isAnnotatedWithTypeQualifier)) || $this$isAnnotatedWithTypeQualifier.getAnnotations().hasAnnotation(AnnotationTypeQualifierResolverKt.TYPE_QUALIFIER_FQNAME);
    }
    
    static {
        TYPE_QUALIFIER_NICKNAME_FQNAME = new FqName("javax.annotation.meta.TypeQualifierNickname");
        TYPE_QUALIFIER_FQNAME = new FqName("javax.annotation.meta.TypeQualifier");
        TYPE_QUALIFIER_DEFAULT_FQNAME = new FqName("javax.annotation.meta.TypeQualifierDefault");
        MIGRATION_ANNOTATION_FQNAME = new FqName("kotlin.annotations.jvm.UnderMigration");
        BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.mapOf(TuplesKt.to(new FqName("javax.annotation.ParametersAreNullableByDefault"), new NullabilityQualifierWithApplicability(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null), (Collection<? extends AnnotationTypeQualifierResolver.QualifierApplicabilityType>)CollectionsKt__CollectionsJVMKt.listOf(AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER))), TuplesKt.to(new FqName("javax.annotation.ParametersAreNonnullByDefault"), new NullabilityQualifierWithApplicability(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), (Collection<? extends AnnotationTypeQualifierResolver.QualifierApplicabilityType>)CollectionsKt__CollectionsJVMKt.listOf(AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER))));
        BUILT_IN_TYPE_QUALIFIER_FQ_NAMES = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION(), JvmAnnotationNamesKt.getJAVAX_CHECKFORNULL_ANNOTATION() });
    }
}
