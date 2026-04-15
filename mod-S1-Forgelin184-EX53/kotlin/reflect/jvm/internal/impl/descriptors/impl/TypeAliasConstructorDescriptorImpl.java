// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.jvm.functions.Function0;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.KProperty;

public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor
{
    @Nullable
    private final NullableLazyValue withDispatchReceiver$delegate;
    @NotNull
    private ClassConstructorDescriptor underlyingConstructorDescriptor;
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final TypeAliasDescriptor typeAliasDescriptor;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;")) };
        Companion = new Companion(null);
    }
    
    @NotNull
    @Override
    public ClassConstructorDescriptor getUnderlyingConstructorDescriptor() {
        return this.underlyingConstructorDescriptor;
    }
    
    @Override
    public boolean isPrimary() {
        return this.getUnderlyingConstructorDescriptor().isPrimary();
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor getContainingDeclaration() {
        return this.getTypeAliasDescriptor();
    }
    
    @NotNull
    @Override
    public ClassDescriptor getConstructedClass() {
        final ClassDescriptor constructedClass = this.getUnderlyingConstructorDescriptor().getConstructedClass();
        Intrinsics.checkExpressionValueIsNotNull(constructedClass, "underlyingConstructorDescriptor.constructedClass");
        return constructedClass;
    }
    
    @NotNull
    @Override
    public KotlinType getReturnType() {
        final KotlinType returnType = super.getReturnType();
        if (returnType == null) {
            Intrinsics.throwNpe();
        }
        return returnType;
    }
    
    @NotNull
    @Override
    public TypeAliasConstructorDescriptor getOriginal() {
        final FunctionDescriptor original = super.getOriginal();
        if (original == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        }
        return (TypeAliasConstructorDescriptor)original;
    }
    
    @Nullable
    @Override
    public TypeAliasConstructorDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkParameterIsNotNull(substitutor, "substitutor");
        final FunctionDescriptor substitute = super.substitute(substitutor);
        if (substitute == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        }
        final TypeAliasConstructorDescriptorImpl substitutedTypeAliasConstructor = (TypeAliasConstructorDescriptorImpl)substitute;
        final TypeSubstitutor create = TypeSubstitutor.create(substitutedTypeAliasConstructor.getReturnType());
        Intrinsics.checkExpressionValueIsNotNull(create, "TypeSubstitutor.create(s\u2026asConstructor.returnType)");
        final TypeSubstitutor underlyingConstructorSubstitutor = create;
        final ClassConstructorDescriptor substitute2 = this.getUnderlyingConstructorDescriptor().getOriginal().substitute(underlyingConstructorSubstitutor);
        if (substitute2 != null) {
            final ClassConstructorDescriptor substitutedUnderlyingConstructor = substitute2;
            substitutedTypeAliasConstructor.underlyingConstructorDescriptor = substitutedUnderlyingConstructor;
            return substitutedTypeAliasConstructor;
        }
        return null;
    }
    
    @NotNull
    @Override
    public TypeAliasConstructorDescriptor copy(@NotNull final DeclarationDescriptor newOwner, @NotNull final Modality modality, @NotNull final Visibility visibility, @NotNull final Kind kind, final boolean copyOverrides) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(modality, "modality");
        Intrinsics.checkParameterIsNotNull(visibility, "visibility");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        final FunctionDescriptor build = (FunctionDescriptor)this.newCopyBuilder().setOwner(newOwner).setModality(modality).setVisibility(visibility).setKind(kind).setCopyOverrides(copyOverrides).build();
        if (build == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        }
        return (TypeAliasConstructorDescriptor)build;
    }
    
    @NotNull
    @Override
    protected TypeAliasConstructorDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(source, "source");
        final boolean b = kind == Kind.DECLARATION || kind == Kind.SYNTHESIZED;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Creating a type alias constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + newOwner + "\nkind: " + kind));
        }
        final boolean b2 = newName == null;
        if (_Assertions.ENABLED && !b2) {
            final int n2 = 0;
            throw new AssertionError((Object)("Renaming type alias constructor: " + this));
        }
        return new TypeAliasConstructorDescriptorImpl(this.storageManager, this.getTypeAliasDescriptor(), this.getUnderlyingConstructorDescriptor(), this, annotations, Kind.DECLARATION, source);
    }
    
    @NotNull
    public final StorageManager getStorageManager() {
        return this.storageManager;
    }
    
    @NotNull
    public TypeAliasDescriptor getTypeAliasDescriptor() {
        return this.typeAliasDescriptor;
    }
    
    private TypeAliasConstructorDescriptorImpl(final StorageManager storageManager, final TypeAliasDescriptor typeAliasDescriptor, final ClassConstructorDescriptor underlyingConstructorDescriptor, final TypeAliasConstructorDescriptor original, final Annotations annotations, final Kind kind, final SourceElement source) {
        super(typeAliasDescriptor, original, annotations, Name.special("<init>"), kind, source);
        this.storageManager = storageManager;
        this.typeAliasDescriptor = typeAliasDescriptor;
        this.setActual(this.getTypeAliasDescriptor().isActual());
        this.withDispatchReceiver$delegate = this.storageManager.createNullableLazyValue((Function0<?>)new TypeAliasConstructorDescriptorImpl$withDispatchReceiver.TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2(this, underlyingConstructorDescriptor));
        this.underlyingConstructorDescriptor = underlyingConstructorDescriptor;
    }
    
    public static final class Companion
    {
        private final TypeSubstitutor getTypeSubstitutorForUnderlyingClass(@NotNull final TypeAliasDescriptor $this$getTypeSubstitutorForUnderlyingClass) {
            if ($this$getTypeSubstitutorForUnderlyingClass.getClassDescriptor() == null) {
                return null;
            }
            return TypeSubstitutor.create($this$getTypeSubstitutorForUnderlyingClass.getExpandedType());
        }
        
        @Nullable
        public final TypeAliasConstructorDescriptor createIfAvailable(@NotNull final StorageManager storageManager, @NotNull final TypeAliasDescriptor typeAliasDescriptor, @NotNull final ClassConstructorDescriptor constructor) {
            Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
            Intrinsics.checkParameterIsNotNull(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            final TypeSubstitutor typeSubstitutorForUnderlyingClass = this.getTypeSubstitutorForUnderlyingClass(typeAliasDescriptor);
            if (typeSubstitutorForUnderlyingClass == null) {
                return null;
            }
            final TypeSubstitutor substitutorForUnderlyingClass = typeSubstitutorForUnderlyingClass;
            final ClassConstructorDescriptor substitute = constructor.substitute(substitutorForUnderlyingClass);
            if (substitute == null) {
                return null;
            }
            final ClassConstructorDescriptor underlyingConstructorDescriptor;
            final ClassConstructorDescriptor substitutedConstructor = underlyingConstructorDescriptor = substitute;
            final TypeAliasConstructorDescriptor original = null;
            final Annotations annotations = constructor.getAnnotations();
            final CallableMemberDescriptor.Kind kind = constructor.getKind();
            Intrinsics.checkExpressionValueIsNotNull(kind, "constructor.kind");
            final SourceElement source = typeAliasDescriptor.getSource();
            Intrinsics.checkExpressionValueIsNotNull(source, "typeAliasDescriptor.source");
            final TypeAliasConstructorDescriptorImpl typeAliasConstructor = new TypeAliasConstructorDescriptorImpl(storageManager, typeAliasDescriptor, underlyingConstructorDescriptor, original, annotations, kind, source, null);
            final List<ValueParameterDescriptor> substitutedValueParameters = FunctionDescriptorImpl.getSubstitutedValueParameters(typeAliasConstructor, constructor.getValueParameters(), substitutorForUnderlyingClass);
            if (substitutedValueParameters != null) {
                Intrinsics.checkExpressionValueIsNotNull(substitutedValueParameters, "FunctionDescriptorImpl.g\u2026         ) ?: return null");
                final List valueParameters = substitutedValueParameters;
                final SimpleType lowerIfFlexible = FlexibleTypesKt.lowerIfFlexible(substitutedConstructor.getReturnType().unwrap());
                final SimpleType defaultType = typeAliasDescriptor.getDefaultType();
                Intrinsics.checkExpressionValueIsNotNull(defaultType, "typeAliasDescriptor.defaultType");
                final SimpleType returnType = SpecialTypesKt.withAbbreviation(lowerIfFlexible, defaultType);
                final ReceiverParameterDescriptor dispatchReceiverParameter = constructor.getDispatchReceiverParameter();
                ReceiverParameterDescriptor extensionReceiverParameterForCallable;
                if (dispatchReceiverParameter != null) {
                    final ReceiverParameterDescriptor it = dispatchReceiverParameter;
                    final int n = 0;
                    final CallableDescriptor owner = typeAliasConstructor;
                    final TypeSubstitutor typeSubstitutor = substitutorForUnderlyingClass;
                    final ReceiverParameterDescriptor value = it;
                    Intrinsics.checkExpressionValueIsNotNull(value, "it");
                    extensionReceiverParameterForCallable = DescriptorFactory.createExtensionReceiverParameterForCallable(owner, typeSubstitutor.safeSubstitute(value.getType(), Variance.INVARIANT), Annotations.Companion.getEMPTY());
                }
                else {
                    extensionReceiverParameterForCallable = null;
                }
                final ReceiverParameterDescriptor receiverParameter = extensionReceiverParameterForCallable;
                typeAliasConstructor.initialize(receiverParameter, null, typeAliasDescriptor.getDeclaredTypeParameters(), valueParameters, returnType, Modality.FINAL, typeAliasDescriptor.getVisibility());
                return typeAliasConstructor;
            }
            return null;
        }
        
        private Companion() {
        }
    }
}
