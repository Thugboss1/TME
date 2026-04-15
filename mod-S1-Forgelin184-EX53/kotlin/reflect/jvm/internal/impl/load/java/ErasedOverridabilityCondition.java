// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition
{
    @NotNull
    @Override
    public Result isOverridable(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        Intrinsics.checkParameterIsNotNull(superDescriptor, "superDescriptor");
        Intrinsics.checkParameterIsNotNull(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            final List<TypeParameterDescriptor> typeParameters = ((JavaMethodDescriptor)subDescriptor).getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(typeParameters, "subDescriptor.typeParameters");
            if (typeParameters.isEmpty()) {
                final OverridingUtil.OverrideCompatibilityInfo basicOverridabilityProblem = OverridingUtil.getBasicOverridabilityProblem(superDescriptor, subDescriptor);
                final OverridingUtil.OverrideCompatibilityInfo.Result basicOverridability = (basicOverridabilityProblem != null) ? basicOverridabilityProblem.getResult() : null;
                if (basicOverridability != null) {
                    return Result.UNKNOWN;
                }
                final List<ValueParameterDescriptor> valueParameters = ((JavaMethodDescriptor)subDescriptor).getValueParameters();
                Intrinsics.checkExpressionValueIsNotNull(valueParameters, "subDescriptor.valueParameters");
                final Sequence<Object> map = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)valueParameters), (Function1<? super Object, ?>)ErasedOverridabilityCondition$isOverridable$signatureTypes.ErasedOverridabilityCondition$isOverridable$signatureTypes$1.INSTANCE);
                final KotlinType returnType = ((JavaMethodDescriptor)subDescriptor).getReturnType();
                if (returnType == null) {
                    Intrinsics.throwNpe();
                }
                final Sequence<KotlinType> plus = SequencesKt___SequencesKt.plus((Sequence<? extends KotlinType>)map, returnType);
                final ReceiverParameterDescriptor extensionReceiverParameter = ((JavaMethodDescriptor)subDescriptor).getExtensionReceiverParameter();
                final Sequence $this$any$iv;
                final Sequence signatureTypes = $this$any$iv = SequencesKt___SequencesKt.plus((Sequence<?>)plus, (Iterable<?>)CollectionsKt__CollectionsKt.listOfNotNull((extensionReceiverParameter != null) ? extensionReceiverParameter.getType() : null));
                final int $i$f$any = 0;
                while (true) {
                    for (final Object element$iv : $this$any$iv) {
                        final KotlinType it = (KotlinType)element$iv;
                        final int n = 0;
                        if (!it.getArguments().isEmpty() && !(it.unwrap() instanceof RawTypeImpl)) {
                            final boolean b = true;
                            if (b) {
                                return Result.UNKNOWN;
                            }
                            final CallableDescriptor callableDescriptor = superDescriptor.substitute(RawSubstitution.INSTANCE.buildSubstitutor());
                            if (callableDescriptor != null) {
                                CallableDescriptor erasedSuper = callableDescriptor;
                                if (erasedSuper instanceof SimpleFunctionDescriptor) {
                                    final List<TypeParameterDescriptor> typeParameters2 = erasedSuper.getTypeParameters();
                                    Intrinsics.checkExpressionValueIsNotNull(typeParameters2, "erasedSuper.typeParameters");
                                    if (!typeParameters2.isEmpty()) {
                                        final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)((SimpleFunctionDescriptor)erasedSuper).newCopyBuilder().setTypeParameters(CollectionsKt__CollectionsKt.emptyList()).build();
                                        if (build == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        erasedSuper = build;
                                    }
                                }
                                final OverridingUtil.OverrideCompatibilityInfo overridableByWithoutExternalConditions = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(erasedSuper, subDescriptor, false);
                                Intrinsics.checkExpressionValueIsNotNull(overridableByWithoutExternalConditions, "OverridingUtil.DEFAULT.i\u2026er, subDescriptor, false)");
                                final OverridingUtil.OverrideCompatibilityInfo.Result result = overridableByWithoutExternalConditions.getResult();
                                Intrinsics.checkExpressionValueIsNotNull(result, "OverridingUtil.DEFAULT.i\u2026Descriptor, false).result");
                                final OverridingUtil.OverrideCompatibilityInfo.Result overridabilityResult = result;
                                return switch (ErasedOverridabilityCondition$WhenMappings.$EnumSwitchMapping$0[overridabilityResult.ordinal()]) {
                                    case 1 -> Result.OVERRIDABLE;
                                    default -> Result.UNKNOWN;
                                };
                            }
                            return Result.UNKNOWN;
                        }
                    }
                    final boolean b = false;
                    continue;
                }
            }
        }
        return Result.UNKNOWN;
    }
    
    @NotNull
    @Override
    public Contract getContract() {
        return Contract.SUCCESS_ONLY;
    }
}
