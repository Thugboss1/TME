// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor
{
    private final Modality modality;
    private Visibility visibility;
    private Collection<? extends PropertyDescriptor> overriddenProperties;
    private final PropertyDescriptor original;
    private final CallableMemberDescriptor.Kind kind;
    private final boolean lateInit;
    private final boolean isConst;
    private final boolean isExpect;
    private final boolean isActual;
    private final boolean isExternal;
    private final boolean isDelegated;
    private ReceiverParameterDescriptor dispatchReceiverParameter;
    private ReceiverParameterDescriptor extensionReceiverParameter;
    private List<TypeParameterDescriptor> typeParameters;
    private PropertyGetterDescriptorImpl getter;
    private PropertySetterDescriptor setter;
    private boolean setterProjectedOut;
    private FieldDescriptor backingField;
    private FieldDescriptor delegateField;
    
    protected PropertyDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final PropertyDescriptor original, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isVar, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source, final boolean lateInit, final boolean isConst, final boolean isExpect, final boolean isActual, final boolean isExternal, final boolean isDelegated) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (modality == null) {
            $$$reportNull$$$0(2);
        }
        if (visibility == null) {
            $$$reportNull$$$0(3);
        }
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        if (kind == null) {
            $$$reportNull$$$0(5);
        }
        if (source == null) {
            $$$reportNull$$$0(6);
        }
        super(containingDeclaration, annotations, name, null, isVar, source);
        this.overriddenProperties = null;
        this.modality = modality;
        this.visibility = visibility;
        this.original = ((original == null) ? this : original);
        this.kind = kind;
        this.lateInit = lateInit;
        this.isConst = isConst;
        this.isExpect = isExpect;
        this.isActual = isActual;
        this.isExternal = isExternal;
        this.isDelegated = isDelegated;
    }
    
    @NotNull
    public static PropertyDescriptorImpl create(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isVar, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source, final boolean lateInit, final boolean isConst, final boolean isExpect, final boolean isActual, final boolean isExternal, final boolean isDelegated) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(7);
        }
        if (annotations == null) {
            $$$reportNull$$$0(8);
        }
        if (modality == null) {
            $$$reportNull$$$0(9);
        }
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (name == null) {
            $$$reportNull$$$0(11);
        }
        if (kind == null) {
            $$$reportNull$$$0(12);
        }
        if (source == null) {
            $$$reportNull$$$0(13);
        }
        return new PropertyDescriptorImpl(containingDeclaration, null, annotations, modality, visibility, isVar, name, kind, source, lateInit, isConst, isExpect, isActual, isExternal, isDelegated);
    }
    
    public void setType(@NotNull final KotlinType outType, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @Nullable final ReceiverParameterDescriptor extensionReceiverParameter) {
        if (outType == null) {
            $$$reportNull$$$0(14);
        }
        if (typeParameters == null) {
            $$$reportNull$$$0(15);
        }
        this.setOutType(outType);
        this.typeParameters = new ArrayList<TypeParameterDescriptor>(typeParameters);
        this.extensionReceiverParameter = extensionReceiverParameter;
        this.dispatchReceiverParameter = dispatchReceiverParameter;
    }
    
    public void initialize(@Nullable final PropertyGetterDescriptorImpl getter, @Nullable final PropertySetterDescriptor setter) {
        this.initialize(getter, setter, null, null);
    }
    
    public void initialize(@Nullable final PropertyGetterDescriptorImpl getter, @Nullable final PropertySetterDescriptor setter, @Nullable final FieldDescriptor backingField, @Nullable final FieldDescriptor delegateField) {
        this.getter = getter;
        this.setter = setter;
        this.backingField = backingField;
        this.delegateField = delegateField;
    }
    
    public void setSetterProjectedOut(final boolean setterProjectedOut) {
        this.setterProjectedOut = setterProjectedOut;
    }
    
    public void setVisibility(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(16);
        }
        this.visibility = visibility;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<TypeParameterDescriptor> typeParameters = this.typeParameters;
        if (typeParameters == null) {
            $$$reportNull$$$0(17);
        }
        return typeParameters;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return this.extensionReceiverParameter;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return this.dispatchReceiverParameter;
    }
    
    @NotNull
    @Override
    public KotlinType getReturnType() {
        final KotlinType type = this.getType();
        if (type == null) {
            $$$reportNull$$$0(18);
        }
        return type;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(19);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(20);
        }
        return visibility;
    }
    
    @Nullable
    @Override
    public PropertyGetterDescriptorImpl getGetter() {
        return this.getter;
    }
    
    @Nullable
    @Override
    public PropertySetterDescriptor getSetter() {
        return this.setter;
    }
    
    public boolean isSetterProjectedOut() {
        return this.setterProjectedOut;
    }
    
    @Override
    public boolean isLateInit() {
        return this.lateInit;
    }
    
    @Override
    public boolean isConst() {
        return this.isConst;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @Override
    public boolean isDelegated() {
        return this.isDelegated;
    }
    
    @NotNull
    @Override
    public List<PropertyAccessorDescriptor> getAccessors() {
        final List<PropertyAccessorDescriptor> result = new ArrayList<PropertyAccessorDescriptor>(2);
        if (this.getter != null) {
            result.add(this.getter);
        }
        if (this.setter != null) {
            result.add(this.setter);
        }
        final List<PropertyAccessorDescriptor> list = result;
        if (list == null) {
            $$$reportNull$$$0(21);
        }
        return list;
    }
    
    @Override
    public PropertyDescriptor substitute(@NotNull final TypeSubstitutor originalSubstitutor) {
        if (originalSubstitutor == null) {
            $$$reportNull$$$0(22);
        }
        if (originalSubstitutor.isEmpty()) {
            return this;
        }
        return this.newCopyBuilder().setSubstitution(originalSubstitutor.getSubstitution()).setOriginal(this.getOriginal()).build();
    }
    
    @NotNull
    public CopyConfiguration newCopyBuilder() {
        return new CopyConfiguration();
    }
    
    @Nullable
    protected PropertyDescriptor doSubstitute(@NotNull final CopyConfiguration copyConfiguration) {
        if (copyConfiguration == null) {
            $$$reportNull$$$0(23);
        }
        final PropertyDescriptorImpl substitutedDescriptor = this.createSubstitutedCopy(copyConfiguration.owner, copyConfiguration.modality, copyConfiguration.visibility, copyConfiguration.original, copyConfiguration.kind, copyConfiguration.name);
        final List<TypeParameterDescriptor> originalTypeParameters = (copyConfiguration.newTypeParameters == null) ? this.getTypeParameters() : copyConfiguration.newTypeParameters;
        final List<TypeParameterDescriptor> substitutedTypeParameters = new ArrayList<TypeParameterDescriptor>(originalTypeParameters.size());
        final TypeSubstitutor substitutor = DescriptorSubstitutor.substituteTypeParameters(originalTypeParameters, copyConfiguration.substitution, substitutedDescriptor, substitutedTypeParameters);
        final KotlinType originalOutType = this.getType();
        final KotlinType outType = substitutor.substitute(originalOutType, Variance.OUT_VARIANCE);
        if (outType == null) {
            return null;
        }
        final ReceiverParameterDescriptor dispatchReceiver = copyConfiguration.dispatchReceiverParameter;
        ReceiverParameterDescriptor substitutedDispatchReceiver;
        if (dispatchReceiver != null) {
            substitutedDispatchReceiver = dispatchReceiver.substitute(substitutor);
            if (substitutedDispatchReceiver == null) {
                return null;
            }
        }
        else {
            substitutedDispatchReceiver = null;
        }
        ReceiverParameterDescriptor substitutedExtensionReceiver;
        if (this.extensionReceiverParameter != null) {
            final KotlinType substitutedReceiverType = substitutor.substitute(this.extensionReceiverParameter.getType(), Variance.IN_VARIANCE);
            if (substitutedReceiverType == null) {
                return null;
            }
            substitutedExtensionReceiver = new ReceiverParameterDescriptorImpl(substitutedDescriptor, new ExtensionReceiver(substitutedDescriptor, substitutedReceiverType, this.extensionReceiverParameter.getValue()), this.extensionReceiverParameter.getAnnotations());
        }
        else {
            substitutedExtensionReceiver = null;
        }
        substitutedDescriptor.setType(outType, substitutedTypeParameters, substitutedDispatchReceiver, substitutedExtensionReceiver);
        final PropertyGetterDescriptorImpl newGetter = (this.getter == null) ? null : new PropertyGetterDescriptorImpl(substitutedDescriptor, this.getter.getAnnotations(), copyConfiguration.modality, normalizeVisibility(this.getter.getVisibility(), copyConfiguration.kind), this.getter.isDefault(), this.getter.isExternal(), this.getter.isInline(), copyConfiguration.kind, copyConfiguration.getOriginalGetter(), SourceElement.NO_SOURCE);
        if (newGetter != null) {
            final KotlinType returnType = this.getter.getReturnType();
            newGetter.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(substitutor, this.getter));
            newGetter.initialize((returnType != null) ? substitutor.substitute(returnType, Variance.OUT_VARIANCE) : null);
        }
        final PropertySetterDescriptorImpl newSetter = (this.setter == null) ? null : new PropertySetterDescriptorImpl(substitutedDescriptor, this.setter.getAnnotations(), copyConfiguration.modality, normalizeVisibility(this.setter.getVisibility(), copyConfiguration.kind), this.setter.isDefault(), this.setter.isExternal(), this.setter.isInline(), copyConfiguration.kind, copyConfiguration.getOriginalSetter(), SourceElement.NO_SOURCE);
        if (newSetter != null) {
            List<ValueParameterDescriptor> substitutedValueParameters = FunctionDescriptorImpl.getSubstitutedValueParameters(newSetter, this.setter.getValueParameters(), substitutor, false, false, null);
            if (substitutedValueParameters == null) {
                substitutedDescriptor.setSetterProjectedOut(true);
                substitutedValueParameters = (List<ValueParameterDescriptor>)Collections.singletonList(PropertySetterDescriptorImpl.createSetterParameter(newSetter, DescriptorUtilsKt.getBuiltIns(copyConfiguration.owner).getNothingType(), this.setter.getValueParameters().get(0).getAnnotations()));
            }
            if (substitutedValueParameters.size() != 1) {
                throw new IllegalStateException();
            }
            newSetter.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(substitutor, this.setter));
            newSetter.initialize(substitutedValueParameters.get(0));
        }
        substitutedDescriptor.initialize(newGetter, newSetter, (this.backingField == null) ? null : new FieldDescriptorImpl(this.backingField.getAnnotations(), substitutedDescriptor), (this.delegateField == null) ? null : new FieldDescriptorImpl(this.delegateField.getAnnotations(), substitutedDescriptor));
        if (copyConfiguration.copyOverrides) {
            final Collection<CallableMemberDescriptor> overridden = (Collection<CallableMemberDescriptor>)SmartSet.create();
            for (final PropertyDescriptor propertyDescriptor : this.getOverriddenDescriptors()) {
                overridden.add(propertyDescriptor.substitute(substitutor));
            }
            substitutedDescriptor.setOverriddenDescriptors(overridden);
        }
        if (this.isConst() && this.compileTimeInitializer != null) {
            substitutedDescriptor.setCompileTimeInitializer(this.compileTimeInitializer);
        }
        return substitutedDescriptor;
    }
    
    private static Visibility normalizeVisibility(final Visibility prev, final CallableMemberDescriptor.Kind kind) {
        if (kind == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && Visibilities.isPrivate(prev.normalize())) {
            return Visibilities.INVISIBLE_FAKE;
        }
        return prev;
    }
    
    private static FunctionDescriptor getSubstitutedInitialSignatureDescriptor(@NotNull final TypeSubstitutor substitutor, @NotNull final PropertyAccessorDescriptor accessorDescriptor) {
        if (substitutor == null) {
            $$$reportNull$$$0(24);
        }
        if (accessorDescriptor == null) {
            $$$reportNull$$$0(25);
        }
        return (accessorDescriptor.getInitialSignatureDescriptor() != null) ? accessorDescriptor.getInitialSignatureDescriptor().substitute(substitutor) : null;
    }
    
    @NotNull
    protected PropertyDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @NotNull final Modality newModality, @NotNull final Visibility newVisibility, @Nullable final PropertyDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final Name newName) {
        if (newOwner == null) {
            $$$reportNull$$$0(26);
        }
        if (newModality == null) {
            $$$reportNull$$$0(27);
        }
        if (newVisibility == null) {
            $$$reportNull$$$0(28);
        }
        if (kind == null) {
            $$$reportNull$$$0(29);
        }
        if (newName == null) {
            $$$reportNull$$$0(30);
        }
        return new PropertyDescriptorImpl(newOwner, original, this.getAnnotations(), newModality, newVisibility, this.isVar(), newName, kind, SourceElement.NO_SOURCE, this.isLateInit(), this.isConst(), this.isExpect(), this.isActual(), this.isExternal(), this.isDelegated());
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitPropertyDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public PropertyDescriptor getOriginal() {
        PropertyDescriptor propertyDescriptor;
        PropertyDescriptorImpl original;
        if (this.original == this) {
            propertyDescriptor = this;
            original = this;
        }
        else {
            propertyDescriptor = (original = (PropertyDescriptorImpl)this.original.getOriginal());
        }
        if (original == null) {
            $$$reportNull$$$0(31);
        }
        return propertyDescriptor;
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor.Kind getKind() {
        final CallableMemberDescriptor.Kind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(32);
        }
        return kind;
    }
    
    @Override
    public boolean isExpect() {
        return this.isExpect;
    }
    
    @Override
    public boolean isActual() {
        return this.isActual;
    }
    
    @Nullable
    @Override
    public FieldDescriptor getBackingField() {
        return this.backingField;
    }
    
    @Nullable
    @Override
    public FieldDescriptor getDelegateField() {
        return this.delegateField;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(33);
        }
        this.overriddenProperties = (Collection<? extends PropertyDescriptor>)overriddenDescriptors;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getOverriddenDescriptors() {
        final Object o = (this.overriddenProperties != null) ? this.overriddenProperties : Collections.emptyList();
        if (o == null) {
            $$$reportNull$$$0(34);
        }
        return (Collection<? extends PropertyDescriptor>)o;
    }
    
    @NotNull
    @Override
    public PropertyDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final PropertyDescriptor build = this.newCopyBuilder().setOwner(newOwner).setOriginal(null).setModality(modality).setVisibility(visibility).setKind(kind).setCopyOverrides(copyOverrides).build();
        if (build == null) {
            $$$reportNull$$$0(35);
        }
        return build;
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 17,  18,  19,  20,  21,  31,  32,  34,  
                 35 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 8: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 9: {
                array[0] = "modality";
                break;
            }
            case 3:
            case 10:
            case 16: {
                array[0] = "visibility";
                break;
            }
            case 4:
            case 11: {
                array[0] = "name";
                break;
            }
            case 5:
            case 12:
            case 29: {
                array[0] = "kind";
                break;
            }
            case 6:
            case 13: {
                array[0] = "source";
                break;
            }
            case 14: {
                array[0] = "outType";
                break;
            }
            case 15: {
                array[0] = "typeParameters";
                break;
            }
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 31:
            case 32:
            case 34:
            case 35: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            }
            case 22: {
                array[0] = "originalSubstitutor";
                break;
            }
            case 23: {
                array[0] = "copyConfiguration";
                break;
            }
            case 24: {
                array[0] = "substitutor";
                break;
            }
            case 25: {
                array[0] = "accessorDescriptor";
                break;
            }
            case 26: {
                array[0] = "newOwner";
                break;
            }
            case 27: {
                array[0] = "newModality";
                break;
            }
            case 28: {
                array[0] = "newVisibility";
                break;
            }
            case 30: {
                array[0] = "newName";
                break;
            }
            case 33: {
                array[0] = "overriddenDescriptors";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            }
            case 17: {
                array[1] = "getTypeParameters";
                break;
            }
            case 18: {
                array[1] = "getReturnType";
                break;
            }
            case 19: {
                array[1] = "getModality";
                break;
            }
            case 20: {
                array[1] = "getVisibility";
                break;
            }
            case 21: {
                array[1] = "getAccessors";
                break;
            }
            case 31: {
                array[1] = "getOriginal";
                break;
            }
            case 32: {
                array[1] = "getKind";
                break;
            }
            case 34: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 35: {
                array[1] = "copy";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13: {
                array[2] = "create";
                break;
            }
            case 14:
            case 15: {
                array[2] = "setType";
                break;
            }
            case 16: {
                array[2] = "setVisibility";
                break;
            }
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 31:
            case 32:
            case 34:
            case 35: {
                break;
            }
            case 22: {
                array[2] = "substitute";
                break;
            }
            case 23: {
                array[2] = "doSubstitute";
                break;
            }
            case 24:
            case 25: {
                array[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            }
            case 26:
            case 27:
            case 28:
            case 29:
            case 30: {
                array[2] = "createSubstitutedCopy";
                break;
            }
            case 33: {
                array[2] = "setOverriddenDescriptors";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 17,  18,  19,  20,  21,  31,  32,  34,  
                 35 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 17,  18,  19,  20,  21,  31,  32,  34,  
                 35 -> new IllegalStateException(format);
        };
    }
    
    public class CopyConfiguration
    {
        private DeclarationDescriptor owner;
        private Modality modality;
        private Visibility visibility;
        private PropertyDescriptor original;
        private CallableMemberDescriptor.Kind kind;
        private TypeSubstitution substitution;
        private boolean copyOverrides;
        private ReceiverParameterDescriptor dispatchReceiverParameter;
        private List<TypeParameterDescriptor> newTypeParameters;
        private Name name;
        
        public CopyConfiguration() {
            this.owner = PropertyDescriptorImpl.this.getContainingDeclaration();
            this.modality = PropertyDescriptorImpl.this.getModality();
            this.visibility = PropertyDescriptorImpl.this.getVisibility();
            this.original = null;
            this.kind = PropertyDescriptorImpl.this.getKind();
            this.substitution = TypeSubstitution.EMPTY;
            this.copyOverrides = true;
            this.dispatchReceiverParameter = PropertyDescriptorImpl.this.dispatchReceiverParameter;
            this.newTypeParameters = null;
            this.name = PropertyDescriptorImpl.this.getName();
        }
        
        @NotNull
        public CopyConfiguration setOwner(@NotNull final DeclarationDescriptor owner) {
            if (owner == null) {
                $$$reportNull$$$0(0);
            }
            this.owner = owner;
            if (this == null) {
                $$$reportNull$$$0(1);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setOriginal(@Nullable final CallableMemberDescriptor original) {
            this.original = (PropertyDescriptor)original;
            if (this == null) {
                $$$reportNull$$$0(2);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setModality(@NotNull final Modality modality) {
            if (modality == null) {
                $$$reportNull$$$0(3);
            }
            this.modality = modality;
            if (this == null) {
                $$$reportNull$$$0(4);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setVisibility(@NotNull final Visibility visibility) {
            if (visibility == null) {
                $$$reportNull$$$0(5);
            }
            this.visibility = visibility;
            if (this == null) {
                $$$reportNull$$$0(6);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setKind(@NotNull final CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                $$$reportNull$$$0(7);
            }
            this.kind = kind;
            if (this == null) {
                $$$reportNull$$$0(8);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setSubstitution(@NotNull final TypeSubstitution substitution) {
            if (substitution == null) {
                $$$reportNull$$$0(12);
            }
            this.substitution = substitution;
            if (this == null) {
                $$$reportNull$$$0(13);
            }
            return this;
        }
        
        @NotNull
        public CopyConfiguration setCopyOverrides(final boolean copyOverrides) {
            this.copyOverrides = copyOverrides;
            if (this == null) {
                $$$reportNull$$$0(14);
            }
            return this;
        }
        
        @Nullable
        public PropertyDescriptor build() {
            return PropertyDescriptorImpl.this.doSubstitute(this);
        }
        
        PropertyGetterDescriptor getOriginalGetter() {
            if (this.original == null) {
                return null;
            }
            return this.original.getGetter();
        }
        
        PropertySetterDescriptor getOriginalSetter() {
            if (this.original == null) {
                return null;
            }
            return this.original.getSetter();
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1,  2,  4,  6,  8,  10,  11,  13,  14,  
                     16 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "owner";
                    break;
                }
                case 1:
                case 2:
                case 4:
                case 6:
                case 8:
                case 10:
                case 11:
                case 13:
                case 14:
                case 16: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 3: {
                    array[0] = "modality";
                    break;
                }
                case 5: {
                    array[0] = "visibility";
                    break;
                }
                case 7: {
                    array[0] = "kind";
                    break;
                }
                case 9: {
                    array[0] = "typeParameters";
                    break;
                }
                case 12: {
                    array[0] = "substitution";
                    break;
                }
                case 15: {
                    array[0] = "name";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 1: {
                    array[1] = "setOwner";
                    break;
                }
                case 2: {
                    array[1] = "setOriginal";
                    break;
                }
                case 4: {
                    array[1] = "setModality";
                    break;
                }
                case 6: {
                    array[1] = "setVisibility";
                    break;
                }
                case 8: {
                    array[1] = "setKind";
                    break;
                }
                case 10: {
                    array[1] = "setTypeParameters";
                    break;
                }
                case 11: {
                    array[1] = "setDispatchReceiverParameter";
                    break;
                }
                case 13: {
                    array[1] = "setSubstitution";
                    break;
                }
                case 14: {
                    array[1] = "setCopyOverrides";
                    break;
                }
                case 16: {
                    array[1] = "setName";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "setOwner";
                    break;
                }
                case 1:
                case 2:
                case 4:
                case 6:
                case 8:
                case 10:
                case 11:
                case 13:
                case 14:
                case 16: {
                    break;
                }
                case 3: {
                    array[2] = "setModality";
                    break;
                }
                case 5: {
                    array[2] = "setVisibility";
                    break;
                }
                case 7: {
                    array[2] = "setKind";
                    break;
                }
                case 9: {
                    array[2] = "setTypeParameters";
                    break;
                }
                case 12: {
                    array[2] = "setSubstitution";
                    break;
                }
                case 15: {
                    array[2] = "setName";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  2,  4,  6,  8,  10,  11,  13,  14,  
                     16 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1,  2,  4,  6,  8,  10,  11,  13,  14,  
                     16 -> new IllegalStateException(format);
            };
        }
    }
}
