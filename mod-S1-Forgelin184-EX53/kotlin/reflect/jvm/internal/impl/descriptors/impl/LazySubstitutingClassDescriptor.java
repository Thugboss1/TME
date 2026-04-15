// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public class LazySubstitutingClassDescriptor implements ClassDescriptor
{
    private final ClassDescriptor original;
    private final TypeSubstitutor originalSubstitutor;
    private TypeSubstitutor newSubstitutor;
    private List<TypeParameterDescriptor> typeConstructorParameters;
    private List<TypeParameterDescriptor> declaredTypeParameters;
    private TypeConstructor typeConstructor;
    
    public LazySubstitutingClassDescriptor(final ClassDescriptor descriptor, final TypeSubstitutor substitutor) {
        this.original = descriptor;
        this.originalSubstitutor = substitutor;
    }
    
    private TypeSubstitutor getSubstitutor() {
        if (this.newSubstitutor == null) {
            if (this.originalSubstitutor.isEmpty()) {
                this.newSubstitutor = this.originalSubstitutor;
            }
            else {
                final List<TypeParameterDescriptor> originalTypeParameters = this.original.getTypeConstructor().getParameters();
                this.typeConstructorParameters = new ArrayList<TypeParameterDescriptor>(originalTypeParameters.size());
                this.newSubstitutor = DescriptorSubstitutor.substituteTypeParameters(originalTypeParameters, this.originalSubstitutor.getSubstitution(), this, this.typeConstructorParameters);
                this.declaredTypeParameters = CollectionsKt___CollectionsKt.filter((Iterable<? extends TypeParameterDescriptor>)this.typeConstructorParameters, (Function1<? super TypeParameterDescriptor, Boolean>)new Function1<TypeParameterDescriptor, Boolean>() {
                    @Override
                    public Boolean invoke(final TypeParameterDescriptor descriptor) {
                        return !descriptor.isCapturedFromOuterDeclaration();
                    }
                });
            }
        }
        return this.newSubstitutor;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor originalTypeConstructor = this.original.getTypeConstructor();
        if (this.originalSubstitutor.isEmpty()) {
            final TypeConstructor typeConstructor = originalTypeConstructor;
            if (typeConstructor == null) {
                $$$reportNull$$$0(0);
            }
            return typeConstructor;
        }
        if (this.typeConstructor == null) {
            final TypeSubstitutor substitutor = this.getSubstitutor();
            final Collection<KotlinType> originalSupertypes = originalTypeConstructor.getSupertypes();
            final Collection<KotlinType> supertypes = new ArrayList<KotlinType>(originalSupertypes.size());
            for (final KotlinType supertype : originalSupertypes) {
                supertypes.add(substitutor.substitute(supertype, Variance.INVARIANT));
            }
            this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeConstructorParameters, supertypes, LockBasedStorageManager.NO_LOCKS);
        }
        final TypeConstructor typeConstructor2 = this.typeConstructor;
        if (typeConstructor2 == null) {
            $$$reportNull$$$0(1);
        }
        return typeConstructor2;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(4);
        }
        final MemberScope memberScope = this.original.getMemberScope(typeSubstitution);
        if (this.originalSubstitutor.isEmpty()) {
            final MemberScope memberScope2 = memberScope;
            if (memberScope2 == null) {
                $$$reportNull$$$0(5);
            }
            return memberScope2;
        }
        return new SubstitutingScope(memberScope, this.getSubstitutor());
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope memberScope = this.original.getUnsubstitutedMemberScope();
        if (this.originalSubstitutor.isEmpty()) {
            final MemberScope memberScope2 = memberScope;
            if (memberScope2 == null) {
                $$$reportNull$$$0(6);
            }
            return memberScope2;
        }
        return new SubstitutingScope(memberScope, this.getSubstitutor());
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope staticScope = this.original.getStaticScope();
        if (staticScope == null) {
            $$$reportNull$$$0(7);
        }
        return staticScope;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final List<TypeProjection> typeProjections = TypeUtils.getDefaultTypeProjections(this.getTypeConstructor().getParameters());
        final SimpleType simpleNotNullType = KotlinTypeFactory.simpleNotNullType(this.getAnnotations(), this, typeProjections);
        if (simpleNotNullType == null) {
            $$$reportNull$$$0(8);
        }
        return simpleNotNullType;
    }
    
    @NotNull
    @Override
    public ReceiverParameterDescriptor getThisAsReceiverParameter() {
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        final Collection<ClassConstructorDescriptor> originalConstructors = this.original.getConstructors();
        final Collection<ClassConstructorDescriptor> result = new ArrayList<ClassConstructorDescriptor>(originalConstructors.size());
        for (final ClassConstructorDescriptor constructor : originalConstructors) {
            final ClassConstructorDescriptor copy = (ClassConstructorDescriptor)constructor.newCopyBuilder().setOriginal(constructor.getOriginal()).setModality(constructor.getModality()).setVisibility(constructor.getVisibility()).setKind(constructor.getKind()).setCopyOverrides(false).build();
            result.add(copy.substitute(this.getSubstitutor()));
        }
        final Collection<ClassConstructorDescriptor> collection = result;
        if (collection == null) {
            $$$reportNull$$$0(9);
        }
        return collection;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations annotations = this.original.getAnnotations();
        if (annotations == null) {
            $$$reportNull$$$0(10);
        }
        return annotations;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.original.getName();
        if (name == null) {
            $$$reportNull$$$0(11);
        }
        return name;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getOriginal() {
        final ClassDescriptor original = this.original.getOriginal();
        if (original == null) {
            $$$reportNull$$$0(12);
        }
        return original;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.original.getContainingDeclaration();
        if (containingDeclaration == null) {
            $$$reportNull$$$0(13);
        }
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public ClassDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(14);
        }
        if (substitutor.isEmpty()) {
            if (this == null) {
                $$$reportNull$$$0(15);
            }
            return this;
        }
        return new LazySubstitutingClassDescriptor(this, TypeSubstitutor.createChainedSubstitutor(substitutor.getSubstitution(), this.getSubstitutor().getSubstitution()));
    }
    
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return this.original.getCompanionObjectDescriptor();
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind kind = this.original.getKind();
        if (kind == null) {
            $$$reportNull$$$0(16);
        }
        return kind;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.original.getModality();
        if (modality == null) {
            $$$reportNull$$$0(17);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility visibility = this.original.getVisibility();
        if (visibility == null) {
            $$$reportNull$$$0(18);
        }
        return visibility;
    }
    
    @Override
    public boolean isInner() {
        return this.original.isInner();
    }
    
    @Override
    public boolean isData() {
        return this.original.isData();
    }
    
    @Override
    public boolean isInline() {
        return this.original.isInline();
    }
    
    @Override
    public boolean isExternal() {
        return this.original.isExternal();
    }
    
    @Override
    public boolean isCompanionObject() {
        return this.original.isCompanionObject();
    }
    
    @Override
    public boolean isExpect() {
        return this.original.isExpect();
    }
    
    @Override
    public boolean isActual() {
        return this.original.isActual();
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitClassDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        final MemberScope unsubstitutedInnerClassesScope = this.original.getUnsubstitutedInnerClassesScope();
        if (unsubstitutedInnerClassesScope == null) {
            $$$reportNull$$$0(19);
        }
        return unsubstitutedInnerClassesScope;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.original.getUnsubstitutedPrimaryConstructor();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        if (no_SOURCE == null) {
            $$$reportNull$$$0(20);
        }
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        this.getSubstitutor();
        final List<TypeParameterDescriptor> declaredTypeParameters = this.declaredTypeParameters;
        if (declaredTypeParameters == null) {
            $$$reportNull$$$0(21);
        }
        return declaredTypeParameters;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        final Collection<ClassDescriptor> sealedSubclasses = this.original.getSealedSubclasses();
        if (sealedSubclasses == null) {
            $$$reportNull$$$0(22);
        }
        return sealedSubclasses;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 2;
            case 2,  4,  14 -> 3;
        }];
        switch (n) {
            default: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            }
            case 2: {
                array[0] = "typeArguments";
                break;
            }
            case 4: {
                array[0] = "typeSubstitution";
                break;
            }
            case 14: {
                array[0] = "substitutor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "getTypeConstructor";
                break;
            }
            case 2:
            case 4:
            case 14: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            }
            case 3:
            case 5: {
                array[1] = "getMemberScope";
                break;
            }
            case 6: {
                array[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 7: {
                array[1] = "getStaticScope";
                break;
            }
            case 8: {
                array[1] = "getDefaultType";
                break;
            }
            case 9: {
                array[1] = "getConstructors";
                break;
            }
            case 10: {
                array[1] = "getAnnotations";
                break;
            }
            case 11: {
                array[1] = "getName";
                break;
            }
            case 12: {
                array[1] = "getOriginal";
                break;
            }
            case 13: {
                array[1] = "getContainingDeclaration";
                break;
            }
            case 15: {
                array[1] = "substitute";
                break;
            }
            case 16: {
                array[1] = "getKind";
                break;
            }
            case 17: {
                array[1] = "getModality";
                break;
            }
            case 18: {
                array[1] = "getVisibility";
                break;
            }
            case 19: {
                array[1] = "getUnsubstitutedInnerClassesScope";
                break;
            }
            case 20: {
                array[1] = "getSource";
                break;
            }
            case 21: {
                array[1] = "getDeclaredTypeParameters";
                break;
            }
            case 22: {
                array[1] = "getSealedSubclasses";
                break;
            }
        }
        switch (n) {
            case 2:
            case 4: {
                array[2] = "getMemberScope";
                break;
            }
            case 14: {
                array[2] = "substitute";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "@NotNull method %s.%s must not return null";
            case 2,  4,  14 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        }, array);
        throw switch (n) {
            default -> new IllegalStateException(format);
            case 2,  4,  14 -> new IllegalArgumentException(format);
        };
    }
}
