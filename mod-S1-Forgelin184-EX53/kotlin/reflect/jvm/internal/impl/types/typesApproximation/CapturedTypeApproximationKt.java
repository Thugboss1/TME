// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.NotNull;

public final class CapturedTypeApproximationKt
{
    private static final TypeProjection toTypeProjection(@NotNull final TypeArgument $this$toTypeProjection) {
        final boolean consistent = $this$toTypeProjection.isConsistent();
        if (_Assertions.ENABLED && !consistent) {
            final int n = 0;
            final DescriptorRenderer descriptorRenderer = DescriptorRenderer.Companion.withOptions((Function1<? super DescriptorRendererOptions, Unit>)CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer.CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1.INSTANCE);
            throw new AssertionError((Object)("Only consistent enhanced type projection can be converted to type projection, but " + '[' + descriptorRenderer.render($this$toTypeProjection.getTypeParameter()) + ": <" + descriptorRenderer.renderType($this$toTypeProjection.getInProjection()) + ", " + descriptorRenderer.renderType($this$toTypeProjection.getOutProjection()) + ">]" + " was found"));
        }
        final CapturedTypeApproximationKt$toTypeProjection.CapturedTypeApproximationKt$toTypeProjection$2 $fun$removeProjectionIfRedundant$2 = new CapturedTypeApproximationKt$toTypeProjection.CapturedTypeApproximationKt$toTypeProjection$2($this$toTypeProjection);
        return Intrinsics.areEqual($this$toTypeProjection.getInProjection(), $this$toTypeProjection.getOutProjection()) ? new TypeProjectionImpl($this$toTypeProjection.getInProjection()) : ((KotlinBuiltIns.isNothing($this$toTypeProjection.getInProjection()) && $this$toTypeProjection.getTypeParameter().getVariance() != Variance.IN_VARIANCE) ? new TypeProjectionImpl($fun$removeProjectionIfRedundant$2.invoke(Variance.OUT_VARIANCE), $this$toTypeProjection.getOutProjection()) : (KotlinBuiltIns.isNullableAny($this$toTypeProjection.getOutProjection()) ? new TypeProjectionImpl($fun$removeProjectionIfRedundant$2.invoke(Variance.IN_VARIANCE), $this$toTypeProjection.getInProjection()) : ((TypeProjection)new TypeProjectionImpl($fun$removeProjectionIfRedundant$2.invoke(Variance.OUT_VARIANCE), $this$toTypeProjection.getOutProjection()))));
    }
    
    private static final TypeArgument toTypeArgument(@NotNull final TypeProjection $this$toTypeArgument, final TypeParameterDescriptor typeParameter) {
        TypeArgument typeArgument = null;
        switch (CapturedTypeApproximationKt$WhenMappings.$EnumSwitchMapping$0[TypeSubstitutor.combine(typeParameter.getVariance(), $this$toTypeArgument).ordinal()]) {
            case 1: {
                final KotlinType type;
                final KotlinType type2;
                typeArgument = new TypeArgument(typeParameter, type, type2);
                type = $this$toTypeArgument.getType();
                Intrinsics.checkExpressionValueIsNotNull(type, "type");
                type2 = $this$toTypeArgument.getType();
                Intrinsics.checkExpressionValueIsNotNull(type2, "type");
                break;
            }
            case 2: {
                final KotlinType type3;
                final SimpleType nullableAnyType;
                typeArgument = new TypeArgument(typeParameter, type3, nullableAnyType);
                type3 = $this$toTypeArgument.getType();
                Intrinsics.checkExpressionValueIsNotNull(type3, "type");
                nullableAnyType = DescriptorUtilsKt.getBuiltIns(typeParameter).getNullableAnyType();
                Intrinsics.checkExpressionValueIsNotNull(nullableAnyType, "typeParameter.builtIns.nullableAnyType");
                break;
            }
            case 3: {
                final KotlinType inProjection;
                final KotlinType type4;
                typeArgument = new TypeArgument(typeParameter, inProjection, type4);
                final SimpleType nothingType = DescriptorUtilsKt.getBuiltIns(typeParameter).getNothingType();
                Intrinsics.checkExpressionValueIsNotNull(nothingType, "typeParameter.builtIns.nothingType");
                inProjection = nothingType;
                type4 = $this$toTypeArgument.getType();
                Intrinsics.checkExpressionValueIsNotNull(type4, "type");
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return typeArgument;
    }
    
    @Nullable
    public static final TypeProjection approximateCapturedTypesIfNecessary(@Nullable final TypeProjection typeProjection, final boolean approximateContravariant) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.isStarProjection()) {
            return typeProjection;
        }
        final KotlinType type2 = typeProjection.getType();
        Intrinsics.checkExpressionValueIsNotNull(type2, "typeProjection.type");
        final KotlinType type = type2;
        if (!TypeUtils.contains(type, (Function1<UnwrappedType, Boolean>)CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary.CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary$1.INSTANCE)) {
            return typeProjection;
        }
        final Variance projectionKind = typeProjection.getProjectionKind();
        Intrinsics.checkExpressionValueIsNotNull(projectionKind, "typeProjection.projectionKind");
        final Variance howThisTypeIsUsed = projectionKind;
        if (howThisTypeIsUsed == Variance.OUT_VARIANCE) {
            final ApproximationBounds approximation = approximateCapturedTypes(type);
            return new TypeProjectionImpl(howThisTypeIsUsed, approximation.getUpper());
        }
        if (approximateContravariant) {
            final KotlinType approximation2 = approximateCapturedTypes(type).getLower();
            return new TypeProjectionImpl(howThisTypeIsUsed, approximation2);
        }
        return substituteCapturedTypesWithProjections(typeProjection);
    }
    
