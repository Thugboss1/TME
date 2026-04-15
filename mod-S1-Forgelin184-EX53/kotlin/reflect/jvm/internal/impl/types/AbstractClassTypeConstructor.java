// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import java.util.Collections;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor
{
    private int hashCode;
    
    public AbstractClassTypeConstructor(@NotNull final StorageManager storageManager) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        super(storageManager);
        this.hashCode = 0;
    }
    
    @Override
    public final int hashCode() {
        int currentHashCode = this.hashCode;
        if (currentHashCode != 0) {
            return currentHashCode;
        }
        final ClassifierDescriptor descriptor = this.getDeclarationDescriptor();
        if (hasMeaningfulFqName(descriptor)) {
            currentHashCode = DescriptorUtils.getFqName(descriptor).hashCode();
        }
        else {
            currentHashCode = System.identityHashCode(this);
        }
        return this.hashCode = currentHashCode;
    }
    
    @NotNull
    @Override
    public abstract ClassDescriptor getDeclarationDescriptor();
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
        if (builtIns == null) {
            $$$reportNull$$$0(1);
        }
        return builtIns;
    }
    
    @Override
    public final boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeConstructor)) {
            return false;
        }
        if (other.hashCode() != this.hashCode()) {
            return false;
        }
        if (((TypeConstructor)other).getParameters().size() != this.getParameters().size()) {
            return false;
        }
        final ClassifierDescriptor myDescriptor = this.getDeclarationDescriptor();
        final ClassifierDescriptor otherDescriptor = ((TypeConstructor)other).getDeclarationDescriptor();
        return hasMeaningfulFqName(myDescriptor) && (otherDescriptor == null || hasMeaningfulFqName(otherDescriptor)) && otherDescriptor instanceof ClassDescriptor && areFqNamesEqual((ClassDescriptor)myDescriptor, (ClassDescriptor)otherDescriptor);
    }
    
    private static boolean areFqNamesEqual(final ClassDescriptor first, final ClassDescriptor second) {
        if (!first.getName().equals(second.getName())) {
            return false;
        }
        for (DeclarationDescriptor a = first.getContainingDeclaration(), b = second.getContainingDeclaration(); a != null && b != null; a = a.getContainingDeclaration(), b = b.getContainingDeclaration()) {
            if (a instanceof ModuleDescriptor) {
                return b instanceof ModuleDescriptor;
            }
            if (b instanceof ModuleDescriptor) {
                return false;
            }
            if (a instanceof PackageFragmentDescriptor) {
                return b instanceof PackageFragmentDescriptor && ((PackageFragmentDescriptor)a).getFqName().equals(((PackageFragmentDescriptor)b).getFqName());
            }
            if (b instanceof PackageFragmentDescriptor) {
                return false;
            }
            if (!a.getName().equals(b.getName())) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean hasMeaningfulFqName(@NotNull final ClassifierDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(2);
        }
        return !ErrorUtils.isError(descriptor) && !DescriptorUtils.isLocal(descriptor);
    }
    
    @NotNull
    @Override
    protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(final boolean useCompanions) {
        final DeclarationDescriptor containingDeclaration = this.getDeclarationDescriptor().getContainingDeclaration();
        if (!(containingDeclaration instanceof ClassDescriptor)) {
            final List<Object> emptyList = Collections.emptyList();
            if (emptyList == null) {
                $$$reportNull$$$0(3);
            }
            return (Collection<KotlinType>)emptyList;
        }
        final Collection<KotlinType> additionalNeighbours = new SmartList<KotlinType>();
        final ClassDescriptor containingClassDescriptor = (ClassDescriptor)containingDeclaration;
        additionalNeighbours.add(containingClassDescriptor.getDefaultType());
        final ClassDescriptor companion = containingClassDescriptor.getCompanionObjectDescriptor();
        if (useCompanions && companion != null) {
            additionalNeighbours.add(companion.getDefaultType());
        }
        final Collection<KotlinType> collection = additionalNeighbours;
        if (collection == null) {
            $$$reportNull$$$0(4);
        }
        return collection;
    }
    
    @Nullable
    @Override
    protected KotlinType defaultSupertypeIfEmpty() {
        if (KotlinBuiltIns.isSpecialClassWithNoSupertypes(this.getDeclarationDescriptor())) {
            return null;
        }
        return this.getBuiltIns().getAnyType();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  3,  4 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "storageManager";
                break;
            }
            case 1:
            case 3:
            case 4: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
                break;
            }
            case 2: {
                array[0] = "descriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
                break;
            }
            case 1: {
                array[1] = "getBuiltIns";
                break;
            }
            case 3:
            case 4: {
                array[1] = "getAdditionalNeighboursInSupertypeGraph";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 1:
            case 3:
            case 4: {
                break;
            }
            case 2: {
                array[2] = "hasMeaningfulFqName";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  3,  4 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 1,  3,  4 -> new IllegalStateException(format);
        };
    }
}
