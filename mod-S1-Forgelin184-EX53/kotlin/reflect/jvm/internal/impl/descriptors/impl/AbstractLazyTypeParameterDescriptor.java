// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class AbstractLazyTypeParameterDescriptor extends AbstractTypeParameterDescriptor
{
    public AbstractLazyTypeParameterDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Name name, @NotNull final Variance variance, final boolean isReified, final int index, @NotNull final SourceElement source, @NotNull final SupertypeLoopChecker supertypeLoopChecker) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (variance == null) {
            $$$reportNull$$$0(3);
        }
        if (source == null) {
            $$$reportNull$$$0(4);
        }
        if (supertypeLoopChecker == null) {
            $$$reportNull$$$0(5);
        }
        super(storageManager, containingDeclaration, Annotations.Companion.getEMPTY(), name, variance, isReified, index, source, supertypeLoopChecker);
    }
    
    @Override
    public String toString() {
        return String.format("%s%s%s", this.isReified() ? "reified " : "", (this.getVariance() == Variance.INVARIANT) ? "" : (this.getVariance() + " "), this.getName());
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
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
                array[0] = "variance";
                break;
            }
            case 4: {
                array[0] = "source";
                break;
            }
            case 5: {
                array[0] = "supertypeLoopChecker";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        array[2] = "<init>";
        throw new IllegalArgumentException(String.format(s, array));
    }
}