    private static final TypeProjection substituteCapturedTypesWithProjections(final TypeProjection typeProjection) {
        final TypeSubstitutor create = TypeSubstitutor.create((TypeSubstitution)new CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor.CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1());
        Intrinsics.checkExpressionValueIsNotNull(create, "TypeSubstitutor.create(o\u2026ojection\n        }\n    })");
        final TypeSubstitutor typeSubstitutor = create;
        return typeSubstitutor.substituteWithoutApproximation(typeProjection);
    }
    
    @NotNull
    public static final ApproximationBounds<KotlinType> approximateCapturedTypes(@NotNull final KotlinType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* type */
        //     7: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.isFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    10: ifeq            97
        //    13: aload_0         /* type */
        //    14: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    20: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.approximateCapturedTypes:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //    23: astore_1        /* boundsForFlexibleLower */
        //    24: aload_0         /* type */
        //    25: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    28: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    31: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.approximateCapturedTypes:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //    34: astore_2        /* boundsForFlexibleUpper */
        //    35: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //    38: dup            
        //    39: aload_1         /* boundsForFlexibleLower */
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.getLower:()Ljava/lang/Object;
        //    43: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    46: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    49: aload_2         /* boundsForFlexibleUpper */
        //    50: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.getLower:()Ljava/lang/Object;
        //    53: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    56: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    59: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    62: aload_0         /* type */
        //    63: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.inheritEnhancement:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    66: aload_1         /* boundsForFlexibleLower */
        //    67: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.getUpper:()Ljava/lang/Object;
        //    70: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    73: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    76: aload_2         /* boundsForFlexibleUpper */
        //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.getUpper:()Ljava/lang/Object;
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    83: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    86: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    89: aload_0         /* type */
        //    90: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.inheritEnhancement:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    93: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //    96: areturn        
        //    97: aload_0         /* type */
        //    98: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   101: astore_1        /* typeConstructor */
        //   102: aload_0         /* type */
        //   103: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt.isCaptured:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   106: ifeq            287
        //   109: aload_1         /* typeConstructor */
        //   110: dup            
        //   111: ifnonnull       125
        //   114: new             Lkotlin/TypeCastException;
        //   117: dup            
        //   118: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor"
        //   121: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   124: athrow         
        //   125: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructor;
        //   128: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructor.getProjection:()Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   133: astore_2        /* typeProjection */
        //   134: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt$approximateCapturedTypes$1;
        //   137: dup            
        //   138: aload_0         /* type */
        //   139: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt$approximateCapturedTypes$1.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   142: astore_3        /* $fun$makeNullableIfNeeded$1 */
        //   143: aload_3         /* $fun$makeNullableIfNeeded$1 */
        //   144: aload_2         /* typeProjection */
        //   145: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   150: dup            
        //   151: ldc             "typeProjection.type"
        //   153: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   156: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt$approximateCapturedTypes$1.invoke:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   159: astore          bound
        //   161: aload_2         /* typeProjection */
        //   162: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   167: getstatic       kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt$WhenMappings.$EnumSwitchMapping$1:[I
        //   170: swap           
        //   171: invokevirtual   kotlin/reflect/jvm/internal/impl/types/Variance.ordinal:()I
        //   174: iaload         
        //   175: tableswitch {
        //                2: 196
        //                3: 222
        //          default: 255
        //        }
        //   196: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //   199: dup            
        //   200: aload           bound
        //   202: aload_0         /* type */
        //   203: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   206: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   209: dup            
        //   210: ldc_w           "type.builtIns.nullableAnyType"
        //   213: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   216: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   219: goto            286
        //   222: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //   225: dup            
        //   226: aload_3         /* $fun$makeNullableIfNeeded$1 */
        //   227: aload_0         /* type */
        //   228: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   231: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNothingType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   234: dup            
        //   235: ldc_w           "type.builtIns.nothingType"
        //   238: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   241: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   244: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt$approximateCapturedTypes$1.invoke:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   247: aload           bound
        //   249: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   252: goto            286
        //   255: new             Ljava/lang/AssertionError;
        //   258: dup            
        //   259: new             Ljava/lang/StringBuilder;
        //   262: dup            
        //   263: invokespecial   java/lang/StringBuilder.<init>:()V
        //   266: ldc_w           "Only nontrivial projections should have been captured, not: "
        //   269: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   272: aload_2         /* typeProjection */
        //   273: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   276: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   279: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   282: checkcast       Ljava/lang/Throwable;
        //   285: athrow         
        //   286: areturn        
        //   287: aload_0         /* type */
        //   288: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   291: invokeinterface java/util/List.isEmpty:()Z
        //   296: ifne            322
        //   299: aload_0         /* type */
        //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   303: invokeinterface java/util/List.size:()I
        //   308: aload_1         /* typeConstructor */
        //   309: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   314: invokeinterface java/util/List.size:()I
        //   319: if_icmpeq       332
        //   322: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //   325: dup            
        //   326: aload_0         /* type */
        //   327: aload_0         /* type */
        //   328: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   331: areturn        
        //   332: new             Ljava/util/ArrayList;
        //   335: dup            
        //   336: invokespecial   java/util/ArrayList.<init>:()V
        //   339: astore_2        /* lowerBoundArguments */
        //   340: new             Ljava/util/ArrayList;
        //   343: dup            
        //   344: invokespecial   java/util/ArrayList.<init>:()V
        //   347: astore_3        /* upperBoundArguments */
        //   348: aload_0         /* type */
        //   349: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   352: checkcast       Ljava/lang/Iterable;
        //   355: aload_1         /* typeConstructor */
        //   356: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   361: dup            
        //   362: ldc_w           "typeConstructor.parameters"
        //   365: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   368: checkcast       Ljava/lang/Iterable;
        //   371: invokestatic    kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   374: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   379: astore          5
        //   381: aload           5
        //   383: invokeinterface java/util/Iterator.hasNext:()Z
        //   388: ifeq            510
        //   391: aload           5
        //   393: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   398: checkcast       Lkotlin/Pair;
        //   401: astore          4
        //   403: aload           4
        //   405: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   408: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   411: astore          typeProjection
        //   413: aload           4
        //   415: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   418: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   421: astore          typeParameter
        //   423: aload           typeProjection
        //   425: aload           typeParameter
        //   427: dup            
        //   428: ldc_w           "typeParameter"
        //   431: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   434: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.toTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   437: astore          typeArgument
        //   439: aload           typeProjection
        //   441: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   446: ifeq            466
        //   449: aload_2         /* lowerBoundArguments */
        //   450: aload           typeArgument
        //   452: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   455: pop            
        //   456: aload_3         /* upperBoundArguments */
        //   457: aload           typeArgument
        //   459: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   462: pop            
        //   463: goto            507
        //   466: aload           typeArgument
        //   468: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.approximateProjection:(Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //   471: astore          11
        //   473: aload           11
        //   475: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component1:()Ljava/lang/Object;
        //   478: checkcast       Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   481: astore          9
        //   483: aload           11
        //   485: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component2:()Ljava/lang/Object;
        //   488: checkcast       Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   491: astore          upper
        //   493: aload_2         /* lowerBoundArguments */
        //   494: aload           lower
        //   496: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   499: pop            
        //   500: aload_3         /* upperBoundArguments */
        //   501: aload           upper
        //   503: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   506: pop            
        //   507: goto            381
        //   510: aload_2         /* lowerBoundArguments */
        //   511: checkcast       Ljava/lang/Iterable;
        //   514: astore          $this$any$iv
        //   516: iconst_0       
        //   517: istore          $i$f$any
        //   519: aload           $this$any$iv
        //   521: instanceof      Ljava/util/Collection;
        //   524: ifeq            544
        //   527: aload           $this$any$iv
        //   529: checkcast       Ljava/util/Collection;
        //   532: invokeinterface java/util/Collection.isEmpty:()Z
        //   537: ifeq            544
        //   540: iconst_0       
        //   541: goto            603
        //   544: aload           $this$any$iv
        //   546: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   551: astore          7
        //   553: aload           7
        //   555: invokeinterface java/util/Iterator.hasNext:()Z
        //   560: ifeq            602
        //   563: aload           7
        //   565: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   570: astore          element$iv
        //   572: aload           element$iv
        //   574: checkcast       Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   577: astore          it
        //   579: iconst_0       
        //   580: istore          $i$a$-any-CapturedTypeApproximationKt$approximateCapturedTypes$lowerBoundIsTrivial$1
        //   582: aload           it
        //   584: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.isConsistent:()Z
        //   587: ifne            594
        //   590: iconst_1       
        //   591: goto            595
        //   594: iconst_0       
        //   595: ifeq            553
        //   598: iconst_1       
        //   599: goto            603
        //   602: iconst_0       
        //   603: istore          lowerBoundIsTrivial
        //   605: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //   608: dup            
        //   609: iload           lowerBoundIsTrivial
        //   611: ifeq            634
        //   614: aload_0         /* type */
        //   615: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   618: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNothingType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   621: dup            
        //   622: ldc_w           "type.builtIns.nothingType"
        //   625: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   628: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   631: goto            642
        //   634: aload_0         /* type */
        //   635: aload_2         /* lowerBoundArguments */
        //   636: checkcast       Ljava/util/List;
        //   639: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.replaceTypeArguments:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   642: aload_0         /* type */
        //   643: aload_3         /* upperBoundArguments */
        //   644: checkcast       Ljava/util/List;
        //   647: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.replaceTypeArguments:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   650: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   653: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 15 FB 00 61 5B 07 01 41 FF 00 46 00 05 07 00 CA 00 00 00 07 00 CA 00 00 FF 00 19 00 05 07 00 CA 00 00 07 00 0D 07 00 CA 00 00 FF 00 20 00 03 00 00 07 00 77 00 00 FF 00 1E 00 00 00 01 07 00 F2 FD 00 00 07 00 CA 07 01 41 FA 00 22 FC 00 09 07 01 41 FF 00 30 00 06 07 00 CA 00 07 01 6D 07 01 6D 00 07 01 7E 00 00 FE 00 54 00 00 07 00 12 F8 00 28 F9 00 02 FD 00 21 00 07 01 70 FF 00 08 00 08 07 00 CA 00 07 01 6D 07 01 6D 00 00 00 07 01 7E 00 00 28 40 01 FF 00 06 00 04 07 00 CA 00 07 01 6D 07 01 6D 00 00 40 01 FF 00 1E 00 04 07 00 CA 00 07 01 6D 07 01 6D 00 02 08 02 5D 08 02 5D FF 00 07 00 04 07 00 CA 00 00 07 01 6D 00 03 08 02 5D 08 02 5D 07 00 CA
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final KotlinType replaceTypeArguments(@NotNull final KotlinType $this$replaceTypeArguments, final List<TypeArgument> newTypeArguments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //     4: invokeinterface java/util/List.size:()I
        //     9: aload_1         /* newTypeArguments */
        //    10: invokeinterface java/util/List.size:()I
        //    15: if_icmpne       22
        //    18: iconst_1       
        //    19: goto            23
        //    22: iconst_0       
        //    23: istore_2       
        //    24: iconst_0       
        //    25: istore_3       
        //    26: getstatic       kotlin/_Assertions.ENABLED:Z
        //    29: ifeq            74
        //    32: iload_2        
        //    33: ifne            74
        //    36: iconst_0       
        //    37: istore          $i$a$-assert-CapturedTypeApproximationKt$replaceTypeArguments$1
        //    39: new             Ljava/lang/StringBuilder;
        //    42: dup            
        //    43: invokespecial   java/lang/StringBuilder.<init>:()V
        //    46: ldc_w           "Incorrect type arguments "
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: aload_1         /* newTypeArguments */
        //    53: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    56: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    59: astore          null
        //    61: new             Ljava/lang/AssertionError;
        //    64: dup            
        //    65: aload           4
        //    67: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    70: checkcast       Ljava/lang/Throwable;
        //    73: athrow         
        //    74: aload_0         /* $this$replaceTypeArguments */
        //    75: aload_1         /* newTypeArguments */
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore_2       
        //    80: astore          11
        //    82: iconst_0       
        //    83: istore_3        /* $i$f$map */
        //    84: aload_2         /* $this$map$iv */
        //    85: astore          4
        //    87: new             Ljava/util/ArrayList;
        //    90: dup            
        //    91: aload_2         /* $this$map$iv */
        //    92: bipush          10
        //    94: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    97: invokespecial   java/util/ArrayList.<init>:(I)V
        //   100: checkcast       Ljava/util/Collection;
        //   103: astore          destination$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$f$mapTo
        //   108: aload           $this$mapTo$iv$iv
        //   110: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   115: astore          7
        //   117: aload           7
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            170
        //   127: aload           7
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: astore          item$iv$iv
        //   136: aload           destination$iv$iv
        //   138: aload           item$iv$iv
        //   140: checkcast       Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //   143: astore          9
        //   145: astore          12
        //   147: iconst_0       
        //   148: istore          $i$a$-map-CapturedTypeApproximationKt$replaceTypeArguments$2
        //   150: aload           it
        //   152: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.toTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   155: astore          13
        //   157: aload           12
        //   159: aload           13
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            117
        //   170: aload           destination$iv$iv
        //   172: checkcast       Ljava/util/List;
        //   175: astore          12
        //   177: aload           11
        //   179: aload           12
        //   181: aconst_null    
        //   182: iconst_2       
        //   183: aconst_null    
        //   184: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   187: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;>;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 05 16 40 01 32 FF 00 2A 00 0C 00 00 00 00 00 07 01 9B 00 07 01 7E 00 00 00 07 00 CA 00 00 FF 00 34 00 0C 00 00 00 00 00 07 01 9B 00 00 00 00 00 07 00 CA 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final ApproximationBounds<TypeArgument> approximateProjection(final TypeArgument typeArgument) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.getInProjection:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //     4: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.approximateCapturedTypes:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //     7: astore_3       
        //     8: aload_3        
        //     9: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component1:()Ljava/lang/Object;
        //    12: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    15: astore_1       
        //    16: aload_3        
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component2:()Ljava/lang/Object;
        //    20: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    23: astore_2        /* inUpper */
        //    24: aload_0         /* typeArgument */
        //    25: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.getOutProjection:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    28: invokestatic    kotlin/reflect/jvm/internal/impl/types/typesApproximation/CapturedTypeApproximationKt.approximateCapturedTypes:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //    31: astore          5
        //    33: aload           5
        //    35: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component1:()Ljava/lang/Object;
        //    38: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    41: astore_3       
        //    42: aload           5
        //    44: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.component2:()Ljava/lang/Object;
        //    47: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    50: astore          outUpper
        //    52: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds;
        //    55: dup            
        //    56: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //    59: dup            
        //    60: aload_0         /* typeArgument */
        //    61: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.getTypeParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    64: aload_2         /* inUpper */
        //    65: aload_3         /* outLower */
        //    66: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    69: new             Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;
        //    72: dup            
        //    73: aload_0         /* typeArgument */
        //    74: invokevirtual   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.getTypeParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    77: aload_1         /* inLower */
        //    78: aload           outUpper
        //    80: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    83: invokespecial   kotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //    86: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;)Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/ApproximationBounds<Lkotlin/reflect/jvm/internal/impl/types/typesApproximation/TypeArgument;>;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
