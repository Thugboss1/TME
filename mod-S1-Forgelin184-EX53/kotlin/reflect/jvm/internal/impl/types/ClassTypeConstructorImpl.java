// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import java.util.Collections;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor
{
    private final ClassDescriptor classDescriptor;
    private final List<TypeParameterDescriptor> parameters;
    private final Collection<KotlinType> supertypes;
    
    public ClassTypeConstructorImpl(@NotNull final ClassDescriptor classDescriptor, @NotNull final List<? extends TypeParameterDescriptor> parameters, @NotNull final Collection<KotlinType> supertypes, @NotNull final StorageManager storageManager) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (parameters == null) {
            $$$reportNull$$$0(1);
        }
        if (supertypes == null) {
            $$$reportNull$$$0(2);
        }
        if (storageManager == null) {
            $$$reportNull$$$0(3);
        }
        super(storageManager);
        this.classDescriptor = classDescriptor;
        this.parameters = Collections.unmodifiableList((List<? extends TypeParameterDescriptor>)new ArrayList<TypeParameterDescriptor>(parameters));
        this.supertypes = Collections.unmodifiableCollection((Collection<? extends KotlinType>)supertypes);
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        final List<TypeParameterDescriptor> parameters = this.parameters;
        if (parameters == null) {
            $$$reportNull$$$0(4);
        }
        return parameters;
    }
    
    @Override
    public String toString() {
        return DescriptorUtils.getFqName(this.classDescriptor).asString();
    }
    
    @Override
    public boolean isDenotable() {
        return true;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getDeclarationDescriptor() {
        final ClassDescriptor classDescriptor = this.classDescriptor;
        if (classDescriptor == null) {
            $$$reportNull$$$0(5);
        }
        return classDescriptor;
    }
    
    @NotNull
    @Override
    protected Collection<KotlinType> computeSupertypes() {
        final Collection<KotlinType> supertypes = this.supertypes;
        if (supertypes == null) {
            $$$reportNull$$$0(6);
        }
        return supertypes;
    }
    
    @NotNull
    @Override
    protected SupertypeLoopChecker getSupertypeLoopChecker() {
        final SupertypeLoopChecker.EMPTY instance = SupertypeLoopChecker.EMPTY.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(7);
        }
        return instance;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  5,  6,  7 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "classDescriptor";
                break;
            }
            case 1: {
                array[0] = "parameters";
                break;
            }
            case 2: {
                array[0] = "supertypes";
                break;
            }
            case 3: {
                array[0] = "storageManager";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            }
            case 4: {
                array[1] = "getParameters";
                break;
            }
            case 5: {
                array[1] = "getDeclarationDescriptor";
                break;
            }
            case 6: {
                array[1] = "computeSupertypes";
                break;
            }
            case 7: {
                array[1] = "getSupertypeLoopChecker";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  6,  7 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  5,  6,  7 -> new IllegalStateException(format);
        };
    }
}
