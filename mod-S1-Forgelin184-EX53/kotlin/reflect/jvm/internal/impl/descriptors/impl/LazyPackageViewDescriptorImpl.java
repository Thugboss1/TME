// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;

public final class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final NotNullLazyValue fragments$delegate;
    @NotNull
    private final MemberScope memberScope;
    @NotNull
    private final ModuleDescriptorImpl module;
    @NotNull
    private final FqName fqName;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")) };
    }
    
    @NotNull
    @Override
    public List<PackageFragmentDescriptor> getFragments() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<PackageFragmentDescriptor>>)this.fragments$delegate, (Object)this, (KProperty<?>)LazyPackageViewDescriptorImpl.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    @Nullable
    @Override
    public PackageViewDescriptor getContainingDeclaration() {
        PackageViewDescriptor package1;
        if (this.getFqName().isRoot()) {
            package1 = null;
        }
        else {
            final ModuleDescriptorImpl module = this.getModule();
            final FqName parent = this.getFqName().parent();
            Intrinsics.checkExpressionValueIsNotNull(parent, "fqName.parent()");
            package1 = module.getPackage(parent);
        }
        return package1;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        Object o = other;
        if (!(other instanceof PackageViewDescriptor)) {
            o = null;
        }
        final PackageViewDescriptor packageViewDescriptor = (PackageViewDescriptor)o;
        if (packageViewDescriptor != null) {
            final PackageViewDescriptor that = packageViewDescriptor;
            return Intrinsics.areEqual(this.getFqName(), that.getFqName()) && Intrinsics.areEqual(this.getModule(), that.getModule());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.getModule().hashCode();
        result = 31 * result + this.getFqName().hashCode();
        return result;
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        return visitor.visitPackageViewDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public ModuleDescriptorImpl getModule() {
        return this.module;
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    public LazyPackageViewDescriptorImpl(@NotNull final ModuleDescriptorImpl module, @NotNull final FqName fqName, @NotNull final StorageManager storageManager) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        super(Annotations.Companion.getEMPTY(), fqName.shortNameOrSpecial());
        this.module = module;
        this.fqName = fqName;
        this.fragments$delegate = storageManager.createLazyValue((Function0<?>)new LazyPackageViewDescriptorImpl$fragments.LazyPackageViewDescriptorImpl$fragments$2(this));
        this.memberScope = new LazyScopeAdapter(storageManager.createLazyValue((Function0<? extends MemberScope>)new LazyPackageViewDescriptorImpl$memberScope.LazyPackageViewDescriptorImpl$memberScope$1(this)));
    }
    
    @Override
    public boolean isEmpty() {
        return DefaultImpls.isEmpty(this);
    }
}
