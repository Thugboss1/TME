// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;

public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProvider
{
    @NotNull
    protected DeserializationComponents components;
    private final MemoizedFunctionToNullable<FqName, PackageFragmentDescriptor> fragments;
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final KotlinMetadataFinder finder;
    @NotNull
    private final ModuleDescriptor moduleDescriptor;
    
    @NotNull
    protected final DeserializationComponents getComponents() {
        final DeserializationComponents components = this.components;
        if (components == null) {
            Intrinsics.throwUninitializedPropertyAccessException("components");
        }
        return components;
    }
    
    protected final void setComponents(@NotNull final DeserializationComponents <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.components = <set-?>;
    }
    
    @Nullable
    protected abstract DeserializedPackageFragment findPackage(@NotNull final FqName p0);
    
    @NotNull
    @Override
    public List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return CollectionsKt__CollectionsKt.listOfNotNull(this.fragments.invoke(fqName));
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return (Collection)SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    protected final StorageManager getStorageManager() {
        return this.storageManager;
    }
    
    @NotNull
    protected final KotlinMetadataFinder getFinder() {
        return this.finder;
    }
    
    @NotNull
    protected final ModuleDescriptor getModuleDescriptor() {
        return this.moduleDescriptor;
    }
    
    public AbstractDeserializedPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final KotlinMetadataFinder finder, @NotNull final ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(finder, "finder");
        Intrinsics.checkParameterIsNotNull(moduleDescriptor, "moduleDescriptor");
        this.storageManager = storageManager;
        this.finder = finder;
        this.moduleDescriptor = moduleDescriptor;
        this.fragments = this.storageManager.createMemoizedFunctionWithNullableValues((Function1<? super FqName, ? extends PackageFragmentDescriptor>)new AbstractDeserializedPackageFragmentProvider$fragments.AbstractDeserializedPackageFragmentProvider$fragments$1(this));
    }
}
