// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;

public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor
{
    @NotNull
    private final Name name;
    
    public DeclarationDescriptorImpl(@NotNull final Annotations annotations, @NotNull final Name name) {
        if (annotations == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        super(annotations);
        this.name = name;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.name;
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        return name;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(3);
        }
        return this;
    }
    
    @Override
    public String toString() {
        return toString(this);
    }
    
    @NotNull
    public static String toString(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(4);
        }
        try {
            final String string = DescriptorRenderer.DEBUG_TEXT.render(descriptor) + "[" + descriptor.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(descriptor)) + "]";
            if (string == null) {
                $$$reportNull$$$0(5);
            }
            return string;
        }
        catch (final Throwable e) {
            final String string2 = descriptor.getClass().getSimpleName() + " " + descriptor.getName();
            if (string2 == null) {
                $$$reportNull$$$0(6);
            }
            return string2;
        }
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  3,  5,  6 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "annotations";
                break;
            }
            case 1: {
                array[0] = "name";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            }
            case 4: {
                array[0] = "descriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            }
            case 2: {
                array[1] = "getName";
                break;
            }
            case 3: {
                array[1] = "getOriginal";
                break;
            }
            case 5:
            case 6: {
                array[1] = "toString";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6: {
                break;
            }
            case 4: {
                array[2] = "toString";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  5,  6 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  3,  5,  6 -> new IllegalStateException(format);
        };
    }
}
