// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;

public final class LazyJavaPackageFragmentProvider implements PackageFragmentProvider
{
    private final LazyJavaResolverContext c;
    private final CacheWithNotNullValues<FqName, LazyJavaPackageFragment> packageFragments;
    
    private final LazyJavaPackageFragment getPackageFragment(final FqName fqName) {
        final JavaPackage package1 = this.c.getComponents().getFinder().findPackage(fqName);
        if (package1 != null) {
            final JavaPackage jPackage = package1;
            return this.packageFragments.computeIfAbsent(fqName, (Function0<? extends LazyJavaPackageFragment>)new LazyJavaPackageFragmentProvider$getPackageFragment.LazyJavaPackageFragmentProvider$getPackageFragment$1(this, jPackage));
        }
        return null;
    }
    
    @NotNull
    @Override
    public List<LazyJavaPackageFragment> getPackageFragments(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return CollectionsKt__CollectionsKt.listOfNotNull(this.getPackageFragment(fqName));
    }
    
    @NotNull
    @Override
    public List<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        final LazyJavaPackageFragment packageFragment = this.getPackageFragment(fqName);
        Object emptyList;
        if ((emptyList = ((packageFragment != null) ? packageFragment.getSubPackageFqNames$descriptors_jvm() : null)) == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<FqName>)emptyList;
    }
    
    public LazyJavaPackageFragmentProvider(@NotNull final JavaResolverComponents components) {
        Intrinsics.checkParameterIsNotNull(components, "components");
        this.c = new LazyJavaResolverContext(components, TypeParameterResolver.EMPTY.INSTANCE, LazyKt__LazyKt.lazyOf((JavaTypeQualifiersByElementType)null));
        this.packageFragments = this.c.getStorageManager().createCacheWithNotNullValues();
    }
}
