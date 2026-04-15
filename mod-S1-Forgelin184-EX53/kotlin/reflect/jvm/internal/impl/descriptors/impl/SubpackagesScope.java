// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

public class SubpackagesScope extends MemberScopeImpl
{
    private final ModuleDescriptor moduleDescriptor;
    private final FqName fqName;
    
    @Nullable
    protected final PackageViewDescriptor getPackage(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (name.isSpecial()) {
            return null;
        }
        final ModuleDescriptor moduleDescriptor = this.moduleDescriptor;
        final FqName child = this.fqName.child(name);
        Intrinsics.checkExpressionValueIsNotNull(child, "fqName.child(name)");
        final PackageViewDescriptor packageViewDescriptor = moduleDescriptor.getPackage(child);
        if (packageViewDescriptor.isEmpty()) {
            return null;
        }
        return packageViewDescriptor;
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        if (!kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getPACKAGES_MASK())) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.fqName.isRoot() && kindFilter.getExcludes().contains(DescriptorKindExclude.TopLevelPackages.INSTANCE)) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        final Collection subFqNames = this.moduleDescriptor.getSubPackagesOf(this.fqName, nameFilter);
        final ArrayList result = new ArrayList(subFqNames.size());
        for (final FqName subFqName : subFqNames) {
            final Name shortName2 = subFqName.shortName();
            Intrinsics.checkExpressionValueIsNotNull(shortName2, "subFqName.shortName()");
            final Name shortName = shortName2;
            if (nameFilter.invoke(shortName)) {
                CollectionsKt.addIfNotNull(result, this.getPackage(shortName));
            }
        }
        return result;
    }
    
    public SubpackagesScope(@NotNull final ModuleDescriptor moduleDescriptor, @NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        this.moduleDescriptor = moduleDescriptor;
        this.fqName = fqName;
    }
}
