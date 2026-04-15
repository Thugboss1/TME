// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import java.util.LinkedHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import java.util.Iterator;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor
{
    private List<TypeParameterDescriptor> typeParameters;
    private List<ValueParameterDescriptor> unsubstitutedValueParameters;
    private KotlinType unsubstitutedReturnType;
    private ReceiverParameterDescriptor extensionReceiverParameter;
    private ReceiverParameterDescriptor dispatchReceiverParameter;
    private Modality modality;
    private Visibility visibility;
    private boolean isOperator;
    private boolean isInfix;
    private boolean isExternal;
    private boolean isInline;
    private boolean isTailrec;
    private boolean isExpect;
    private boolean isActual;
    private boolean isHiddenToOvercomeSignatureClash;
    private boolean isHiddenForResolutionEverywhereBesideSupercalls;
    private boolean isSuspend;
    private boolean hasStableParameterNames;
    private boolean hasSynthesizedParameterNames;
    private Collection<? extends FunctionDescriptor> overriddenFunctions;
    private volatile Function0<Collection<FunctionDescriptor>> lazyOverriddenFunctionsTask;
    private final FunctionDescriptor original;
    private final CallableMemberDescriptor.Kind kind;
    @Nullable
    private FunctionDescriptor initialSignatureDescriptor;
    protected Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
    
    protected FunctionDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final FunctionDescriptor original, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (source == null) {
            $$$reportNull$$$0(4);
        }
        super(containingDeclaration, annotations, name, source);
        this.visibility = Visibilities.UNKNOWN;
        this.isOperator = false;
        this.isInfix = false;
        this.isExternal = false;
        this.isInline = false;
        this.isTailrec = false;
        this.isExpect = false;
        this.isActual = false;
        this.isHiddenToOvercomeSignatureClash = false;
        this.isHiddenForResolutionEverywhereBesideSupercalls = false;
        this.isSuspend = false;
        this.hasStableParameterNames = true;
        this.hasSynthesizedParameterNames = false;
        this.overriddenFunctions = null;
        this.lazyOverriddenFunctionsTask = null;
        this.initialSignatureDescriptor = null;
        this.userDataMap = null;
        this.original = ((original == null) ? this : original);
        this.kind = kind;
    }
    
    @NotNull
    public FunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final Visibility visibility) {
        if (typeParameters == null) {
            $$$reportNull$$$0(5);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(6);
        }
        if (visibility == null) {
            $$$reportNull$$$0(7);
        }
        this.typeParameters = CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeParameterDescriptor>)typeParameters);
        this.unsubstitutedValueParameters = CollectionsKt___CollectionsKt.toList((Iterable<? extends ValueParameterDescriptor>)unsubstitutedValueParameters);
        this.unsubstitutedReturnType = unsubstitutedReturnType;
        this.modality = modality;
        this.visibility = visibility;
        this.extensionReceiverParameter = extensionReceiverParameter;
        this.dispatchReceiverParameter = dispatchReceiverParameter;
        for (int i = 0; i < typeParameters.size(); ++i) {
            final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)typeParameters.get(i);
            if (typeParameterDescriptor.getIndex() != i) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.getIndex() + " but position is " + i);
            }
        }
        for (int i = 0; i < unsubstitutedValueParameters.size(); ++i) {
            final int firstValueParameterOffset = 0;
            final ValueParameterDescriptor valueParameterDescriptor = unsubstitutedValueParameters.get(i);
            if (valueParameterDescriptor.getIndex() != i + firstValueParameterOffset) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.getIndex() + " but position is " + i);
            }
        }
        if (this == null) {
            $$$reportNull$$$0(8);
        }
        return this;
    }
    
    public void setVisibility(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(9);
        }
        this.visibility = visibility;
    }
    
    public void setOperator(final boolean isOperator) {
        this.isOperator = isOperator;
    }
    
    public void setInfix(final boolean isInfix) {
        this.isInfix = isInfix;
    }
    
    public void setExternal(final boolean isExternal) {
        this.isExternal = isExternal;
    }
    
    public void setInline(final boolean isInline) {
        this.isInline = isInline;
    }
    
    public void setTailrec(final boolean isTailrec) {
        this.isTailrec = isTailrec;
    }
    
    public void setExpect(final boolean isExpect) {
        this.isExpect = isExpect;
    }
    
    public void setActual(final boolean isActual) {
        this.isActual = isActual;
    }
    
    private void setHiddenToOvercomeSignatureClash(final boolean hiddenToOvercomeSignatureClash) {
        this.isHiddenToOvercomeSignatureClash = hiddenToOvercomeSignatureClash;
    }
    
    private void setHiddenForResolutionEverywhereBesideSupercalls(final boolean hiddenForResolutionEverywhereBesideSupercalls) {
        this.isHiddenForResolutionEverywhereBesideSupercalls = hiddenForResolutionEverywhereBesideSupercalls;
    }
    
    public void setSuspend(final boolean suspend) {
        this.isSuspend = suspend;
    }
    
    public void setReturnType(@NotNull final KotlinType unsubstitutedReturnType) {
        if (unsubstitutedReturnType == null) {
            $$$reportNull$$$0(10);
        }
        if (this.unsubstitutedReturnType != null) {}
        this.unsubstitutedReturnType = unsubstitutedReturnType;
    }
    
    public void setHasStableParameterNames(final boolean hasStableParameterNames) {
        this.hasStableParameterNames = hasStableParameterNames;
    }
    
    public void setHasSynthesizedParameterNames(final boolean hasSynthesizedParameterNames) {
        this.hasSynthesizedParameterNames = hasSynthesizedParameterNames;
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
    public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
        this.performOverriddenLazyCalculationIfNeeded();
        final Object o = (this.overriddenFunctions != null) ? this.overriddenFunctions : Collections.emptyList();
        if (o == null) {
            $$$reportNull$$$0(12);
        }
        return (Collection<? extends FunctionDescriptor>)o;
    }
    
    private void performOverriddenLazyCalculationIfNeeded() {
        final Function0<Collection<FunctionDescriptor>> overriddenTask = this.lazyOverriddenFunctionsTask;
        if (overriddenTask != null) {
            this.overriddenFunctions = overriddenTask.invoke();
            this.lazyOverriddenFunctionsTask = null;
        }
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(13);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(14);
        }
        return visibility;
    }
    
    @Override
    public boolean isOperator() {
        if (this.isOperator) {
            return true;
        }
        for (final FunctionDescriptor descriptor : this.getOriginal().getOverriddenDescriptors()) {
            if (descriptor.isOperator()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isInfix() {
        if (this.isInfix) {
            return true;
        }
        for (final FunctionDescriptor descriptor : this.getOriginal().getOverriddenDescriptors()) {
            if (descriptor.isInfix()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @Override
    public boolean isInline() {
        return this.isInline;
    }
    
    @Override
    public boolean isTailrec() {
        return this.isTailrec;
    }
    
    @Override
    public boolean isSuspend() {
        return this.isSuspend;
    }
    
    @Override
    public boolean isExpect() {
        return this.isExpect;
    }
    
    @Override
    public boolean isActual() {
        return this.isActual;
    }
    
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        if (this.userDataMap == null) {
            return null;
        }
        return (V)this.userDataMap.get(key);
    }
    
    @Override
    public boolean isHiddenToOvercomeSignatureClash() {
        return this.isHiddenToOvercomeSignatureClash;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(15);
        }
        this.overriddenFunctions = (Collection<? extends FunctionDescriptor>)overriddenDescriptors;
        for (final FunctionDescriptor function : this.overriddenFunctions) {
            if (function.isHiddenForResolutionEverywhereBesideSupercalls()) {
                this.isHiddenForResolutionEverywhereBesideSupercalls = true;
                break;
            }
        }
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<TypeParameterDescriptor> typeParameters = this.typeParameters;
        if (typeParameters == null) {
            $$$reportNull$$$0(16);
        }
        return typeParameters;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<ValueParameterDescriptor> unsubstitutedValueParameters = this.unsubstitutedValueParameters;
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(17);
        }
        return unsubstitutedValueParameters;
    }
    
    public boolean hasStableParameterNames() {
        return this.hasStableParameterNames;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return this.hasSynthesizedParameterNames;
    }
    
    @Override
    public KotlinType getReturnType() {
        return this.unsubstitutedReturnType;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor getOriginal() {
        FunctionDescriptor functionDescriptor;
        FunctionDescriptorImpl original;
        if (this.original == this) {
            functionDescriptor = this;
            original = this;
        }
        else {
            functionDescriptor = (original = (FunctionDescriptorImpl)this.original.getOriginal());
        }
        if (original == null) {
            $$$reportNull$$$0(18);
        }
        return functionDescriptor;
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor.Kind getKind() {
        final CallableMemberDescriptor.Kind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(19);
        }
        return kind;
    }
    
    @Override
    public FunctionDescriptor substitute(@NotNull final TypeSubstitutor originalSubstitutor) {
        if (originalSubstitutor == null) {
            $$$reportNull$$$0(20);
        }
        if (originalSubstitutor.isEmpty()) {
            return this;
        }
        return this.newCopyBuilder(originalSubstitutor).setOriginal((CallableMemberDescriptor)this.getOriginal()).setJustForTypeSubstitution(true).build();
    }
    
    @Override
    public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
        return this.isHiddenForResolutionEverywhereBesideSupercalls;
    }
    
    @NotNull
    @Override
    public CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
        final CopyConfiguration copyBuilder = this.newCopyBuilder(TypeSubstitutor.EMPTY);
        if (copyBuilder == null) {
            $$$reportNull$$$0(21);
        }
        return copyBuilder;
    }
    
    @NotNull
    protected CopyConfiguration newCopyBuilder(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(22);
        }
        return new CopyConfiguration(substitutor.getSubstitution(), this.getContainingDeclaration(), this.getModality(), this.getVisibility(), this.getKind(), this.getValueParameters(), this.getExtensionReceiverParameter(), this.getReturnType(), null);
    }
    
    @Nullable
    protected FunctionDescriptor doSubstitute(@NotNull final CopyConfiguration configuration) {
        if (configuration == null) {
            $$$reportNull$$$0(23);
        }
        final boolean[] wereChanges = { false };
        final Annotations resultAnnotations = (configuration.additionalAnnotations != null) ? AnnotationsKt.composeAnnotations(this.getAnnotations(), configuration.additionalAnnotations) : this.getAnnotations();
        final FunctionDescriptorImpl substitutedDescriptor = this.createSubstitutedCopy(configuration.newOwner, configuration.original, configuration.kind, configuration.name, resultAnnotations, this.getSourceToUseForCopy(configuration.preserveSourceElement, configuration.original));
        final List<TypeParameterDescriptor> unsubstitutedTypeParameters = (configuration.newTypeParameters == null) ? this.getTypeParameters() : configuration.newTypeParameters;
        final boolean[] array = wereChanges;
        final int n = 0;
        array[n] |= !unsubstitutedTypeParameters.isEmpty();
        final List<TypeParameterDescriptor> substitutedTypeParameters = new ArrayList<TypeParameterDescriptor>(unsubstitutedTypeParameters.size());
        final TypeSubstitutor substitutor = DescriptorSubstitutor.substituteTypeParameters(unsubstitutedTypeParameters, configuration.substitution, substitutedDescriptor, substitutedTypeParameters, wereChanges);
        if (substitutor == null) {
            return null;
        }
        ReceiverParameterDescriptor substitutedReceiverParameter = null;
        if (configuration.newExtensionReceiverParameter != null) {
            final KotlinType substitutedExtensionReceiverType = substitutor.substitute(configuration.newExtensionReceiverParameter.getType(), Variance.IN_VARIANCE);
            if (substitutedExtensionReceiverType == null) {
                return null;
            }
            substitutedReceiverParameter = new ReceiverParameterDescriptorImpl(substitutedDescriptor, new ExtensionReceiver(substitutedDescriptor, substitutedExtensionReceiverType, configuration.newExtensionReceiverParameter.getValue()), configuration.newExtensionReceiverParameter.getAnnotations());
            final boolean[] array2 = wereChanges;
            final int n2 = 0;
            array2[n2] |= (substitutedExtensionReceiverType != configuration.newExtensionReceiverParameter.getType());
        }
        ReceiverParameterDescriptor substitutedExpectedThis = null;
        if (configuration.dispatchReceiverParameter != null) {
            substitutedExpectedThis = configuration.dispatchReceiverParameter.substitute(substitutor);
            if (substitutedExpectedThis == null) {
                return null;
            }
            final boolean[] array3 = wereChanges;
            final int n3 = 0;
            array3[n3] |= (substitutedExpectedThis != configuration.dispatchReceiverParameter);
        }
        final List<ValueParameterDescriptor> substitutedValueParameters = getSubstitutedValueParameters(substitutedDescriptor, configuration.newValueParameterDescriptors, substitutor, configuration.dropOriginalInContainingParts, configuration.preserveSourceElement, wereChanges);
        if (substitutedValueParameters == null) {
            return null;
        }
        final KotlinType substitutedReturnType = substitutor.substitute(configuration.newReturnType, Variance.OUT_VARIANCE);
        if (substitutedReturnType == null) {
            return null;
        }
        final boolean[] array4 = wereChanges;
        final int n4 = 0;
        array4[n4] |= (substitutedReturnType != configuration.newReturnType);
        if (!wereChanges[0] && configuration.justForTypeSubstitution) {
            return this;
        }
        substitutedDescriptor.initialize(substitutedReceiverParameter, substitutedExpectedThis, substitutedTypeParameters, substitutedValueParameters, substitutedReturnType, configuration.newModality, configuration.newVisibility);
        substitutedDescriptor.setOperator(this.isOperator);
        substitutedDescriptor.setInfix(this.isInfix);
        substitutedDescriptor.setExternal(this.isExternal);
        substitutedDescriptor.setInline(this.isInline);
        substitutedDescriptor.setTailrec(this.isTailrec);
        substitutedDescriptor.setSuspend(this.isSuspend);
        substitutedDescriptor.setExpect(this.isExpect);
        substitutedDescriptor.setActual(this.isActual);
        substitutedDescriptor.setHasStableParameterNames(this.hasStableParameterNames);
        substitutedDescriptor.setHiddenToOvercomeSignatureClash(configuration.isHiddenToOvercomeSignatureClash);
        substitutedDescriptor.setHiddenForResolutionEverywhereBesideSupercalls(configuration.isHiddenForResolutionEverywhereBesideSupercalls);
        substitutedDescriptor.setHasSynthesizedParameterNames((configuration.newHasSynthesizedParameterNames != null) ? ((boolean)configuration.newHasSynthesizedParameterNames) : this.hasSynthesizedParameterNames);
        if (!configuration.userDataMap.isEmpty() || this.userDataMap != null) {
            final Map<CallableDescriptor.UserDataKey<?>, Object> newMap = configuration.userDataMap;
            if (this.userDataMap != null) {
                for (final Map.Entry<CallableDescriptor.UserDataKey<?>, Object> entry : this.userDataMap.entrySet()) {
                    if (!newMap.containsKey(entry.getKey())) {
                        newMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (newMap.size() == 1) {
                substitutedDescriptor.userDataMap = Collections.singletonMap(newMap.keySet().iterator().next(), newMap.values().iterator().next());
            }
            else {
                substitutedDescriptor.userDataMap = newMap;
            }
        }
        if (configuration.signatureChange || this.getInitialSignatureDescriptor() != null) {
            final FunctionDescriptor initialSignature = (this.getInitialSignatureDescriptor() != null) ? this.getInitialSignatureDescriptor() : this;
            final FunctionDescriptor initialSignatureSubstituted = initialSignature.substitute(substitutor);
            substitutedDescriptor.setInitialSignatureDescriptor(initialSignatureSubstituted);
        }
        if (configuration.copyOverrides && !this.getOriginal().getOverriddenDescriptors().isEmpty()) {
            if (configuration.substitution.isEmpty()) {
                final Function0<Collection<FunctionDescriptor>> overriddenFunctionsTask = this.lazyOverriddenFunctionsTask;
                if (overriddenFunctionsTask != null) {
                    substitutedDescriptor.lazyOverriddenFunctionsTask = overriddenFunctionsTask;
                }
                else {
                    substitutedDescriptor.setOverriddenDescriptors(this.getOverriddenDescriptors());
                }
            }
            else {
                substitutedDescriptor.lazyOverriddenFunctionsTask = new Function0<Collection<FunctionDescriptor>>() {
                    @Override
                    public Collection<FunctionDescriptor> invoke() {
                        final Collection<FunctionDescriptor> result = new SmartList<FunctionDescriptor>();
                        for (final FunctionDescriptor overriddenFunction : FunctionDescriptorImpl.this.getOverriddenDescriptors()) {
                            result.add(overriddenFunction.substitute(substitutor));
                        }
                        return result;
                    }
                };
            }
        }
        return substitutedDescriptor;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final FunctionDescriptor build = (FunctionDescriptor)this.newCopyBuilder().setOwner(newOwner).setModality(modality).setVisibility(visibility).setKind(kind).setCopyOverrides(copyOverrides).build();
        if (build == null) {
            $$$reportNull$$$0(24);
        }
        return build;
    }
    
    @NotNull
    protected abstract FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor p0, @Nullable final FunctionDescriptor p1, @NotNull final CallableMemberDescriptor.Kind p2, @Nullable final Name p3, @NotNull final Annotations p4, @NotNull final SourceElement p5);
    
    @NotNull
    private SourceElement getSourceToUseForCopy(final boolean preserveSource, @Nullable final FunctionDescriptor original) {
        final SourceElement sourceElement = preserveSource ? ((original != null) ? original : this.getOriginal()).getSource() : SourceElement.NO_SOURCE;
        if (sourceElement == null) {
            $$$reportNull$$$0(25);
        }
        return sourceElement;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitFunctionDescriptor(this, data);
    }
    
    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(final FunctionDescriptor substitutedDescriptor, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final TypeSubstitutor substitutor) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(26);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(27);
        }
        return getSubstitutedValueParameters(substitutedDescriptor, unsubstitutedValueParameters, substitutor, false, false, null);
    }
    
    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(final FunctionDescriptor substitutedDescriptor, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final TypeSubstitutor substitutor, final boolean dropOriginal, final boolean preserveSourceElement, @Nullable final boolean[] wereChanges) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(28);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(29);
        }
        final List<ValueParameterDescriptor> result = new ArrayList<ValueParameterDescriptor>(unsubstitutedValueParameters.size());
        for (final ValueParameterDescriptor unsubstitutedValueParameter : unsubstitutedValueParameters) {
            final KotlinType substitutedType = substitutor.substitute(unsubstitutedValueParameter.getType(), Variance.IN_VARIANCE);
            final KotlinType varargElementType = unsubstitutedValueParameter.getVarargElementType();
            final KotlinType substituteVarargElementType = (varargElementType == null) ? null : substitutor.substitute(varargElementType, Variance.IN_VARIANCE);
            if (substitutedType == null) {
                return null;
            }
            if ((substitutedType != unsubstitutedValueParameter.getType() || varargElementType != substituteVarargElementType) && wereChanges != null) {
                wereChanges[0] = true;
            }
            Function0<List<VariableDescriptor>> destructuringVariablesAction = null;
            if (unsubstitutedValueParameter instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration) {
                final List<VariableDescriptor> destructuringVariables = ((ValueParameterDescriptorImpl.WithDestructuringDeclaration)unsubstitutedValueParameter).getDestructuringVariables();
                destructuringVariablesAction = new Function0<List<VariableDescriptor>>() {
                    @Override
                    public List<VariableDescriptor> invoke() {
                        return destructuringVariables;
                    }
                };
            }
            result.add(ValueParameterDescriptorImpl.createWithDestructuringDeclarations(substitutedDescriptor, dropOriginal ? null : unsubstitutedValueParameter, unsubstitutedValueParameter.getIndex(), unsubstitutedValueParameter.getAnnotations(), unsubstitutedValueParameter.getName(), substitutedType, unsubstitutedValueParameter.declaresDefaultValue(), unsubstitutedValueParameter.isCrossinline(), unsubstitutedValueParameter.isNoinline(), substituteVarargElementType, preserveSourceElement ? unsubstitutedValueParameter.getSource() : SourceElement.NO_SOURCE, destructuringVariablesAction));
        }
        return result;
    }
    
    @Nullable
    @Override
    public FunctionDescriptor getInitialSignatureDescriptor() {
        return this.initialSignatureDescriptor;
    }
    
    private void setInitialSignatureDescriptor(@Nullable final FunctionDescriptor initialSignatureDescriptor) {
        this.initialSignatureDescriptor = initialSignatureDescriptor;
    }
    
    public <V> void putInUserDataMap(final CallableDescriptor.UserDataKey<V> key, final Object value) {
        if (this.userDataMap == null) {
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>();
        }
        this.userDataMap.put(key, value);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 8,  12,  13,  14,  16,  17,  18,  19,  
                 21,  24,  25 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "annotations";
                break;
            }
            case 2: {
                array[0] = "name";
                break;
            }
            case 3: {
                array[0] = "kind";
                break;
            }
            case 4: {
                array[0] = "source";
                break;
            }
            case 5: {
                array[0] = "typeParameters";
                break;
            }
            case 6:
            case 26:
            case 28: {
                array[0] = "unsubstitutedValueParameters";
                break;
            }
            case 7:
            case 9: {
                array[0] = "visibility";
                break;
            }
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            }
            case 10: {
                array[0] = "unsubstitutedReturnType";
                break;
            }
            case 11: {
                array[0] = "extensionReceiverParameter";
                break;
            }
            case 15: {
                array[0] = "overriddenDescriptors";
                break;
            }
            case 20: {
                array[0] = "originalSubstitutor";
                break;
            }
            case 22:
            case 27:
            case 29: {
                array[0] = "substitutor";
                break;
            }
            case 23: {
                array[0] = "configuration";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            }
            case 8: {
                array[1] = "initialize";
                break;
            }
            case 12: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 13: {
                array[1] = "getModality";
                break;
            }
            case 14: {
                array[1] = "getVisibility";
                break;
            }
            case 16: {
                array[1] = "getTypeParameters";
                break;
            }
            case 17: {
                array[1] = "getValueParameters";
                break;
            }
            case 18: {
                array[1] = "getOriginal";
                break;
            }
            case 19: {
                array[1] = "getKind";
                break;
            }
            case 21: {
                array[1] = "newCopyBuilder";
                break;
            }
            case 24: {
                array[1] = "copy";
                break;
            }
            case 25: {
                array[1] = "getSourceToUseForCopy";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 5:
            case 6:
            case 7: {
                array[2] = "initialize";
                break;
            }
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25: {
                break;
            }
            case 9: {
                array[2] = "setVisibility";
                break;
            }
            case 10: {
                array[2] = "setReturnType";
                break;
            }
            case 11: {
                array[2] = "setExtensionReceiverParameter";
                break;
            }
            case 15: {
                array[2] = "setOverriddenDescriptors";
                break;
            }
            case 20: {
                array[2] = "substitute";
                break;
            }
            case 22: {
                array[2] = "newCopyBuilder";
                break;
            }
            case 23: {
                array[2] = "doSubstitute";
                break;
            }
            case 26:
            case 27:
            case 28:
            case 29: {
                array[2] = "getSubstitutedValueParameters";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 8,  12,  13,  14,  16,  17,  18,  19,  
                 21,  24,  25 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 8,  12,  13,  14,  16,  17,  18,  19,  
                 21,  24,  25 -> new IllegalStateException(format);
        };
    }
    
    public class CopyConfiguration implements CopyBuilder<FunctionDescriptor>
    {
        @NotNull
        protected TypeSubstitution substitution;
        @NotNull
        protected DeclarationDescriptor newOwner;
        @NotNull
        protected Modality newModality;
        @NotNull
        protected Visibility newVisibility;
        @Nullable
        protected FunctionDescriptor original;
        @NotNull
        protected CallableMemberDescriptor.Kind kind;
        @NotNull
        protected List<ValueParameterDescriptor> newValueParameterDescriptors;
        @Nullable
        protected ReceiverParameterDescriptor newExtensionReceiverParameter;
        @Nullable
        protected ReceiverParameterDescriptor dispatchReceiverParameter;
        @NotNull
        protected KotlinType newReturnType;
        @Nullable
        protected Name name;
        protected boolean copyOverrides;
        protected boolean signatureChange;
        protected boolean preserveSourceElement;
        protected boolean dropOriginalInContainingParts;
        private boolean isHiddenToOvercomeSignatureClash;
        private List<TypeParameterDescriptor> newTypeParameters;
        private Annotations additionalAnnotations;
        private boolean isHiddenForResolutionEverywhereBesideSupercalls;
        private Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
        private Boolean newHasSynthesizedParameterNames;
        protected boolean justForTypeSubstitution;
        
        public CopyConfiguration(@NotNull final TypeSubstitution substitution, @NotNull final DeclarationDescriptor newOwner, @NotNull final Modality newModality, @NotNull final Visibility newVisibility, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final List<ValueParameterDescriptor> newValueParameterDescriptors, @NotNull final ReceiverParameterDescriptor newExtensionReceiverParameter, @Nullable final KotlinType newReturnType, final Name name) {
            if (substitution == null) {
                $$$reportNull$$$0(0);
            }
            if (newOwner == null) {
                $$$reportNull$$$0(1);
            }
            if (newModality == null) {
                $$$reportNull$$$0(2);
            }
            if (newVisibility == null) {
                $$$reportNull$$$0(3);
            }
            if (kind == null) {
                $$$reportNull$$$0(4);
            }
            if (newValueParameterDescriptors == null) {
                $$$reportNull$$$0(5);
            }
            if (newReturnType == null) {
                $$$reportNull$$$0(6);
            }
            this.original = null;
            this.dispatchReceiverParameter = FunctionDescriptorImpl.this.dispatchReceiverParameter;
            this.copyOverrides = true;
            this.signatureChange = false;
            this.preserveSourceElement = false;
            this.dropOriginalInContainingParts = false;
            this.isHiddenToOvercomeSignatureClash = FunctionDescriptorImpl.this.isHiddenToOvercomeSignatureClash();
            this.newTypeParameters = null;
            this.additionalAnnotations = null;
            this.isHiddenForResolutionEverywhereBesideSupercalls = FunctionDescriptorImpl.this.isHiddenForResolutionEverywhereBesideSupercalls();
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>();
            this.newHasSynthesizedParameterNames = null;
            this.justForTypeSubstitution = false;
            this.substitution = substitution;
            this.newOwner = newOwner;
            this.newModality = newModality;
            this.newVisibility = newVisibility;
            this.kind = kind;
            this.newValueParameterDescriptors = newValueParameterDescriptors;
            this.newExtensionReceiverParameter = newExtensionReceiverParameter;
            this.newReturnType = newReturnType;
            this.name = name;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setOwner(@NotNull final DeclarationDescriptor owner) {
            if (owner == null) {
                $$$reportNull$$$0(7);
            }
            this.newOwner = owner;
            if (this == null) {
                $$$reportNull$$$0(8);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setModality(@NotNull final Modality modality) {
            if (modality == null) {
                $$$reportNull$$$0(9);
            }
            this.newModality = modality;
            if (this == null) {
                $$$reportNull$$$0(10);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setVisibility(@NotNull final Visibility visibility) {
            if (visibility == null) {
                $$$reportNull$$$0(11);
            }
            this.newVisibility = visibility;
            if (this == null) {
                $$$reportNull$$$0(12);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setKind(@NotNull final CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                $$$reportNull$$$0(13);
            }
            this.kind = kind;
            if (this == null) {
                $$$reportNull$$$0(14);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setCopyOverrides(final boolean copyOverrides) {
            this.copyOverrides = copyOverrides;
            if (this == null) {
                $$$reportNull$$$0(15);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setName(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(16);
            }
            this.name = name;
            if (this == null) {
                $$$reportNull$$$0(17);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setValueParameters(@NotNull final List<ValueParameterDescriptor> parameters) {
            if (parameters == null) {
                $$$reportNull$$$0(18);
            }
            this.newValueParameterDescriptors = parameters;
            if (this == null) {
                $$$reportNull$$$0(19);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setTypeParameters(@NotNull final List<TypeParameterDescriptor> parameters) {
            if (parameters == null) {
                $$$reportNull$$$0(20);
            }
            this.newTypeParameters = parameters;
            if (this == null) {
                $$$reportNull$$$0(21);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setReturnType(@NotNull final KotlinType type) {
            if (type == null) {
                $$$reportNull$$$0(22);
            }
            this.newReturnType = type;
            if (this == null) {
                $$$reportNull$$$0(23);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setExtensionReceiverParameter(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter) {
            this.newExtensionReceiverParameter = extensionReceiverParameter;
            if (this == null) {
                $$$reportNull$$$0(24);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setDispatchReceiverParameter(@Nullable final ReceiverParameterDescriptor dispatchReceiverParameter) {
            this.dispatchReceiverParameter = dispatchReceiverParameter;
            if (this == null) {
                $$$reportNull$$$0(25);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setOriginal(@Nullable final CallableMemberDescriptor original) {
            this.original = (FunctionDescriptor)original;
            if (this == null) {
                $$$reportNull$$$0(26);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setSignatureChange() {
            this.signatureChange = true;
            if (this == null) {
                $$$reportNull$$$0(27);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setPreserveSourceElement() {
            this.preserveSourceElement = true;
            if (this == null) {
                $$$reportNull$$$0(28);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setDropOriginalInContainingParts() {
            this.dropOriginalInContainingParts = true;
            if (this == null) {
                $$$reportNull$$$0(29);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setHiddenToOvercomeSignatureClash() {
            this.isHiddenToOvercomeSignatureClash = true;
            if (this == null) {
                $$$reportNull$$$0(30);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setHiddenForResolutionEverywhereBesideSupercalls() {
            this.isHiddenForResolutionEverywhereBesideSupercalls = true;
            if (this == null) {
                $$$reportNull$$$0(31);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setAdditionalAnnotations(@NotNull final Annotations additionalAnnotations) {
            if (additionalAnnotations == null) {
                $$$reportNull$$$0(32);
            }
            this.additionalAnnotations = additionalAnnotations;
            if (this == null) {
                $$$reportNull$$$0(33);
            }
            return this;
        }
        
        public CopyConfiguration setHasSynthesizedParameterNames(final boolean value) {
            this.newHasSynthesizedParameterNames = value;
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setSubstitution(@NotNull final TypeSubstitution substitution) {
            if (substitution == null) {
                $$$reportNull$$$0(34);
            }
            this.substitution = substitution;
            if (this == null) {
                $$$reportNull$$$0(35);
            }
            return this;
        }
        
        @Nullable
        @Override
        public FunctionDescriptor build() {
            return FunctionDescriptorImpl.this.doSubstitute(this);
        }
        
        @NotNull
        public CopyConfiguration setJustForTypeSubstitution(final boolean value) {
            this.justForTypeSubstitution = value;
            if (this == null) {
                $$$reportNull$$$0(39);
            }
            return this;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 8,  10,  12,  14,  15,  17,  19,  21,  
                     23,  24,  25,  26,  27,  28,  29,  30,  
                     31,  33,  35,  37,  38,  39 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "substitution";
                    break;
                }
                case 1: {
                    array[0] = "newOwner";
                    break;
                }
                case 2: {
                    array[0] = "newModality";
                    break;
                }
                case 3: {
                    array[0] = "newVisibility";
                    break;
                }
                case 4:
                case 13: {
                    array[0] = "kind";
                    break;
                }
                case 5: {
                    array[0] = "newValueParameterDescriptors";
                    break;
                }
                case 6: {
                    array[0] = "newReturnType";
                    break;
                }
                case 7: {
                    array[0] = "owner";
                    break;
                }
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 9: {
                    array[0] = "modality";
                    break;
                }
                case 11: {
                    array[0] = "visibility";
                    break;
                }
                case 16: {
                    array[0] = "name";
                    break;
                }
                case 18:
                case 20: {
                    array[0] = "parameters";
                    break;
                }
                case 22: {
                    array[0] = "type";
                    break;
                }
                case 32: {
                    array[0] = "additionalAnnotations";
                    break;
                }
                case 36: {
                    array[0] = "userDataKey";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 8: {
                    array[1] = "setOwner";
                    break;
                }
                case 10: {
                    array[1] = "setModality";
                    break;
                }
                case 12: {
                    array[1] = "setVisibility";
                    break;
                }
                case 14: {
                    array[1] = "setKind";
                    break;
                }
                case 15: {
                    array[1] = "setCopyOverrides";
                    break;
                }
                case 17: {
                    array[1] = "setName";
                    break;
                }
                case 19: {
                    array[1] = "setValueParameters";
                    break;
                }
                case 21: {
                    array[1] = "setTypeParameters";
                    break;
                }
                case 23: {
                    array[1] = "setReturnType";
                    break;
                }
                case 24: {
                    array[1] = "setExtensionReceiverParameter";
                    break;
                }
                case 25: {
                    array[1] = "setDispatchReceiverParameter";
                    break;
                }
                case 26: {
                    array[1] = "setOriginal";
                    break;
                }
                case 27: {
                    array[1] = "setSignatureChange";
                    break;
                }
                case 28: {
                    array[1] = "setPreserveSourceElement";
                    break;
                }
                case 29: {
                    array[1] = "setDropOriginalInContainingParts";
                    break;
                }
                case 30: {
                    array[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                }
                case 31: {
                    array[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                }
                case 33: {
                    array[1] = "setAdditionalAnnotations";
                    break;
                }
                case 35: {
                    array[1] = "setSubstitution";
                    break;
                }
                case 37: {
                    array[1] = "putUserData";
                    break;
                }
                case 38: {
                    array[1] = "getSubstitution";
                    break;
                }
                case 39: {
                    array[1] = "setJustForTypeSubstitution";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "<init>";
                    break;
                }
                case 7: {
                    array[2] = "setOwner";
                    break;
                }
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39: {
                    break;
                }
                case 9: {
                    array[2] = "setModality";
                    break;
                }
                case 11: {
                    array[2] = "setVisibility";
                    break;
                }
                case 13: {
                    array[2] = "setKind";
                    break;
                }
                case 16: {
                    array[2] = "setName";
                    break;
                }
                case 18: {
                    array[2] = "setValueParameters";
                    break;
                }
                case 20: {
                    array[2] = "setTypeParameters";
                    break;
                }
                case 22: {
                    array[2] = "setReturnType";
                    break;
                }
                case 32: {
                    array[2] = "setAdditionalAnnotations";
                    break;
                }
                case 34: {
                    array[2] = "setSubstitution";
                    break;
                }
                case 36: {
                    array[2] = "putUserData";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 8,  10,  12,  14,  15,  17,  19,  21,  
                     23,  24,  25,  26,  27,  28,  29,  30,  
                     31,  33,  35,  37,  38,  39 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 8,  10,  12,  14,  15,  17,  19,  21,  
                     23,  24,  25,  26,  27,  28,  29,  30,  
                     31,  33,  35,  37,  38,  39 -> new IllegalStateException(format);
            };
        }
    }
}
