// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

public interface DeclarationDescriptorVisitor<R, D>
{
    R visitPackageFragmentDescriptor(final PackageFragmentDescriptor p0, final D p1);
    
    R visitPackageViewDescriptor(final PackageViewDescriptor p0, final D p1);
    
    R visitFunctionDescriptor(final FunctionDescriptor p0, final D p1);
    
    R visitTypeParameterDescriptor(final TypeParameterDescriptor p0, final D p1);
    
    R visitClassDescriptor(final ClassDescriptor p0, final D p1);
    
    R visitTypeAliasDescriptor(final TypeAliasDescriptor p0, final D p1);
    
    R visitModuleDeclaration(final ModuleDescriptor p0, final D p1);
    
    R visitConstructorDescriptor(final ConstructorDescriptor p0, final D p1);
    
    R visitPropertyDescriptor(final PropertyDescriptor p0, final D p1);
    
    R visitValueParameterDescriptor(final ValueParameterDescriptor p0, final D p1);
    
    R visitPropertyGetterDescriptor(final PropertyGetterDescriptor p0, final D p1);
    
    R visitPropertySetterDescriptor(final PropertySetterDescriptor p0, final D p1);
    
    R visitReceiverParameterDescriptor(final ReceiverParameterDescriptor p0, final D p1);
}
