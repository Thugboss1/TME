// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;

public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor
{
    @Nullable
    private final Function1<KotlinType, Void> reportCycleError;
    private final List<KotlinType> upperBounds;
    private boolean initialized;
    
    @NotNull
    public static TypeParameterDescriptor createWithDefaultBound(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean reified, @NotNull final Variance variance, @NotNull final Name name, final int index) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (variance == null) {
            $$$reportNull$$$0(2);
        }
        if (name == null) {
            $$$reportNull$$$0(3);
        }
        final TypeParameterDescriptorImpl typeParameterDescriptor = createForFurtherModification(containingDeclaration, annotations, reified, variance, name, index, SourceElement.NO_SOURCE);
        typeParameterDescriptor.addUpperBound(DescriptorUtilsKt.getBuiltIns(containingDeclaration).getDefaultBound());
        typeParameterDescriptor.setInitialized();
        final TypeParameterDescriptorImpl typeParameterDescriptorImpl = typeParameterDescriptor;
        if (typeParameterDescriptorImpl == null) {
            $$$reportNull$$$0(4);
        }
        return typeParameterDescriptorImpl;
    }
    
    public static TypeParameterDescriptorImpl createForFurtherModification(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean reified, @NotNull final Variance variance, @NotNull final Name name, final int index, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(5);
        }
        if (annotations == null) {
            $$$reportNull$$$0(6);
        }
        if (variance == null) {
            $$$reportNull$$$0(7);
        }
        if (name == null) {
            $$$reportNull$$$0(8);
        }
        if (source == null) {
            $$$reportNull$$$0(9);
        }
        return createForFurtherModification(containingDeclaration, annotations, reified, variance, name, index, source, null, SupertypeLoopChecker.EMPTY.INSTANCE);
    }
    
    public static TypeParameterDescriptorImpl createForFurtherModification(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean reified, @NotNull final Variance variance, @NotNull final Name name, final int index, @NotNull final SourceElement source, @Nullable final Function1<KotlinType, Void> reportCycleError, @NotNull final SupertypeLoopChecker supertypeLoopsResolver) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(10);
        }
        if (annotations == null) {
            $$$reportNull$$$0(11);
        }
        if (variance == null) {
            $$$reportNull$$$0(12);
        }
        if (name == null) {
            $$$reportNull$$$0(13);
        }
        if (source == null) {
            $$$reportNull$$$0(14);
        }
        if (supertypeLoopsResolver == null) {
            $$$reportNull$$$0(15);
        }
        return new TypeParameterDescriptorImpl(containingDeclaration, annotations, reified, variance, name, index, source, reportCycleError, supertypeLoopsResolver);
    }
    
    private TypeParameterDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean reified, @NotNull final Variance variance, @NotNull final Name name, final int index, @NotNull final SourceElement source, @Nullable final Function1<KotlinType, Void> reportCycleError, @NotNull final SupertypeLoopChecker supertypeLoopsChecker) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(16);
        }
        if (annotations == null) {
            $$$reportNull$$$0(17);
        }
        if (variance == null) {
            $$$reportNull$$$0(18);
        }
        if (name == null) {
            $$$reportNull$$$0(19);
        }
        if (source == null) {
            $$$reportNull$$$0(20);
        }
        if (supertypeLoopsChecker == null) {
            $$$reportNull$$$0(21);
        }
        super(LockBasedStorageManager.NO_LOCKS, containingDeclaration, annotations, name, variance, reified, index, source, supertypeLoopsChecker);
        this.upperBounds = new ArrayList<KotlinType>(1);
        this.initialized = false;
        this.reportCycleError = reportCycleError;
    }
    
    private void checkInitialized() {
        if (!this.initialized) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + this.nameForAssertions());
        }
    }
    
    private void checkUninitialized() {
        if (this.initialized) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + this.nameForAssertions());
        }
    }
    
    private String nameForAssertions() {
        return this.getName() + " declared in " + DescriptorUtils.getFqName(this.getContainingDeclaration());
    }
    
    public void setInitialized() {
        this.checkUninitialized();
        this.initialized = true;
    }
    
    public void addUpperBound(@NotNull final KotlinType bound) {
        if (bound == null) {
            $$$reportNull$$$0(22);
        }
        this.checkUninitialized();
        this.doAddUpperBound(bound);
    }
    
    private void doAddUpperBound(final KotlinType bound) {
        if (KotlinTypeKt.isError(bound)) {
            return;
        }
        this.upperBounds.add(bound);
    }
    
    @Override
    protected void reportSupertypeLoopError(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(23);
        }
        if (this.reportCycleError == null) {
            return;
        }
        this.reportCycleError.invoke(type);
    }
    
    @NotNull
    @Override
    protected List<KotlinType> resolveUpperBounds() {
        this.checkInitialized();
        final List<KotlinType> upperBounds = this.upperBounds;
        if (upperBounds == null) {
            $$$reportNull$$$0(24);
        }
        return upperBounds;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  24 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 6:
            case 11:
            case 17: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 7:
            case 12:
            case 18: {
                array[0] = "variance";
                break;
            }
            case 3:
            case 8:
            case 13:
            case 19: {
                array[0] = "name";
                break;
            }
            case 4:
            case 24: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            }
            case 9:
            case 14:
            case 20: {
                array[0] = "source";
                break;
            }
            case 15: {
                array[0] = "supertypeLoopsResolver";
                break;
            }
            case 21: {
                array[0] = "supertypeLoopsChecker";
                break;
            }
            case 22: {
                array[0] = "bound";
                break;
            }
            case 23: {
                array[0] = "type";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            }
            case 4: {
                array[1] = "createWithDefaultBound";
                break;
            }
            case 24: {
                array[1] = "resolveUpperBounds";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "createWithDefaultBound";
                break;
            }
            case 4:
            case 24: {
                break;
            }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15: {
                array[2] = "createForFurtherModification";
                break;
            }
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21: {
                array[2] = "<init>";
                break;
            }
            case 22: {
                array[2] = "addUpperBound";
                break;
            }
            case 23: {
                array[2] = "reportSupertypeLoopError";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  24 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  24 -> new IllegalStateException(format);
        };
    }
}
