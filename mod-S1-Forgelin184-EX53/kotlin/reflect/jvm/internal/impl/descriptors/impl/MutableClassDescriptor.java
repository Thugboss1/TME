// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;

public class MutableClassDescriptor extends ClassDescriptorBase
{
    private final ClassKind kind;
    private final boolean isInner;
    private Modality modality;
    private Visibility visibility;
    private TypeConstructor typeConstructor;
    private List<TypeParameterDescriptor> typeParameters;
    private final Collection<KotlinType> supertypes;
    private final StorageManager storageManager;
    
    public MutableClassDescriptor(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final ClassKind kind, final boolean isInner, final boolean isExternal, @NotNull final Name name, @NotNull final SourceElement source, @NotNull final StorageManager storageManager) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (kind == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        if (storageManager == null) {
            $$$reportNull$$$0(4);
        }
        super(storageManager, containingDeclaration, name, source, isExternal);
        this.supertypes = new ArrayList<KotlinType>();
        this.storageManager = storageManager;
        assert kind != ClassKind.OBJECT : "Fix isCompanionObject()";
        this.kind = kind;
        this.isInner = isInner;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations empty = Annotations.Companion.getEMPTY();
        if (empty == null) {
            $$$reportNull$$$0(5);
        }
        return empty;
    }
    
    public void setModality(@NotNull final Modality modality) {
        if (modality == null) {
            $$$reportNull$$$0(6);
        }
        assert modality != Modality.SEALED : "Implement getSealedSubclasses() for this class: " + this.getClass();
        this.modality = modality;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(7);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(8);
        }
        return kind;
    }
    
    public void setVisibility(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(9);
        }
        this.visibility = visibility;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        return visibility;
    }
    
    @Override
    public boolean isInner() {
        return this.isInner;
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
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.typeConstructor;
        if (typeConstructor == null) {
            $$$reportNull$$$0(11);
        }
        return typeConstructor;
    }
    
    @NotNull
    @Override
    public Set<ClassConstructorDescriptor> getConstructors() {
        final Set<Object> emptySet = (Set<Object>)Collections.emptySet();
        if (emptySet == null) {
            $$$reportNull$$$0(13);
        }
        return (Set<ClassConstructorDescriptor>)emptySet;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    public void setTypeParameterDescriptors(@NotNull final List<TypeParameterDescriptor> typeParameters) {
        if (typeParameters == null) {
            $$$reportNull$$$0(14);
        }
        if (this.typeParameters != null) {
            throw new IllegalStateException("Type parameters are already set for " + this.getName());
        }
        this.typeParameters = new ArrayList<TypeParameterDescriptor>(typeParameters);
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        final List<TypeParameterDescriptor> typeParameters = this.typeParameters;
        if (typeParameters == null) {
            $$$reportNull$$$0(15);
        }
        return typeParameters;
    }
    
    public void createTypeConstructor() {
        assert this.typeConstructor == null : this.typeConstructor;
        this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeParameters, this.supertypes, this.storageManager);
        for (final FunctionDescriptor functionDescriptor : this.getConstructors()) {
            ((ClassConstructorDescriptorImpl)functionDescriptor).setReturnType(this.getDefaultType());
        }
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope.Empty instance = MemberScope.Empty.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(16);
        }
        return instance;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope.Empty instance = MemberScope.Empty.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(17);
        }
        return instance;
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
    
    @Override
    public String toString() {
        return DeclarationDescriptorImpl.toString(this);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 5,  7,  8,  10,  11,  13,  15,  16,  17,  
                 18 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "kind";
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
                array[0] = "storageManager";
                break;
            }
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            }
            case 6: {
                array[0] = "modality";
                break;
            }
            case 9: {
                array[0] = "visibility";
                break;
            }
            case 12: {
                array[0] = "supertype";
                break;
            }
            case 14: {
                array[0] = "typeParameters";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            }
            case 5: {
                array[1] = "getAnnotations";
                break;
            }
            case 7: {
                array[1] = "getModality";
                break;
            }
            case 8: {
                array[1] = "getKind";
                break;
            }
            case 10: {
                array[1] = "getVisibility";
                break;
            }
            case 11: {
                array[1] = "getTypeConstructor";
                break;
            }
            case 13: {
                array[1] = "getConstructors";
                break;
            }
            case 15: {
                array[1] = "getDeclaredTypeParameters";
                break;
            }
            case 16: {
                array[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 17: {
                array[1] = "getStaticScope";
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
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18: {
                break;
            }
            case 6: {
                array[2] = "setModality";
                break;
            }
            case 9: {
                array[2] = "setVisibility";
                break;
            }
            case 12: {
                array[2] = "addSupertype";
                break;
            }
            case 14: {
                array[2] = "setTypeParameterDescriptors";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 5,  7,  8,  10,  11,  13,  15,  16,  17,  
                 18 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 5,  7,  8,  10,  11,  13,  15,  16,  17,  
                 18 -> new IllegalStateException(format);
        };
    }
}
