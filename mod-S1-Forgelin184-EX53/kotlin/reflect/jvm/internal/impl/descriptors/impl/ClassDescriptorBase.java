// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public abstract class ClassDescriptorBase extends AbstractClassDescriptor
{
    private final DeclarationDescriptor containingDeclaration;
    private final SourceElement source;
    private final boolean isExternal;
    
    protected ClassDescriptorBase(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Name name, @NotNull final SourceElement source, final boolean isExternal) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(storageManager, name);
        this.containingDeclaration = containingDeclaration;
        this.source = source;
        this.isExternal = isExternal;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.containingDeclaration;
        if (containingDeclaration == null) {
            $$$reportNull$$$0(4);
        }
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.source;
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        return source;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  5 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1: {
                array[0] = "containingDeclaration";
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
            case 4:
            case 5: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
                break;
            }
            case 4: {
                array[1] = "getContainingDeclaration";
                break;
            }
            case 5: {
                array[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 4:
            case 5: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  5 -> new IllegalStateException(format);
        };
    }
}
