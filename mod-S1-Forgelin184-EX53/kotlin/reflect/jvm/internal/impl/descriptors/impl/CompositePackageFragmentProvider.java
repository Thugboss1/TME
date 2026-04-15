// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.HashSet;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;

public final class CompositePackageFragmentProvider implements PackageFragmentProvider
{
    private final List<PackageFragmentProvider> providers;
    
    @NotNull
    @Override
    public List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final ArrayList result = new ArrayList();
        for (final PackageFragmentProvider provider : this.providers) {
            result.addAll(provider.getPackageFragments(fqName));
        }
        return CollectionsKt___CollectionsKt.toList((Iterable<? extends PackageFragmentDescriptor>)result);
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        final HashSet result = new HashSet();
        for (final PackageFragmentProvider provider : this.providers) {
            result.addAll(provider.getSubPackagesOf(fqName, nameFilter));
        }
        return result;
    }
    
    public CompositePackageFragmentProvider(@NotNull final List<? extends PackageFragmentProvider> providers) {
        Intrinsics.checkParameterIsNotNull(providers, "providers");
        this.providers = (List<PackageFragmentProvider>)providers;
    }
}
