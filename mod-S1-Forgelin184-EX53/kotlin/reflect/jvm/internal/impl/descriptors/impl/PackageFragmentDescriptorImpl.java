// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;

public abstract class PackageFragmentDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PackageFragmentDescriptor
{
    @NotNull
    private final FqName fqName;
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        return visitor.visitPackageFragmentDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public ModuleDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = super.getContainingDeclaration();
        if (containingDeclaration == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        }
        return (ModuleDescriptor)containingDeclaration;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "package " + this.fqName;
    }
    
    @NotNull
    @Override
    public final FqName getFqName() {
        return this.fqName;
    }
    
    public PackageFragmentDescriptorImpl(@NotNull final ModuleDescriptor module, @NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        super(module, Annotations.Companion.getEMPTY(), fqName.shortNameOrSpecial(), SourceElement.NO_SOURCE);
        this.fqName = fqName;
    }
}
