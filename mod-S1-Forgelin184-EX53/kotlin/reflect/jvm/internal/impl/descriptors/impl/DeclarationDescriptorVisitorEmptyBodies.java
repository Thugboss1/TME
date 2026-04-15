// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;

public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D>
{
    public R visitDeclarationDescriptor(final DeclarationDescriptor descriptor, final D data) {
        return null;
    }
    
    public R visitVariableDescriptor(final VariableDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitFunctionDescriptor(final FunctionDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitTypeParameterDescriptor(final TypeParameterDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPackageFragmentDescriptor(final PackageFragmentDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPackageViewDescriptor(final PackageViewDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitClassDescriptor(final ClassDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitTypeAliasDescriptor(final TypeAliasDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitModuleDeclaration(final ModuleDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
    
    @Override
    public R visitConstructorDescriptor(final ConstructorDescriptor constructorDescriptor, final D data) {
        return this.visitFunctionDescriptor(constructorDescriptor, data);
    }
    
    @Override
    public R visitPropertyDescriptor(final PropertyDescriptor descriptor, final D data) {
        return this.visitVariableDescriptor(descriptor, data);
    }
    
    @Override
    public R visitValueParameterDescriptor(final ValueParameterDescriptor descriptor, final D data) {
        return this.visitVariableDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPropertyGetterDescriptor(final PropertyGetterDescriptor descriptor, final D data) {
        return this.visitFunctionDescriptor(descriptor, data);
    }
    
    @Override
    public R visitPropertySetterDescriptor(final PropertySetterDescriptor descriptor, final D data) {
        return this.visitFunctionDescriptor(descriptor, data);
    }
    
    @Override
    public R visitReceiverParameterDescriptor(final ReceiverParameterDescriptor descriptor, final D data) {
        return this.visitDeclarationDescriptor(descriptor, data);
    }
}
