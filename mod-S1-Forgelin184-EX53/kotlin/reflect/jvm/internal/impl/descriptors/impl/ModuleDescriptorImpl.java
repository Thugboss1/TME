// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.Set;
import kotlin._Assertions;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private ModuleDependencies dependencies;
    private PackageFragmentProvider packageFragmentProviderForModuleContent;
    private boolean isValid;
    private final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> packages;
    private final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate;
    private final StorageManager storageManager;
    @NotNull
    private final KotlinBuiltIns builtIns;
    @Nullable
    private final TargetPlatform platform;
    private final Map<Object<?>, Object> capabilities;
    @Nullable
    private final Name stableName;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ModuleDescriptorImpl.class), "packageFragmentProviderForWholeModuleWithDependencies", "getPackageFragmentProviderForWholeModuleWithDependencies()Lorg/jetbrains/kotlin/descriptors/impl/CompositePackageFragmentProvider;")) };
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    public void assertValid() {
        if (!this.isValid()) {
            throw new InvalidModuleException("Accessing invalid module descriptor " + this);
        }
    }
    
    @NotNull
    public List<ModuleDescriptor> getExpectedByModules() {
        final Object $this$sure$iv = this.dependencies;
        final int $i$f$sure = 0;
        final Object o = $this$sure$iv;
        if (o != null) {
            return (List<ModuleDescriptor>)((ModuleDependencies)o).getExpectedByDependencies();
        }
        final int n = 0;
        throw new AssertionError((Object)("Dependencies of module " + this.getId() + " were not set"));
    }
    
    @NotNull
    @Override
    public PackageViewDescriptor getPackage(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        this.assertValid();
        return this.packages.invoke(fqName);
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        this.assertValid();
        return this.getPackageFragmentProvider().getSubPackagesOf(fqName, nameFilter);
    }
    
    private final CompositePackageFragmentProvider getPackageFragmentProviderForWholeModuleWithDependencies() {
        final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate = this.packageFragmentProviderForWholeModuleWithDependencies$delegate;
        final KProperty kProperty = ModuleDescriptorImpl.$$delegatedProperties[0];
        return (CompositePackageFragmentProvider)packageFragmentProviderForWholeModuleWithDependencies$delegate.getValue();
    }
    
    private final boolean isInitialized() {
        return this.packageFragmentProviderForModuleContent != null;
    }
    
    public final void setDependencies(@NotNull final ModuleDependencies dependencies) {
        Intrinsics.checkParameterIsNotNull(dependencies, "dependencies");
        final boolean b = this.dependencies == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Dependencies of " + this.getId() + " were already set"));
        }
        this.dependencies = dependencies;
    }
    
    public final void setDependencies(@NotNull final ModuleDescriptorImpl... descriptors) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        this.setDependencies(ArraysKt___ArraysKt.toList(descriptors));
    }
    
    public final void setDependencies(@NotNull final List<ModuleDescriptorImpl> descriptors) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        this.setDependencies(descriptors, SetsKt__SetsKt.emptySet());
    }
    
    public final void setDependencies(@NotNull final List<ModuleDescriptorImpl> descriptors, @NotNull final Set<ModuleDescriptorImpl> friends) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        Intrinsics.checkParameterIsNotNull(friends, "friends");
        this.setDependencies(new ModuleDependenciesImpl(descriptors, friends, CollectionsKt__CollectionsKt.emptyList()));
    }
    
    @Override
    public boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor targetModule) {
        Intrinsics.checkParameterIsNotNull(targetModule, "targetModule");
        if (!Intrinsics.areEqual(this, targetModule)) {
            final ModuleDependencies dependencies = this.dependencies;
            if (dependencies == null) {
                Intrinsics.throwNpe();
            }
            if (!CollectionsKt___CollectionsKt.contains(dependencies.getModulesWhoseInternalsAreVisible(), targetModule) && !this.getExpectedByModules().contains(targetModule)) {
                return false;
            }
        }
        return true;
    }
    
    private final String getId() {
        final String string = this.getName().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "name.toString()");
        return string;
    }
    
    public final void initialize(@NotNull final PackageFragmentProvider providerForModuleContent) {
        Intrinsics.checkParameterIsNotNull(providerForModuleContent, "providerForModuleContent");
        final boolean b = !this.isInitialized();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Attempt to initialize module " + this.getId() + " twice"));
        }
        this.packageFragmentProviderForModuleContent = providerForModuleContent;
    }
    
    @NotNull
    public final PackageFragmentProvider getPackageFragmentProvider() {
        this.assertValid();
        return this.getPackageFragmentProviderForWholeModuleWithDependencies();
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return this.builtIns;
    }
    
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull final Name moduleName, @NotNull final StorageManager storageManager, @NotNull final KotlinBuiltIns builtIns, @Nullable final TargetPlatform platform, @NotNull final Map<Object<?>, ?> capabilities, @Nullable final Name stableName) {
        Intrinsics.checkParameterIsNotNull(moduleName, "moduleName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        Intrinsics.checkParameterIsNotNull(capabilities, "capabilities");
        super(Annotations.Companion.getEMPTY(), moduleName);
        this.storageManager = storageManager;
        this.builtIns = builtIns;
        this.platform = platform;
        this.capabilities = (Map<Object<?>, Object>)capabilities;
        this.stableName = stableName;
        if (!moduleName.isSpecial()) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.isValid = true;
        this.packages = this.storageManager.createMemoizedFunction((Function1<? super FqName, ? extends PackageViewDescriptor>)new ModuleDescriptorImpl$packages.ModuleDescriptorImpl$packages$1(this));
        this.packageFragmentProviderForWholeModuleWithDependencies$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies.ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2(this));
    }
    
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull final Name moduleName, @NotNull final StorageManager storageManager, @NotNull final KotlinBuiltIns builtIns, @Nullable final TargetPlatform platform) {
        this(moduleName, storageManager, builtIns, platform, null, null, 48, null);
    }
    
    @Nullable
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return DefaultImpls.getContainingDeclaration(this);
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        return DefaultImpls.accept(this, visitor, data);
    }
}
