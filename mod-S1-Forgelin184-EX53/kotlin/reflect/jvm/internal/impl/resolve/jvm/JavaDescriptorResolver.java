// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;

public final class JavaDescriptorResolver
{
    @NotNull
    private final LazyJavaPackageFragmentProvider packageFragmentProvider;
    private final JavaResolverCache javaResolverCache;
    
    @Nullable
    public final ClassDescriptor resolveClass(@NotNull final JavaClass javaClass) {
        Intrinsics.checkParameterIsNotNull(javaClass, "javaClass");
        final FqName fqName = javaClass.getFqName();
        if (fqName != null && javaClass.getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
            return this.javaResolverCache.getClassResolvedFromSource(fqName);
        }
        final JavaClass outerClass2 = javaClass.getOuterClass();
        if (outerClass2 != null) {
            final JavaClass outerClass = outerClass2;
            final int n = 0;
            final ClassDescriptor resolveClass = this.resolveClass(outerClass);
            final MemberScope memberScope;
            final MemberScope outerClassScope = memberScope = ((resolveClass != null) ? resolveClass.getUnsubstitutedInnerClassesScope() : null);
            ClassifierDescriptor classifierDescriptor = (memberScope != null) ? memberScope.getContributedClassifier(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            if (!(classifierDescriptor instanceof ClassDescriptor)) {
                classifierDescriptor = null;
            }
            return (ClassDescriptor)classifierDescriptor;
        }
        if (fqName == null) {
            return null;
        }
        final LazyJavaPackageFragmentProvider packageFragmentProvider = this.packageFragmentProvider;
        final FqName parent = fqName.parent();
        Intrinsics.checkExpressionValueIsNotNull(parent, "fqName.parent()");
        final LazyJavaPackageFragment lazyJavaPackageFragment = CollectionsKt___CollectionsKt.firstOrNull((List<? extends LazyJavaPackageFragment>)packageFragmentProvider.getPackageFragments(parent));
        return (lazyJavaPackageFragment != null) ? lazyJavaPackageFragment.findClassifierByJavaClass$descriptors_jvm(javaClass) : null;
    }
    
    @NotNull
    public final LazyJavaPackageFragmentProvider getPackageFragmentProvider() {
        return this.packageFragmentProvider;
    }
    
    public JavaDescriptorResolver(@NotNull final LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull final JavaResolverCache javaResolverCache) {
        Intrinsics.checkParameterIsNotNull(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkParameterIsNotNull(javaResolverCache, "javaResolverCache");
        this.packageFragmentProvider = packageFragmentProvider;
        this.javaResolverCache = javaResolverCache;
    }
}
