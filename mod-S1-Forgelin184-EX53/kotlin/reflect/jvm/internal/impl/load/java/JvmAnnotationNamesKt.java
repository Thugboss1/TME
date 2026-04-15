// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;

public final class JvmAnnotationNamesKt
{
    @NotNull
    private static final List<FqName> NULLABLE_ANNOTATIONS;
    @NotNull
    private static final FqName JAVAX_NONNULL_ANNOTATION;
    @NotNull
    private static final FqName JAVAX_CHECKFORNULL_ANNOTATION;
    @NotNull
    private static final List<FqName> NOT_NULL_ANNOTATIONS;
    @NotNull
    private static final FqName COMPATQUAL_NULLABLE_ANNOTATION;
    @NotNull
    private static final FqName COMPATQUAL_NONNULL_ANNOTATION;
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
    @NotNull
    private static final Set<FqName> NULLABILITY_ANNOTATIONS;
    @NotNull
    private static final List<FqName> READ_ONLY_ANNOTATIONS;
    @NotNull
    private static final List<FqName> MUTABLE_ANNOTATIONS;
    
    @NotNull
    public static final List<FqName> getNULLABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS;
    }
    
    @NotNull
    public static final FqName getJAVAX_NONNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getJAVAX_CHECKFORNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.JAVAX_CHECKFORNULL_ANNOTATION;
    }
    
    @NotNull
    public static final List<FqName> getNOT_NULL_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS;
    }
    
    @NotNull
    public static final FqName getCOMPATQUAL_NULLABLE_ANNOTATION() {
        return JvmAnnotationNamesKt.COMPATQUAL_NULLABLE_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getCOMPATQUAL_NONNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.COMPATQUAL_NONNULL_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NULLABLE_ANNOTATION() {
        return JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NON_NULL_ANNOTATION() {
        return JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
    }
    
    @NotNull
    public static final List<FqName> getREAD_ONLY_ANNOTATIONS() {
        return JvmAnnotationNamesKt.READ_ONLY_ANNOTATIONS;
    }
    
    @NotNull
    public static final List<FqName> getMUTABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.MUTABLE_ANNOTATIONS;
    }
    
    static {
        NULLABLE_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION, new FqName("androidx.annotation.Nullable"), new FqName("android.support.annotation.Nullable"), new FqName("android.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("javax.annotation.Nullable"), new FqName("javax.annotation.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("io.reactivex.annotations.Nullable") });
        JAVAX_NONNULL_ANNOTATION = new FqName("javax.annotation.Nonnull");
        JAVAX_CHECKFORNULL_ANNOTATION = new FqName("javax.annotation.CheckForNull");
        NOT_NULL_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION, new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("android.support.annotation.NonNull"), new FqName("android.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("lombok.NonNull"), new FqName("io.reactivex.annotations.NonNull") });
        COMPATQUAL_NULLABLE_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        COMPATQUAL_NONNULL_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        ANDROIDX_RECENTLY_NULLABLE_ANNOTATION = new FqName("androidx.annotation.RecentlyNullable");
        ANDROIDX_RECENTLY_NON_NULL_ANNOTATION = new FqName("androidx.annotation.RecentlyNonNull");
        NULLABILITY_ANNOTATIONS = SetsKt___SetsKt.plus((Set<? extends FqName>)SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends T>)SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends T>)new LinkedHashSet<Object>(), (Iterable<? extends T>)JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS), (T)JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION), (Iterable<? extends T>)JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS), (T)JvmAnnotationNamesKt.COMPATQUAL_NULLABLE_ANNOTATION), (T)JvmAnnotationNamesKt.COMPATQUAL_NONNULL_ANNOTATION), (T)JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NULLABLE_ANNOTATION), JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NON_NULL_ANNOTATION);
        READ_ONLY_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_READONLY_ANNOTATION, JvmAnnotationNames.READONLY_ANNOTATION });
        MUTABLE_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_MUTABLE_ANNOTATION, JvmAnnotationNames.MUTABLE_ANNOTATION });
    }
}
