// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.ServiceLoader;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.Unit;
import java.util.HashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Collections;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.ListIterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeCheckerImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import java.util.List;

public class OverridingUtil
{
    private static final List<ExternalOverridabilityCondition> EXTERNAL_CONDITIONS;
    public static final OverridingUtil DEFAULT;
    private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
    
    @NotNull
    public static OverridingUtil createWithEqualityAxioms(@NotNull final KotlinTypeChecker.TypeConstructorEquality equalityAxioms) {
        if (equalityAxioms == null) {
            $$$reportNull$$$0(0);
        }
        return new OverridingUtil(equalityAxioms);
    }
    
    private OverridingUtil(final KotlinTypeChecker.TypeConstructorEquality axioms) {
        this.equalityAxioms = axioms;
    }
    
    @NotNull
    public static <D extends CallableDescriptor> Set<D> filterOutOverridden(@NotNull final Set<D> candidateSet) {
        if (candidateSet == null) {
            $$$reportNull$$$0(1);
        }
        return filterOverrides(candidateSet, new Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>>() {
            @Override
            public Pair<CallableDescriptor, CallableDescriptor> invoke(final D a, final D b) {
                return new Pair<CallableDescriptor, CallableDescriptor>(a, b);
            }
        });
    }
    
    @NotNull
    public static <D> Set<D> filterOverrides(@NotNull final Set<D> candidateSet, @NotNull final Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> transformFirst) {
        if (candidateSet == null) {
            $$$reportNull$$$0(2);
        }
        if (transformFirst == null) {
            $$$reportNull$$$0(3);
        }
        if (candidateSet.size() <= 1) {
            if (candidateSet == null) {
                $$$reportNull$$$0(4);
            }
            return candidateSet;
        }
        final Set<D> result = new LinkedHashSet<D>();
    Label_0051:
        for (final D meD : candidateSet) {
            final Iterator<D> iterator = result.iterator();
            while (iterator.hasNext()) {
                final D otherD = iterator.next();
                final Pair<CallableDescriptor, CallableDescriptor> meAndOther = transformFirst.invoke((Object)meD, (Object)otherD);
                final CallableDescriptor me = meAndOther.component1();
                final CallableDescriptor other = meAndOther.component2();
                if (overrides(me, other)) {
                    iterator.remove();
                }
                else {
                    if (overrides(other, me)) {
                        continue Label_0051;
                    }
                    continue;
                }
            }
            result.add(meD);
        }
        assert !result.isEmpty() : "All candidates filtered out from " + candidateSet;
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(5);
        }
        return set;
    }
    
    public static <D extends CallableDescriptor> boolean overrides(@NotNull final D f, @NotNull final D g) {
        if (f == null) {
            $$$reportNull$$$0(6);
        }
        if (g == null) {
            $$$reportNull$$$0(7);
        }
        if (!f.equals(g) && DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(f.getOriginal(), g.getOriginal())) {
            return true;
        }
        final CallableDescriptor originalG = g.getOriginal();
        for (final D overriddenFunction : DescriptorUtils.getAllOverriddenDescriptors(f)) {
            if (DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(originalG, overriddenFunction)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static Set<CallableMemberDescriptor> getOverriddenDeclarations(@NotNull final CallableMemberDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(8);
        }
        final Set<CallableMemberDescriptor> result = new LinkedHashSet<CallableMemberDescriptor>();
        collectOverriddenDeclarations(descriptor, result);
        final Set<CallableMemberDescriptor> set = result;
        if (set == null) {
            $$$reportNull$$$0(9);
        }
        return set;
    }
    
    private static void collectOverriddenDeclarations(@NotNull final CallableMemberDescriptor descriptor, @NotNull final Set<CallableMemberDescriptor> result) {
        if (descriptor == null) {
            $$$reportNull$$$0(10);
        }
        if (result == null) {
            $$$reportNull$$$0(11);
        }
        if (descriptor.getKind().isReal()) {
            result.add(descriptor);
        }
        else {
            if (descriptor.getOverriddenDescriptors().isEmpty()) {
                throw new IllegalStateException("No overridden descriptors found for (fake override) " + descriptor);
            }
            for (final CallableMemberDescriptor overridden : descriptor.getOverriddenDescriptors()) {
                collectOverriddenDeclarations(overridden, result);
            }
        }
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableBy(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(12);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        final OverrideCompatibilityInfo overridableBy = this.isOverridableBy(superDescriptor, subDescriptor, subClassDescriptor, false);
        if (overridableBy == null) {
            $$$reportNull$$$0(14);
        }
        return overridableBy;
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableBy(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor, final boolean checkReturnType) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(16);
        }
        final OverrideCompatibilityInfo basicResult = this.isOverridableByWithoutExternalConditions(superDescriptor, subDescriptor, checkReturnType);
        boolean wasSuccess = basicResult.getResult() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        for (final ExternalOverridabilityCondition externalCondition : OverridingUtil.EXTERNAL_CONDITIONS) {
            if (externalCondition.getContract() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                continue;
            }
            if (wasSuccess && externalCondition.getContract() == ExternalOverridabilityCondition.Contract.SUCCESS_ONLY) {
                continue;
            }
            final ExternalOverridabilityCondition.Result result = externalCondition.isOverridable(superDescriptor, subDescriptor, subClassDescriptor);
            switch (result) {
                case OVERRIDABLE: {
                    wasSuccess = true;
                    continue;
                }
                case CONFLICT: {
                    final OverrideCompatibilityInfo conflict = OverrideCompatibilityInfo.conflict("External condition failed");
                    if (conflict == null) {
                        $$$reportNull$$$0(17);
                    }
                    return conflict;
                }
                case INCOMPATIBLE: {
                    final OverrideCompatibilityInfo incompatible = OverrideCompatibilityInfo.incompatible("External condition");
                    if (incompatible == null) {
                        $$$reportNull$$$0(18);
                    }
                    return incompatible;
                }
            }
        }
        if (!wasSuccess) {
            final OverrideCompatibilityInfo overrideCompatibilityInfo = basicResult;
            if (overrideCompatibilityInfo == null) {
                $$$reportNull$$$0(19);
            }
            return overrideCompatibilityInfo;
        }
        for (final ExternalOverridabilityCondition externalCondition : OverridingUtil.EXTERNAL_CONDITIONS) {
            if (externalCondition.getContract() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                continue;
            }
            final ExternalOverridabilityCondition.Result result = externalCondition.isOverridable(superDescriptor, subDescriptor, subClassDescriptor);
            switch (result) {
                case CONFLICT: {
                    final OverrideCompatibilityInfo conflict2 = OverrideCompatibilityInfo.conflict("External condition failed");
                    if (conflict2 == null) {
                        $$$reportNull$$$0(20);
                    }
                    return conflict2;
                }
                case INCOMPATIBLE: {
                    final OverrideCompatibilityInfo incompatible2 = OverrideCompatibilityInfo.incompatible("External condition");
                    if (incompatible2 == null) {
                        $$$reportNull$$$0(21);
                    }
                    return incompatible2;
                }
                case OVERRIDABLE: {
                    throw new IllegalStateException("Contract violation in " + externalCondition.getClass().getName() + " condition. It's not supposed to end with success");
                }
                default: {
                    continue;
                }
            }
        }
        final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.success();
        if (success == null) {
            $$$reportNull$$$0(22);
        }
        return success;
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableByWithoutExternalConditions(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, final boolean checkReturnType) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(23);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(24);
        }
        final OverrideCompatibilityInfo basicOverridability = getBasicOverridabilityProblem(superDescriptor, subDescriptor);
        if (basicOverridability != null) {
            final OverrideCompatibilityInfo overrideCompatibilityInfo = basicOverridability;
            if (overrideCompatibilityInfo == null) {
                $$$reportNull$$$0(25);
            }
            return overrideCompatibilityInfo;
        }
        final List<KotlinType> superValueParameters = compiledValueParameters(superDescriptor);
        final List<KotlinType> subValueParameters = compiledValueParameters(subDescriptor);
        final List<TypeParameterDescriptor> superTypeParameters = superDescriptor.getTypeParameters();
        final List<TypeParameterDescriptor> subTypeParameters = subDescriptor.getTypeParameters();
        if (superTypeParameters.size() != subTypeParameters.size()) {
            for (int i = 0; i < superValueParameters.size(); ++i) {
                if (!KotlinTypeChecker.DEFAULT.equalTypes(superValueParameters.get(i), subValueParameters.get(i))) {
                    final OverrideCompatibilityInfo incompatible = OverrideCompatibilityInfo.incompatible("Type parameter number mismatch");
                    if (incompatible == null) {
                        $$$reportNull$$$0(26);
                    }
                    return incompatible;
                }
            }
            final OverrideCompatibilityInfo conflict = OverrideCompatibilityInfo.conflict("Type parameter number mismatch");
            if (conflict == null) {
                $$$reportNull$$$0(27);
            }
            return conflict;
        }
        final KotlinTypeChecker typeChecker = this.createTypeChecker(superTypeParameters, subTypeParameters);
        for (int j = 0; j < superTypeParameters.size(); ++j) {
            if (!areTypeParametersEquivalent(superTypeParameters.get(j), subTypeParameters.get(j), typeChecker)) {
                final OverrideCompatibilityInfo incompatible2 = OverrideCompatibilityInfo.incompatible("Type parameter bounds mismatch");
                if (incompatible2 == null) {
                    $$$reportNull$$$0(28);
                }
                return incompatible2;
            }
        }
        for (int j = 0; j < superValueParameters.size(); ++j) {
            if (!areTypesEquivalent(superValueParameters.get(j), subValueParameters.get(j), typeChecker)) {
                final OverrideCompatibilityInfo incompatible3 = OverrideCompatibilityInfo.incompatible("Value parameter type mismatch");
                if (incompatible3 == null) {
                    $$$reportNull$$$0(29);
                }
                return incompatible3;
            }
        }
        if (superDescriptor instanceof FunctionDescriptor && subDescriptor instanceof FunctionDescriptor && ((FunctionDescriptor)superDescriptor).isSuspend() != ((FunctionDescriptor)subDescriptor).isSuspend()) {
            final OverrideCompatibilityInfo conflict2 = OverrideCompatibilityInfo.conflict("Incompatible suspendability");
            if (conflict2 == null) {
                $$$reportNull$$$0(30);
            }
            return conflict2;
        }
        if (checkReturnType) {
            final KotlinType superReturnType = superDescriptor.getReturnType();
            final KotlinType subReturnType = subDescriptor.getReturnType();
            if (superReturnType != null && subReturnType != null) {
                final boolean bothErrors = KotlinTypeKt.isError(subReturnType) && KotlinTypeKt.isError(superReturnType);
                if (!bothErrors && !typeChecker.isSubtypeOf(subReturnType, superReturnType)) {
                    final OverrideCompatibilityInfo conflict3 = OverrideCompatibilityInfo.conflict("Return type mismatch");
                    if (conflict3 == null) {
                        $$$reportNull$$$0(31);
                    }
                    return conflict3;
                }
            }
        }
        final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.success();
        if (success == null) {
            $$$reportNull$$$0(32);
        }
        return success;
    }
    
    @Nullable
    public static OverrideCompatibilityInfo getBasicOverridabilityProblem(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(33);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(34);
        }
        if ((superDescriptor instanceof FunctionDescriptor && !(subDescriptor instanceof FunctionDescriptor)) || (superDescriptor instanceof PropertyDescriptor && !(subDescriptor instanceof PropertyDescriptor))) {
            return OverrideCompatibilityInfo.incompatible("Member kind mismatch");
        }
        if (!(superDescriptor instanceof FunctionDescriptor) && !(superDescriptor instanceof PropertyDescriptor)) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + superDescriptor);
        }
        if (!superDescriptor.getName().equals(subDescriptor.getName())) {
            return OverrideCompatibilityInfo.incompatible("Name mismatch");
        }
        final OverrideCompatibilityInfo receiverAndParameterResult = checkReceiverAndParameterCount(superDescriptor, subDescriptor);
        if (receiverAndParameterResult != null) {
            return receiverAndParameterResult;
        }
        return null;
    }
    
    @NotNull
    private KotlinTypeChecker createTypeChecker(@NotNull final List<TypeParameterDescriptor> firstParameters, @NotNull final List<TypeParameterDescriptor> secondParameters) {
        if (firstParameters == null) {
            $$$reportNull$$$0(35);
        }
        if (secondParameters == null) {
            $$$reportNull$$$0(36);
        }
        assert firstParameters.size() == secondParameters.size() : "Should be the same number of type parameters: " + firstParameters + " vs " + secondParameters;
        if (firstParameters.isEmpty()) {
            final KotlinTypeChecker withAxioms = KotlinTypeCheckerImpl.withAxioms(this.equalityAxioms);
            if (withAxioms == null) {
                $$$reportNull$$$0(37);
            }
            return withAxioms;
        }
        final Map<TypeConstructor, TypeConstructor> matchingTypeConstructors = new HashMap<TypeConstructor, TypeConstructor>();
        for (int i = 0; i < firstParameters.size(); ++i) {
            matchingTypeConstructors.put(firstParameters.get(i).getTypeConstructor(), secondParameters.get(i).getTypeConstructor());
        }
        final KotlinTypeChecker withAxioms2 = KotlinTypeCheckerImpl.withAxioms(new KotlinTypeChecker.TypeConstructorEquality() {
            @Override
            public boolean equals(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
                if (a == null) {
                    $$$reportNull$$$0(0);
                }
                if (b == null) {
                    $$$reportNull$$$0(1);
                }
                if (OverridingUtil.this.equalityAxioms.equals(a, b)) {
                    return true;
                }
                final TypeConstructor img1 = matchingTypeConstructors.get(a);
                final TypeConstructor img2 = matchingTypeConstructors.get(b);
                return (img1 != null && img1.equals(b)) || (img2 != null && img2.equals(a));
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] array = new Object[3];
                switch (n) {
                    default: {
                        array[0] = "a";
                        break;
                    }
                    case 1: {
                        array[0] = "b";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$3";
                array[2] = "equals";
                throw new IllegalArgumentException(String.format(s, array));
            }
        });
        if (withAxioms2 == null) {
            $$$reportNull$$$0(38);
        }
        return withAxioms2;
    }
    
    @Nullable
    private static OverrideCompatibilityInfo checkReceiverAndParameterCount(final CallableDescriptor superDescriptor, final CallableDescriptor subDescriptor) {
        if (superDescriptor.getExtensionReceiverParameter() == null != (subDescriptor.getExtensionReceiverParameter() == null)) {
            return OverrideCompatibilityInfo.incompatible("Receiver presence mismatch");
        }
        if (superDescriptor.getValueParameters().size() != subDescriptor.getValueParameters().size()) {
            return OverrideCompatibilityInfo.incompatible("Value parameter number mismatch");
        }
        return null;
    }
    
    private static boolean areTypesEquivalent(@NotNull final KotlinType typeInSuper, @NotNull final KotlinType typeInSub, @NotNull final KotlinTypeChecker typeChecker) {
        if (typeInSuper == null) {
            $$$reportNull$$$0(39);
        }
        if (typeInSub == null) {
            $$$reportNull$$$0(40);
        }
        if (typeChecker == null) {
            $$$reportNull$$$0(41);
        }
        final boolean bothErrors = KotlinTypeKt.isError(typeInSuper) && KotlinTypeKt.isError(typeInSub);
        return bothErrors || typeChecker.equalTypes(typeInSuper, typeInSub);
    }
    
    private static boolean areTypeParametersEquivalent(@NotNull final TypeParameterDescriptor superTypeParameter, @NotNull final TypeParameterDescriptor subTypeParameter, @NotNull final KotlinTypeChecker typeChecker) {
        if (superTypeParameter == null) {
            $$$reportNull$$$0(42);
        }
        if (subTypeParameter == null) {
            $$$reportNull$$$0(43);
        }
        if (typeChecker == null) {
            $$$reportNull$$$0(44);
        }
        final List<KotlinType> superBounds = superTypeParameter.getUpperBounds();
        final List<KotlinType> subBounds = new ArrayList<KotlinType>(subTypeParameter.getUpperBounds());
        if (superBounds.size() != subBounds.size()) {
            return false;
        }
    Label_0075:
        for (final KotlinType superBound : superBounds) {
            final ListIterator<KotlinType> it = subBounds.listIterator();
            while (it.hasNext()) {
                final KotlinType subBound = it.next();
                if (areTypesEquivalent(superBound, subBound, typeChecker)) {
                    it.remove();
                    continue Label_0075;
                }
            }
            return false;
        }
        return true;
    }
    
    private static List<KotlinType> compiledValueParameters(final CallableDescriptor callableDescriptor) {
        final ReceiverParameterDescriptor receiverParameter = callableDescriptor.getExtensionReceiverParameter();
        final List<KotlinType> parameters = new ArrayList<KotlinType>();
        if (receiverParameter != null) {
            parameters.add(receiverParameter.getType());
        }
        for (final ValueParameterDescriptor valueParameterDescriptor : callableDescriptor.getValueParameters()) {
            parameters.add(valueParameterDescriptor.getType());
        }
        return parameters;
    }
    
    public static void generateOverridesInFunctionGroup(@NotNull final Name name, @NotNull final Collection<? extends CallableMemberDescriptor> membersFromSupertypes, @NotNull final Collection<? extends CallableMemberDescriptor> membersFromCurrent, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (name == null) {
            $$$reportNull$$$0(45);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(46);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(47);
        }
        if (current == null) {
            $$$reportNull$$$0(48);
        }
        if (strategy == null) {
            $$$reportNull$$$0(49);
        }
        final Collection<CallableMemberDescriptor> notOverridden = new LinkedHashSet<CallableMemberDescriptor>(membersFromSupertypes);
        for (final CallableMemberDescriptor fromCurrent : membersFromCurrent) {
            final Collection<CallableMemberDescriptor> bound = extractAndBindOverridesForMember(fromCurrent, membersFromSupertypes, current, strategy);
            notOverridden.removeAll(bound);
        }
        createAndBindFakeOverrides(current, notOverridden, strategy);
    }
    
    public static boolean isVisibleForOverride(@NotNull final MemberDescriptor overriding, @NotNull final MemberDescriptor fromSuper) {
        if (overriding == null) {
            $$$reportNull$$$0(50);
        }
        if (fromSuper == null) {
            $$$reportNull$$$0(51);
        }
        return !Visibilities.isPrivate(fromSuper.getVisibility()) && Visibilities.isVisibleIgnoringReceiver(fromSuper, overriding);
    }
    
    private static Collection<CallableMemberDescriptor> extractAndBindOverridesForMember(@NotNull final CallableMemberDescriptor fromCurrent, @NotNull final Collection<? extends CallableMemberDescriptor> descriptorsFromSuper, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (fromCurrent == null) {
            $$$reportNull$$$0(52);
        }
        if (descriptorsFromSuper == null) {
            $$$reportNull$$$0(53);
        }
        if (current == null) {
            $$$reportNull$$$0(54);
        }
        if (strategy == null) {
            $$$reportNull$$$0(55);
        }
        final Collection<CallableMemberDescriptor> bound = new ArrayList<CallableMemberDescriptor>(descriptorsFromSuper.size());
        final Collection<CallableMemberDescriptor> overridden = (Collection<CallableMemberDescriptor>)SmartSet.create();
        for (final CallableMemberDescriptor fromSupertype : descriptorsFromSuper) {
            final OverrideCompatibilityInfo.Result result = OverridingUtil.DEFAULT.isOverridableBy(fromSupertype, fromCurrent, current).getResult();
            final boolean isVisibleForOverride = isVisibleForOverride(fromCurrent, fromSupertype);
            switch (result) {
                case OVERRIDABLE: {
                    if (isVisibleForOverride) {
                        overridden.add(fromSupertype);
                    }
                    bound.add(fromSupertype);
                    continue;
                }
                case CONFLICT: {
                    if (isVisibleForOverride) {
                        strategy.overrideConflict(fromSupertype, fromCurrent);
                    }
                    bound.add(fromSupertype);
                    continue;
                }
            }
        }
        strategy.setOverriddenDescriptors(fromCurrent, overridden);
        return bound;
    }
    
    private static boolean allHasSameContainingDeclaration(@NotNull final Collection<CallableMemberDescriptor> notOverridden) {
        if (notOverridden == null) {
            $$$reportNull$$$0(56);
        }
        if (notOverridden.size() < 2) {
            return true;
        }
        final DeclarationDescriptor containingDeclaration = notOverridden.iterator().next().getContainingDeclaration();
        return CollectionsKt___CollectionsKt.all((Iterable<?>)notOverridden, (Function1<? super Object, Boolean>)new Function1<CallableMemberDescriptor, Boolean>() {
            @Override
            public Boolean invoke(final CallableMemberDescriptor descriptor) {
                return descriptor.getContainingDeclaration() == containingDeclaration;
            }
        });
    }
    
    private static void createAndBindFakeOverrides(@NotNull final ClassDescriptor current, @NotNull final Collection<CallableMemberDescriptor> notOverridden, @NotNull final OverridingStrategy strategy) {
        if (current == null) {
            $$$reportNull$$$0(57);
        }
        if (notOverridden == null) {
            $$$reportNull$$$0(58);
        }
        if (strategy == null) {
            $$$reportNull$$$0(59);
        }
        if (allHasSameContainingDeclaration(notOverridden)) {
            for (final CallableMemberDescriptor descriptor : notOverridden) {
                createAndBindFakeOverride(Collections.singleton(descriptor), current, strategy);
            }
            return;
        }
        final Queue<CallableMemberDescriptor> fromSuperQueue = new LinkedList<CallableMemberDescriptor>(notOverridden);
        while (!fromSuperQueue.isEmpty()) {
            final CallableMemberDescriptor notOverriddenFromSuper = VisibilityUtilKt.findMemberWithMaxVisibility(fromSuperQueue);
            final Collection<CallableMemberDescriptor> overridables = extractMembersOverridableInBothWays(notOverriddenFromSuper, fromSuperQueue, strategy);
            createAndBindFakeOverride(overridables, current, strategy);
        }
    }
    
    public static boolean isMoreSpecific(@NotNull final CallableDescriptor a, @NotNull final CallableDescriptor b) {
        if (a == null) {
            $$$reportNull$$$0(60);
        }
        if (b == null) {
            $$$reportNull$$$0(61);
        }
        final KotlinType aReturnType = a.getReturnType();
        final KotlinType bReturnType = b.getReturnType();
        assert aReturnType != null : "Return type of " + a + " is null";
        assert bReturnType != null : "Return type of " + b + " is null";
        if (!isVisibilityMoreSpecific(a, b)) {
            return false;
        }
        if (a instanceof FunctionDescriptor) {
            assert b instanceof FunctionDescriptor : "b is " + b.getClass();
            return isReturnTypeMoreSpecific(a, aReturnType, b, bReturnType);
        }
        else {
            if (!(a instanceof PropertyDescriptor)) {
                throw new IllegalArgumentException("Unexpected callable: " + a.getClass());
            }
            assert b instanceof PropertyDescriptor : "b is " + b.getClass();
            final PropertyDescriptor pa = (PropertyDescriptor)a;
            final PropertyDescriptor pb = (PropertyDescriptor)b;
            if (!isAccessorMoreSpecific(pa.getSetter(), pb.getSetter())) {
                return false;
            }
            if (pa.isVar() && pb.isVar()) {
                return OverridingUtil.DEFAULT.createTypeChecker(a.getTypeParameters(), b.getTypeParameters()).equalTypes(aReturnType, bReturnType);
            }
            return (pa.isVar() || !pb.isVar()) && isReturnTypeMoreSpecific(a, aReturnType, b, bReturnType);
        }
    }
    
    private static boolean isVisibilityMoreSpecific(@NotNull final DeclarationDescriptorWithVisibility a, @NotNull final DeclarationDescriptorWithVisibility b) {
        if (a == null) {
            $$$reportNull$$$0(62);
        }
        if (b == null) {
            $$$reportNull$$$0(63);
        }
        final Integer result = Visibilities.compare(a.getVisibility(), b.getVisibility());
        return result == null || result >= 0;
    }
    
    private static boolean isAccessorMoreSpecific(@Nullable final PropertyAccessorDescriptor a, @Nullable final PropertyAccessorDescriptor b) {
        return a == null || b == null || isVisibilityMoreSpecific(a, b);
    }
    
    private static boolean isMoreSpecificThenAllOf(@NotNull final CallableDescriptor candidate, @NotNull final Collection<CallableDescriptor> descriptors) {
        if (candidate == null) {
            $$$reportNull$$$0(64);
        }
        if (descriptors == null) {
            $$$reportNull$$$0(65);
        }
        for (final CallableDescriptor descriptor : descriptors) {
            if (!isMoreSpecific(candidate, descriptor)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isReturnTypeMoreSpecific(@NotNull final CallableDescriptor a, @NotNull final KotlinType aReturnType, @NotNull final CallableDescriptor b, @NotNull final KotlinType bReturnType) {
        if (a == null) {
            $$$reportNull$$$0(66);
        }
        if (aReturnType == null) {
            $$$reportNull$$$0(67);
        }
        if (b == null) {
            $$$reportNull$$$0(68);
        }
        if (bReturnType == null) {
            $$$reportNull$$$0(69);
        }
        final KotlinTypeChecker typeChecker = OverridingUtil.DEFAULT.createTypeChecker(a.getTypeParameters(), b.getTypeParameters());
        return typeChecker.isSubtypeOf(aReturnType, bReturnType);
    }
    
    @NotNull
    public static <H> H selectMostSpecificMember(@NotNull final Collection<H> overridables, @NotNull final Function1<H, CallableDescriptor> descriptorByHandle) {
        if (overridables == null) {
            $$$reportNull$$$0(70);
        }
        if (descriptorByHandle == null) {
            $$$reportNull$$$0(71);
        }
        assert !overridables.isEmpty() : "Should have at least one overridable descriptor";
        if (overridables.size() == 1) {
            final Object first = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)overridables);
            if (first == null) {
                $$$reportNull$$$0(72);
            }
            return (H)first;
        }
        final Collection<H> candidates = new ArrayList<H>(2);
        final List<CallableDescriptor> callableMemberDescriptors = CollectionsKt___CollectionsKt.map((Iterable<?>)overridables, (Function1<? super Object, ? extends CallableDescriptor>)descriptorByHandle);
        H transitivelyMostSpecific = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)overridables);
        final CallableDescriptor transitivelyMostSpecificDescriptor = descriptorByHandle.invoke(transitivelyMostSpecific);
        for (final H overridable : overridables) {
            final CallableDescriptor descriptor = descriptorByHandle.invoke(overridable);
            if (isMoreSpecificThenAllOf(descriptor, callableMemberDescriptors)) {
                candidates.add(overridable);
            }
            if (isMoreSpecific(descriptor, transitivelyMostSpecificDescriptor) && !isMoreSpecific(transitivelyMostSpecificDescriptor, descriptor)) {
                transitivelyMostSpecific = overridable;
            }
        }
        if (candidates.isEmpty()) {
            final H h = transitivelyMostSpecific;
            if (h == null) {
                $$$reportNull$$$0(73);
            }
            return h;
        }
        if (candidates.size() == 1) {
            final Object first2 = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)candidates);
            if (first2 == null) {
                $$$reportNull$$$0(74);
            }
            return (H)first2;
        }
        H firstNonFlexible = null;
        for (final H candidate : candidates) {
            if (!FlexibleTypesKt.isFlexible(descriptorByHandle.invoke(candidate).getReturnType())) {
                firstNonFlexible = candidate;
                break;
            }
        }
        if (firstNonFlexible != null) {
            final H h2 = firstNonFlexible;
            if (h2 == null) {
                $$$reportNull$$$0(75);
            }
            return h2;
        }
        final Object first3 = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)candidates);
        if (first3 == null) {
            $$$reportNull$$$0(76);
        }
        return (H)first3;
    }
    
    private static void createAndBindFakeOverride(@NotNull final Collection<CallableMemberDescriptor> overridables, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (overridables == null) {
            $$$reportNull$$$0(77);
        }
        if (current == null) {
            $$$reportNull$$$0(78);
        }
        if (strategy == null) {
            $$$reportNull$$$0(79);
        }
        final Collection<CallableMemberDescriptor> visibleOverridables = filterVisibleFakeOverrides(current, overridables);
        final boolean allInvisible = visibleOverridables.isEmpty();
        final Collection<CallableMemberDescriptor> effectiveOverridden = allInvisible ? overridables : visibleOverridables;
        final Modality modality = determineModalityForFakeOverride(effectiveOverridden, current);
        final Visibility visibility = allInvisible ? Visibilities.INVISIBLE_FAKE : Visibilities.INHERITED;
        final CallableMemberDescriptor mostSpecific = selectMostSpecificMember(effectiveOverridden, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            @Override
            public CallableMemberDescriptor invoke(final CallableMemberDescriptor descriptor) {
                return descriptor;
            }
        });
        final CallableMemberDescriptor fakeOverride = mostSpecific.copy(current, modality, visibility, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
        strategy.setOverriddenDescriptors(fakeOverride, effectiveOverridden);
        assert !fakeOverride.getOverriddenDescriptors().isEmpty() : "Overridden descriptors should be set for " + CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
        strategy.addFakeOverride(fakeOverride);
    }
    
    @NotNull
    private static Modality determineModalityForFakeOverride(@NotNull final Collection<CallableMemberDescriptor> descriptors, @NotNull final ClassDescriptor current) {
        if (descriptors == null) {
            $$$reportNull$$$0(80);
        }
        if (current == null) {
            $$$reportNull$$$0(81);
        }
        boolean hasOpen = false;
        boolean hasAbstract = false;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            switch (descriptor.getModality()) {
                case FINAL: {
                    final Modality final1 = Modality.FINAL;
                    if (final1 == null) {
                        $$$reportNull$$$0(82);
                    }
                    return final1;
                }
                case SEALED: {
                    throw new IllegalStateException("Member cannot have SEALED modality: " + descriptor);
                }
                case OPEN: {
                    hasOpen = true;
                    continue;
                }
                case ABSTRACT: {
                    hasAbstract = true;
                    continue;
                }
            }
        }
        final boolean transformAbstractToClassModality = current.isExpect() && current.getModality() != Modality.ABSTRACT && current.getModality() != Modality.SEALED;
        if (hasOpen && !hasAbstract) {
            final Modality open = Modality.OPEN;
            if (open == null) {
                $$$reportNull$$$0(83);
            }
            return open;
        }
        if (!hasOpen && hasAbstract) {
            final Modality modality = transformAbstractToClassModality ? current.getModality() : Modality.ABSTRACT;
            if (modality == null) {
                $$$reportNull$$$0(84);
            }
            return modality;
        }
        final Set<CallableMemberDescriptor> allOverriddenDeclarations = new HashSet<CallableMemberDescriptor>();
        for (final CallableMemberDescriptor descriptor2 : descriptors) {
            allOverriddenDeclarations.addAll(getOverriddenDeclarations(descriptor2));
        }
        return getMinimalModality(filterOutOverridden(allOverriddenDeclarations), transformAbstractToClassModality, current.getModality());
    }
    
    @NotNull
    private static Modality getMinimalModality(@NotNull final Collection<CallableMemberDescriptor> descriptors, final boolean transformAbstractToClassModality, @NotNull final Modality classModality) {
        if (descriptors == null) {
            $$$reportNull$$$0(85);
        }
        if (classModality == null) {
            $$$reportNull$$$0(86);
        }
        Modality result = Modality.ABSTRACT;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final Modality effectiveModality = (transformAbstractToClassModality && descriptor.getModality() == Modality.ABSTRACT) ? classModality : descriptor.getModality();
            if (effectiveModality.compareTo(result) < 0) {
                result = effectiveModality;
            }
        }
        final Modality modality = result;
        if (modality == null) {
            $$$reportNull$$$0(87);
        }
        return modality;
    }
    
    @NotNull
    private static Collection<CallableMemberDescriptor> filterVisibleFakeOverrides(@NotNull final ClassDescriptor current, @NotNull final Collection<CallableMemberDescriptor> toFilter) {
        if (current == null) {
            $$$reportNull$$$0(88);
        }
        if (toFilter == null) {
            $$$reportNull$$$0(89);
        }
        final List<Object> filter = CollectionsKt___CollectionsKt.filter((Iterable<?>)toFilter, (Function1<? super Object, Boolean>)new Function1<CallableMemberDescriptor, Boolean>() {
            @Override
            public Boolean invoke(final CallableMemberDescriptor descriptor) {
                return !Visibilities.isPrivate(descriptor.getVisibility()) && Visibilities.isVisibleIgnoringReceiver(descriptor, current);
            }
        });
        if (filter == null) {
            $$$reportNull$$$0(90);
        }
        return (Collection<CallableMemberDescriptor>)filter;
    }
    
    @NotNull
    public static <H> Collection<H> extractMembersOverridableInBothWays(@NotNull final H overrider, @NotNull final Collection<H> extractFrom, @NotNull final Function1<H, CallableDescriptor> descriptorByHandle, @NotNull final Function1<H, Unit> onConflict) {
        if (overrider == null) {
            $$$reportNull$$$0(91);
        }
        if (extractFrom == null) {
            $$$reportNull$$$0(92);
        }
        if (descriptorByHandle == null) {
            $$$reportNull$$$0(93);
        }
        if (onConflict == null) {
            $$$reportNull$$$0(94);
        }
        final Collection<H> overridable = new ArrayList<H>();
        overridable.add(overrider);
        final CallableDescriptor overriderDescriptor = descriptorByHandle.invoke(overrider);
        final Iterator<H> iterator = extractFrom.iterator();
        while (iterator.hasNext()) {
            final H candidate = iterator.next();
            final CallableDescriptor candidateDescriptor = descriptorByHandle.invoke(candidate);
            if (overrider == candidate) {
                iterator.remove();
            }
            else {
                final OverrideCompatibilityInfo.Result finalResult = getBothWaysOverridability(overriderDescriptor, candidateDescriptor);
                if (finalResult == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    overridable.add(candidate);
                    iterator.remove();
                }
                else {
                    if (finalResult != OverrideCompatibilityInfo.Result.CONFLICT) {
                        continue;
                    }
                    onConflict.invoke(candidate);
                    iterator.remove();
                }
            }
        }
        final Collection<H> collection = overridable;
        if (collection == null) {
            $$$reportNull$$$0(95);
        }
        return collection;
    }
    
    @Nullable
    public static OverrideCompatibilityInfo.Result getBothWaysOverridability(final CallableDescriptor overriderDescriptor, final CallableDescriptor candidateDescriptor) {
        final OverrideCompatibilityInfo.Result result1 = OverridingUtil.DEFAULT.isOverridableBy(candidateDescriptor, overriderDescriptor, null).getResult();
        final OverrideCompatibilityInfo.Result result2 = OverridingUtil.DEFAULT.isOverridableBy(overriderDescriptor, candidateDescriptor, null).getResult();
        return (result1 == OverrideCompatibilityInfo.Result.OVERRIDABLE && result2 == OverrideCompatibilityInfo.Result.OVERRIDABLE) ? OverrideCompatibilityInfo.Result.OVERRIDABLE : ((result1 == OverrideCompatibilityInfo.Result.CONFLICT || result2 == OverrideCompatibilityInfo.Result.CONFLICT) ? OverrideCompatibilityInfo.Result.CONFLICT : OverrideCompatibilityInfo.Result.INCOMPATIBLE);
    }
    
    @NotNull
    private static Collection<CallableMemberDescriptor> extractMembersOverridableInBothWays(@NotNull final CallableMemberDescriptor overrider, @NotNull final Queue<CallableMemberDescriptor> extractFrom, @NotNull final OverridingStrategy strategy) {
        if (overrider == null) {
            $$$reportNull$$$0(96);
        }
        if (extractFrom == null) {
            $$$reportNull$$$0(97);
        }
        if (strategy == null) {
            $$$reportNull$$$0(98);
        }
        return extractMembersOverridableInBothWays(overrider, extractFrom, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            @Override
            public CallableDescriptor invoke(final CallableMemberDescriptor descriptor) {
                return descriptor;
            }
        }, new Function1<CallableMemberDescriptor, Unit>() {
            @Override
            public Unit invoke(final CallableMemberDescriptor descriptor) {
                strategy.inheritanceConflict(overrider, descriptor);
                return Unit.INSTANCE;
            }
        });
    }
    
    public static void resolveUnknownVisibilityForMember(@NotNull final CallableMemberDescriptor memberDescriptor, @Nullable final Function1<CallableMemberDescriptor, Unit> cannotInferVisibility) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(99);
        }
        for (final CallableMemberDescriptor descriptor : memberDescriptor.getOverriddenDescriptors()) {
            if (descriptor.getVisibility() == Visibilities.INHERITED) {
                resolveUnknownVisibilityForMember(descriptor, cannotInferVisibility);
            }
        }
        if (memberDescriptor.getVisibility() != Visibilities.INHERITED) {
            return;
        }
        final Visibility maxVisibility = computeVisibilityToInherit(memberDescriptor);
        Visibility visibilityToInherit;
        if (maxVisibility == null) {
            if (cannotInferVisibility != null) {
                cannotInferVisibility.invoke(memberDescriptor);
            }
            visibilityToInherit = Visibilities.PUBLIC;
        }
        else {
            visibilityToInherit = maxVisibility;
        }
        if (memberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl)memberDescriptor).setVisibility(visibilityToInherit);
            for (final PropertyAccessorDescriptor accessor : ((PropertyDescriptor)memberDescriptor).getAccessors()) {
                resolveUnknownVisibilityForMember(accessor, (maxVisibility == null) ? null : cannotInferVisibility);
            }
        }
        else if (memberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl)memberDescriptor).setVisibility(visibilityToInherit);
        }
        else {
            assert memberDescriptor instanceof PropertyAccessorDescriptorImpl;
            final PropertyAccessorDescriptorImpl propertyAccessorDescriptor = (PropertyAccessorDescriptorImpl)memberDescriptor;
            propertyAccessorDescriptor.setVisibility(visibilityToInherit);
            if (visibilityToInherit != propertyAccessorDescriptor.getCorrespondingProperty().getVisibility()) {
                propertyAccessorDescriptor.setDefault(false);
            }
        }
    }
    
    @Nullable
    private static Visibility computeVisibilityToInherit(@NotNull final CallableMemberDescriptor memberDescriptor) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(100);
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = memberDescriptor.getOverriddenDescriptors();
        final Visibility maxVisibility = findMaxVisibility(overriddenDescriptors);
        if (maxVisibility == null) {
            return null;
        }
        if (memberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            for (final CallableMemberDescriptor overridden : overriddenDescriptors) {
                if (overridden.getModality() != Modality.ABSTRACT && !overridden.getVisibility().equals(maxVisibility)) {
                    return null;
                }
            }
            return maxVisibility;
        }
        return maxVisibility.normalize();
    }
    
    @Nullable
    public static Visibility findMaxVisibility(@NotNull final Collection<? extends CallableMemberDescriptor> descriptors) {
        if (descriptors == null) {
            $$$reportNull$$$0(101);
        }
        if (descriptors.isEmpty()) {
            return Visibilities.DEFAULT_VISIBILITY;
        }
        Visibility maxVisibility = null;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final Visibility visibility = descriptor.getVisibility();
            assert visibility != Visibilities.INHERITED : "Visibility should have been computed for " + descriptor;
            if (maxVisibility == null) {
                maxVisibility = visibility;
            }
            else {
                final Integer compareResult = Visibilities.compare(visibility, maxVisibility);
                if (compareResult == null) {
                    maxVisibility = null;
                }
                else {
                    if (compareResult <= 0) {
                        continue;
                    }
                    maxVisibility = visibility;
                }
            }
        }
        if (maxVisibility == null) {
            return null;
        }
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final Integer compareResult2 = Visibilities.compare(maxVisibility, descriptor.getVisibility());
            if (compareResult2 == null || compareResult2 < 0) {
                return null;
            }
        }
        return maxVisibility;
    }
    
    static {
        EXTERNAL_CONDITIONS = CollectionsKt___CollectionsKt.toList((Iterable<? extends ExternalOverridabilityCondition>)ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));
        DEFAULT = new OverridingUtil(new KotlinTypeChecker.TypeConstructorEquality() {
            @Override
            public boolean equals(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
                if (a == null) {
                    $$$reportNull$$$0(0);
                }
                if (b == null) {
                    $$$reportNull$$$0(1);
                }
                return a.equals(b);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] array = new Object[3];
                switch (n) {
                    default: {
                        array[0] = "a";
                        break;
                    }
                    case 1: {
                        array[0] = "b";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
                array[2] = "equals";
                throw new IllegalArgumentException(String.format(s, array));
            }
        });
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  5,  9,  14,  17,  18,  19,  20,  21,  
                 22,  25,  26,  27,  28,  29,  30,  31,  
                 32,  37,  38,  72,  73,  74,  75,  76,  
                 82,  83,  84,  87,  90,  95 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "equalityAxioms";
                break;
            }
            case 1:
            case 2: {
                array[0] = "candidateSet";
                break;
            }
            case 3: {
                array[0] = "transformFirst";
                break;
            }
            case 4:
            case 5:
            case 9:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 37:
            case 38:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 82:
            case 83:
            case 84:
            case 87:
            case 90:
            case 95: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 6: {
                array[0] = "f";
                break;
            }
            case 7: {
                array[0] = "g";
                break;
            }
            case 8:
            case 10: {
                array[0] = "descriptor";
                break;
            }
            case 11: {
                array[0] = "result";
                break;
            }
            case 12:
            case 15:
            case 23:
            case 33: {
                array[0] = "superDescriptor";
                break;
            }
            case 13:
            case 16:
            case 24:
            case 34: {
                array[0] = "subDescriptor";
                break;
            }
            case 35: {
                array[0] = "firstParameters";
                break;
            }
            case 36: {
                array[0] = "secondParameters";
                break;
            }
            case 39: {
                array[0] = "typeInSuper";
                break;
            }
            case 40: {
                array[0] = "typeInSub";
                break;
            }
            case 41:
            case 44: {
                array[0] = "typeChecker";
                break;
            }
            case 42: {
                array[0] = "superTypeParameter";
                break;
            }
            case 43: {
                array[0] = "subTypeParameter";
                break;
            }
            case 45: {
                array[0] = "name";
                break;
            }
            case 46: {
                array[0] = "membersFromSupertypes";
                break;
            }
            case 47: {
                array[0] = "membersFromCurrent";
                break;
            }
            case 48:
            case 54:
            case 57:
            case 78:
            case 81:
            case 88: {
                array[0] = "current";
                break;
            }
            case 49:
            case 55:
            case 59:
            case 79:
            case 98: {
                array[0] = "strategy";
                break;
            }
            case 50: {
                array[0] = "overriding";
                break;
            }
            case 51: {
                array[0] = "fromSuper";
                break;
            }
            case 52: {
                array[0] = "fromCurrent";
                break;
            }
            case 53: {
                array[0] = "descriptorsFromSuper";
                break;
            }
            case 56:
            case 58: {
                array[0] = "notOverridden";
                break;
            }
            case 60:
            case 62:
            case 66: {
                array[0] = "a";
                break;
            }
            case 61:
            case 63:
            case 68: {
                array[0] = "b";
                break;
            }
            case 64: {
                array[0] = "candidate";
                break;
            }
            case 65:
            case 80:
            case 85:
            case 101: {
                array[0] = "descriptors";
                break;
            }
            case 67: {
                array[0] = "aReturnType";
                break;
            }
            case 69: {
                array[0] = "bReturnType";
                break;
            }
            case 70:
            case 77: {
                array[0] = "overridables";
                break;
            }
            case 71:
            case 93: {
                array[0] = "descriptorByHandle";
                break;
            }
            case 86: {
                array[0] = "classModality";
                break;
            }
            case 89: {
                array[0] = "toFilter";
                break;
            }
            case 91:
            case 96: {
                array[0] = "overrider";
                break;
            }
            case 92:
            case 97: {
                array[0] = "extractFrom";
                break;
            }
            case 94: {
                array[0] = "onConflict";
                break;
            }
            case 99:
            case 100: {
                array[0] = "memberDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 4:
            case 5: {
                array[1] = "filterOverrides";
                break;
            }
            case 9: {
                array[1] = "getOverriddenDeclarations";
                break;
            }
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22: {
                array[1] = "isOverridableBy";
                break;
            }
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32: {
                array[1] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 37:
            case 38: {
                array[1] = "createTypeChecker";
                break;
            }
            case 72:
            case 73:
            case 74:
            case 75:
            case 76: {
                array[1] = "selectMostSpecificMember";
                break;
            }
            case 82:
            case 83:
            case 84: {
                array[1] = "determineModalityForFakeOverride";
                break;
            }
            case 87: {
                array[1] = "getMinimalModality";
                break;
            }
            case 90: {
                array[1] = "filterVisibleFakeOverrides";
                break;
            }
            case 95: {
                array[1] = "extractMembersOverridableInBothWays";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "createWithEqualityAxioms";
                break;
            }
            case 1: {
                array[2] = "filterOutOverridden";
                break;
            }
            case 2:
            case 3: {
                array[2] = "filterOverrides";
                break;
            }
            case 4:
            case 5:
            case 9:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 37:
            case 38:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 82:
            case 83:
            case 84:
            case 87:
            case 90:
            case 95: {
                break;
            }
            case 6:
            case 7: {
                array[2] = "overrides";
                break;
            }
            case 8: {
                array[2] = "getOverriddenDeclarations";
                break;
            }
            case 10:
            case 11: {
                array[2] = "collectOverriddenDeclarations";
                break;
            }
            case 12:
            case 13:
            case 15:
            case 16: {
                array[2] = "isOverridableBy";
                break;
            }
            case 23:
            case 24: {
                array[2] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 33:
            case 34: {
                array[2] = "getBasicOverridabilityProblem";
                break;
            }
            case 35:
            case 36: {
                array[2] = "createTypeChecker";
                break;
            }
            case 39:
            case 40:
            case 41: {
                array[2] = "areTypesEquivalent";
                break;
            }
            case 42:
            case 43:
            case 44: {
                array[2] = "areTypeParametersEquivalent";
                break;
            }
            case 45:
            case 46:
            case 47:
            case 48:
            case 49: {
                array[2] = "generateOverridesInFunctionGroup";
                break;
            }
            case 50:
            case 51: {
                array[2] = "isVisibleForOverride";
                break;
            }
            case 52:
            case 53:
            case 54:
            case 55: {
                array[2] = "extractAndBindOverridesForMember";
                break;
            }
            case 56: {
                array[2] = "allHasSameContainingDeclaration";
                break;
            }
            case 57:
            case 58:
            case 59: {
                array[2] = "createAndBindFakeOverrides";
                break;
            }
            case 60:
            case 61: {
                array[2] = "isMoreSpecific";
                break;
            }
            case 62:
            case 63: {
                array[2] = "isVisibilityMoreSpecific";
                break;
            }
            case 64:
            case 65: {
                array[2] = "isMoreSpecificThenAllOf";
                break;
            }
            case 66:
            case 67:
            case 68:
            case 69: {
                array[2] = "isReturnTypeMoreSpecific";
                break;
            }
            case 70:
            case 71: {
                array[2] = "selectMostSpecificMember";
                break;
            }
            case 77:
            case 78:
            case 79: {
                array[2] = "createAndBindFakeOverride";
                break;
            }
            case 80:
            case 81: {
                array[2] = "determineModalityForFakeOverride";
                break;
            }
            case 85:
            case 86: {
                array[2] = "getMinimalModality";
                break;
            }
            case 88:
            case 89: {
                array[2] = "filterVisibleFakeOverrides";
                break;
            }
            case 91:
            case 92:
            case 93:
            case 94:
            case 96:
            case 97:
            case 98: {
                array[2] = "extractMembersOverridableInBothWays";
                break;
            }
            case 99: {
                array[2] = "resolveUnknownVisibilityForMember";
                break;
            }
            case 100: {
                array[2] = "computeVisibilityToInherit";
                break;
            }
            case 101: {
                array[2] = "findMaxVisibility";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  9,  14,  17,  18,  19,  20,  21,  
                 22,  25,  26,  27,  28,  29,  30,  31,  
                 32,  37,  38,  72,  73,  74,  75,  76,  
                 82,  83,  84,  87,  90,  95 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  5,  9,  14,  17,  18,  19,  20,  21,  
                 22,  25,  26,  27,  28,  29,  30,  31,  
                 32,  37,  38,  72,  73,  74,  75,  76,  
                 82,  83,  84,  87,  90,  95 -> new IllegalStateException(format);
        };
    }
    
    public static class OverrideCompatibilityInfo
    {
        private static final OverrideCompatibilityInfo SUCCESS;
        private final Result overridable;
        private final String debugMessage;
        
        @NotNull
        public static OverrideCompatibilityInfo success() {
            final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.SUCCESS;
            if (success == null) {
                $$$reportNull$$$0(0);
            }
            return success;
        }
        
        @NotNull
        public static OverrideCompatibilityInfo incompatible(@NotNull final String debugMessage) {
            if (debugMessage == null) {
                $$$reportNull$$$0(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, debugMessage);
        }
        
        @NotNull
        public static OverrideCompatibilityInfo conflict(@NotNull final String debugMessage) {
            if (debugMessage == null) {
                $$$reportNull$$$0(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, debugMessage);
        }
        
        public OverrideCompatibilityInfo(@NotNull final Result success, @NotNull final String debugMessage) {
            if (success == null) {
                $$$reportNull$$$0(3);
            }
            if (debugMessage == null) {
                $$$reportNull$$$0(4);
            }
            this.overridable = success;
            this.debugMessage = debugMessage;
        }
        
        @NotNull
        public Result getResult() {
            final Result overridable = this.overridable;
            if (overridable == null) {
                $$$reportNull$$$0(5);
            }
            return overridable;
        }
        
        static {
            SUCCESS = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 2;
                case 1,  2,  3,  4 -> 3;
            }];
            switch (n) {
                default: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                }
                case 1:
                case 2:
                case 4: {
                    array[0] = "debugMessage";
                    break;
                }
                case 3: {
                    array[0] = "success";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "success";
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                }
                case 5: {
                    array[1] = "getResult";
                    break;
                }
                case 6: {
                    array[1] = "getDebugMessage";
                    break;
                }
            }
            switch (n) {
                case 1: {
                    array[2] = "incompatible";
                    break;
                }
                case 2: {
                    array[2] = "conflict";
                    break;
                }
                case 3:
                case 4: {
                    array[2] = "<init>";
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "@NotNull method %s.%s must not return null";
                case 1,  2,  3,  4 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            }, array);
            throw switch (n) {
                default -> new IllegalStateException(format);
                case 1,  2,  3,  4 -> new IllegalArgumentException(format);
            };
        }
        
        public enum Result
        {
            OVERRIDABLE, 
            INCOMPATIBLE, 
            CONFLICT;
        }
    }
}
