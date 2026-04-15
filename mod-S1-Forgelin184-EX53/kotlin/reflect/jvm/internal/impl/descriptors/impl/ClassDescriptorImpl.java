// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;

public class ClassDescriptorImpl extends ClassDescriptorBase
{
    private final Modality modality;
    private final ClassKind kind;
    private final TypeConstructor typeConstructor;
    private MemberScope unsubstitutedMemberScope;
    private Set<ClassConstructorDescriptor> constructors;
    private ClassConstructorDescriptor primaryConstructor;
    
    public ClassDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Name name, @NotNull final Modality modality, @NotNull final ClassKind kind, @NotNull final Collection<KotlinType> supertypes, @NotNull final SourceElement source, final boolean isExternal, @NotNull final StorageManager storageManager) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        if (modality == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (supertypes == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (storageManager == null) {
            $$$reportNull$$$0(6);
        }
        super(storageManager, containingDeclaration, name, source, isExternal);
        assert modality != Modality.SEALED : "Implement getSealedSubclasses() for this class: " + this.getClass();
        this.modality = modality;
        this.kind = kind;
        this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), supertypes, storageManager);
    }
    
    public final void initialize(@NotNull final MemberScope unsubstitutedMemberScope, @NotNull final Set<ClassConstructorDescriptor> constructors, @Nullable final ClassConstructorDescriptor primaryConstructor) {
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(7);
        }
        if (constructors == null) {
            $$$reportNull$$$0(8);
        }
        this.unsubstitutedMemberScope = unsubstitutedMemberScope;
        this.constructors = constructors;
        this.primaryConstructor = primaryConstructor;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations empty = Annotations.Companion.getEMPTY();
        if (empty == null) {
            $$$reportNull$$$0(9);
        }
        return empty;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.typeConstructor;
        if (typeConstructor == null) {
            $$$reportNull$$$0(10);
        }
        return typeConstructor;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        final Set<ClassConstructorDescriptor> constructors = this.constructors;
        if (constructors == null) {
            $$$reportNull$$$0(11);
        }
        return constructors;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope unsubstitutedMemberScope = this.unsubstitutedMemberScope;
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(12);
        }
        return unsubstitutedMemberScope;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope.Empty instance = MemberScope.Empty.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(13);
        }
        return instance;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(14);
        }
        return kind;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.primaryConstructor;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(15);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility public1 = Visibilities.PUBLIC;
        if (public1 == null) {
            $$$reportNull$$$0(16);
        }
        return public1;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isInner() {
        return false;
    }
    
    @Override
    public String toString() {
        return "class " + this.getName();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(17);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        final List<Object> emptyList = Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(18);
        }
        return (Collection<ClassDescriptor>)emptyList;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 9,  10,  11,  12,  13,  14,  15,  16,  
                 17,  18 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "name";
                break;
            }
            case 2: {
                array[0] = "modality";
                break;
            }
            case 3: {
                array[0] = "kind";
                break;
            }
            case 4: {
                array[0] = "supertypes";
                break;
            }
            case 5: {
                array[0] = "source";
                break;
            }
            case 6: {
                array[0] = "storageManager";
                break;
            }
            case 7: {
                array[0] = "unsubstitutedMemberScope";
                break;
            }
            case 8: {
                array[0] = "constructors";
                break;
            }
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            }
            case 9: {
                array[1] = "getAnnotations";
                break;
            }
            case 10: {
                array[1] = "getTypeConstructor";
                break;
            }
            case 11: {
                array[1] = "getConstructors";
                break;
            }
            case 12: {
                array[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 13: {
                array[1] = "getStaticScope";
                break;
            }
            case 14: {
                array[1] = "getKind";
                break;
            }
            case 15: {
                array[1] = "getModality";
                break;
            }
            case 16: {
                array[1] = "getVisibility";
                break;
            }
            case 17: {
                array[1] = "getDeclaredTypeParameters";
                break;
            }
            case 18: {
                array[1] = "getSealedSubclasses";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 7:
            case 8: {
                array[2] = "initialize";
                break;
            }
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 9,  10,  11,  12,  13,  14,  15,  16,  
                 17,  18 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 9,  10,  11,  12,  13,  14,  15,  16,  
                 17,  18 -> new IllegalStateException(format);
        };
    }
}
