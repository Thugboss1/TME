// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;

public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl
{
    private final boolean isVar;
    protected NullableLazyValue<ConstantValue<?>> compileTimeInitializer;
    
    public VariableDescriptorWithInitializerImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @Nullable final KotlinType outType, final boolean isVar, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(containingDeclaration, annotations, name, outType, source);
        this.isVar = isVar;
    }
    
    @Override
    public boolean isVar() {
        return this.isVar;
    }
    
    @Nullable
    @Override
    public ConstantValue<?> getCompileTimeInitializer() {
        if (this.compileTimeInitializer != null) {
            return this.compileTimeInitializer.invoke();
        }
        return null;
    }
    
    public void setCompileTimeInitializer(@NotNull final NullableLazyValue<ConstantValue<?>> compileTimeInitializer) {
        if (compileTimeInitializer == null) {
            $$$reportNull$$$0(4);
        }
        assert !this.isVar() : "Constant value for variable initializer should be recorded only for final variables: " + this.getName();
        this.compileTimeInitializer = compileTimeInitializer;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "annotations";
                break;
            }
            case 2: {
                array[0] = "name";
                break;
            }
            case 3: {
                array[0] = "source";
                break;
            }
            case 4: {
                array[0] = "compileTimeInitializer";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 4: {
                array[2] = "setCompileTimeInitializer";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
