// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class TypeEnhancementKt
{
    private static final EnhancedTypeAnnotations ENHANCED_NULLABILITY_ANNOTATIONS;
    private static final EnhancedTypeAnnotations ENHANCED_MUTABILITY_ANNOTATIONS;
    
    @Nullable
    public static final KotlinType enhance(@NotNull final KotlinType $this$enhance, @NotNull final Function1<? super Integer, JavaTypeQualifiers> qualifiers) {
        Intrinsics.checkParameterIsNotNull($this$enhance, "$this$enhance");
        Intrinsics.checkParameterIsNotNull(qualifiers, "qualifiers");
        return enhancePossiblyFlexible($this$enhance.unwrap(), qualifiers, 0).getTypeIfChanged();
    }
    
    public static final boolean hasEnhancedNullability(@NotNull final KotlinType $this$hasEnhancedNullability) {
        Intrinsics.checkParameterIsNotNull($this$hasEnhancedNullability, "$this$hasEnhancedNullability");
        final Annotations annotations = $this$hasEnhancedNullability.getAnnotations();
        final FqName enhanced_NULLABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkExpressionValueIsNotNull(enhanced_NULLABILITY_ANNOTATION, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        return annotations.findAnnotation(enhanced_NULLABILITY_ANNOTATION) != null;
    }
    
    private static final Result enhancePossiblyFlexible(@NotNull final UnwrappedType $this$enhancePossiblyFlexible, final Function1<? super Integer, JavaTypeQualifiers> qualifiers, final int index) {
        if (KotlinTypeKt.isError($this$enhancePossiblyFlexible)) {
            return new Result($this$enhancePossiblyFlexible, 1, false);
        }
        Result result;
        if ($this$enhancePossiblyFlexible instanceof FlexibleType) {
            final SimpleResult lowerResult = enhanceInflexible(((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound(), qualifiers, index, TypeComponentPosition.FLEXIBLE_LOWER);
            final SimpleResult upperResult = enhanceInflexible(((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound(), qualifiers, index, TypeComponentPosition.FLEXIBLE_UPPER);
            final boolean b = lowerResult.getSubtreeSize() == upperResult.getSubtreeSize();
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)("Different tree sizes of bounds: " + "lower = (" + ((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound() + ", " + lowerResult.getSubtreeSize() + "), " + "upper = (" + ((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound() + ", " + upperResult.getSubtreeSize() + ')'));
            }
            final boolean wereChanges = lowerResult.getWereChanges() || upperResult.getWereChanges();
            KotlinType kotlinType;
            if ((kotlinType = TypeWithEnhancementKt.getEnhancement(lowerResult.getType())) == null) {
                kotlinType = TypeWithEnhancementKt.getEnhancement(upperResult.getType());
            }
            final KotlinType enhancement = kotlinType;
            final UnwrappedType type = wereChanges ? TypeWithEnhancementKt.wrapEnhancement(($this$enhancePossiblyFlexible instanceof RawTypeImpl) ? ((UnwrappedType)new RawTypeImpl(lowerResult.getType(), upperResult.getType())) : KotlinTypeFactory.flexibleType(lowerResult.getType(), upperResult.getType()), enhancement) : $this$enhancePossiblyFlexible;
            result = new Result(type, lowerResult.getSubtreeSize(), wereChanges);
        }
        else {
            if (!($this$enhancePossiblyFlexible instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            result = enhanceInflexible((SimpleType)$this$enhancePossiblyFlexible, qualifiers, index, TypeComponentPosition.INFLEXIBLE);
        }
        return result;
    }
    
    private static final SimpleResult enhanceInflexible(@NotNull final SimpleType $this$enhanceInflexible, final Function1<? super Integer, JavaTypeQualifiers> qualifiers, final int index, final TypeComponentPosition position) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.shouldEnhance:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Z
        //     4: istore          shouldEnhance
        //     6: iload           shouldEnhance
        //     8: ifne            34
        //    11: aload_0         /* $this$enhanceInflexible */
        //    12: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    15: invokeinterface java/util/List.isEmpty:()Z
        //    20: ifeq            34
        //    23: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult;
        //    26: dup            
        //    27: aload_0         /* $this$enhanceInflexible */
        //    28: iconst_1       
        //    29: iconst_0       
        //    30: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //    33: areturn        
        //    34: aload_0         /* $this$enhanceInflexible */
        //    35: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    38: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    43: dup            
        //    44: ifnull          50
        //    47: goto            62
        //    50: pop            
        //    51: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult;
        //    54: dup            
        //    55: aload_0         /* $this$enhanceInflexible */
        //    56: iconst_1       
        //    57: iconst_0       
        //    58: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //    61: areturn        
        //    62: dup            
        //    63: ldc             "constructor.declarationD\u2026pleResult(this, 1, false)"
        //    65: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    68: astore          originalClass
        //    70: aload_1         /* qualifiers */
        //    71: iload_2         /* index */
        //    72: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    75: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    83: astore          effectiveQualifiers
        //    85: aload           originalClass
        //    87: aload           effectiveQualifiers
        //    89: aload_3         /* position */
        //    90: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.enhanceMutability:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult;
        //    93: astore          9
        //    95: aload           9
        //    97: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult.component1:()Ljava/lang/Object;
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   103: astore          7
        //   105: aload           9
        //   107: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult.component2:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   110: astore          enhancedMutabilityAnnotations
        //   112: aload           enhancedClassifier
        //   114: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   119: dup            
        //   120: ldc_w           "enhancedClassifier.typeConstructor"
        //   123: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   126: astore          typeConstructor
        //   128: iload_2         /* index */
        //   129: iconst_1       
        //   130: iadd           
        //   131: istore          globalArgIndex
        //   133: aload           enhancedMutabilityAnnotations
        //   135: ifnull          142
        //   138: iconst_1       
        //   139: goto            143
        //   142: iconst_0       
        //   143: istore          wereChanges
        //   145: aload_0         /* $this$enhanceInflexible */
        //   146: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //   149: checkcast       Ljava/lang/Iterable;
        //   152: astore          $this$mapIndexed$iv
        //   154: iconst_0       
        //   155: istore          $i$f$mapIndexed
        //   157: aload           $this$mapIndexed$iv
        //   159: astore          15
        //   161: new             Ljava/util/ArrayList;
        //   164: dup            
        //   165: aload           $this$mapIndexed$iv
        //   167: bipush          10
        //   169: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   172: invokespecial   java/util/ArrayList.<init>:(I)V
        //   175: checkcast       Ljava/util/Collection;
        //   178: astore          destination$iv$iv
        //   180: iconst_0       
        //   181: istore          $i$f$mapIndexedTo
        //   183: iconst_0       
        //   184: istore          index$iv$iv
        //   186: aload           $this$mapIndexedTo$iv$iv
        //   188: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   193: astore          19
        //   195: aload           19
        //   197: invokeinterface java/util/Iterator.hasNext:()Z
        //   202: ifeq            415
        //   205: aload           19
        //   207: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   212: astore          item$iv$iv
        //   214: aload           destination$iv$iv
        //   216: iload           index$iv$iv
        //   218: iinc            index$iv$iv, 1
        //   221: istore          21
        //   223: astore          22
        //   225: iconst_0       
        //   226: istore          23
        //   228: iload           21
        //   230: ifge            236
        //   233: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   236: iload           21
        //   238: istore          24
        //   240: aload           22
        //   242: iload           24
        //   244: aload           item$iv$iv
        //   246: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   249: astore          25
        //   251: istore          26
        //   253: astore          29
        //   255: iconst_0       
        //   256: istore          $i$a$-mapIndexed-TypeEnhancementKt$enhanceInflexible$enhancedArguments$1
        //   258: aload           arg
        //   260: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   265: ifeq            312
        //   268: iload           globalArgIndex
        //   270: dup            
        //   271: istore          28
        //   273: iconst_1       
        //   274: iadd           
        //   275: istore          globalArgIndex
        //   277: aload           enhancedClassifier
        //   279: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   284: dup            
        //   285: ldc_w           "enhancedClassifier.typeConstructor"
        //   288: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   291: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   296: iload           localArgIndex
        //   298: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   303: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   306: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeStarProjection:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   309: goto            399
        //   312: aload           arg
        //   314: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   319: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   322: aload_1         /* qualifiers */
        //   323: iload           globalArgIndex
        //   325: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.enhancePossiblyFlexible:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/jvm/functions/Function1;I)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/Result;
        //   328: astore          enhanced
        //   330: iload           wereChanges
        //   332: ifne            343
        //   335: aload           enhanced
        //   337: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/Result.getWereChanges:()Z
        //   340: ifeq            347
        //   343: iconst_1       
        //   344: goto            348
        //   347: iconst_0       
        //   348: istore          wereChanges
        //   350: iload           globalArgIndex
        //   352: aload           enhanced
        //   354: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/Result.getSubtreeSize:()I
        //   357: iadd           
        //   358: istore          globalArgIndex
        //   360: aload           enhanced
        //   362: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/Result.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   365: aload           arg
        //   367: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   372: dup            
        //   373: ldc_w           "arg.projectionKind"
        //   376: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   379: aload           typeConstructor
        //   381: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   386: iload           localArgIndex
        //   388: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   393: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   396: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.createProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   399: nop            
        //   400: astore          30
        //   402: aload           29
        //   404: aload           30
        //   406: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   411: pop            
        //   412: goto            195
        //   415: aload           destination$iv$iv
        //   417: checkcast       Ljava/util/List;
        //   420: astore          enhancedArguments
        //   422: aload_0         /* $this$enhanceInflexible */
        //   423: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   426: aload           effectiveQualifiers
        //   428: aload_3         /* position */
        //   429: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.getEnhancedNullability:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult;
        //   432: astore          15
        //   434: aload           15
        //   436: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult.component1:()Ljava/lang/Object;
        //   439: checkcast       Ljava/lang/Boolean;
        //   442: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   445: istore          13
        //   447: aload           15
        //   449: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancementResult.component2:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   452: astore          enhancedNullabilityAnnotations
        //   454: iload           wereChanges
        //   456: ifne            464
        //   459: aload           enhancedNullabilityAnnotations
        //   461: ifnull          468
        //   464: iconst_1       
        //   465: goto            469
        //   468: iconst_0       
        //   469: istore          wereChanges
        //   471: iload           globalArgIndex
        //   473: iload_2         /* index */
        //   474: isub           
        //   475: istore          subtreeSize
        //   477: iload           wereChanges
        //   479: ifne            494
        //   482: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult;
        //   485: dup            
        //   486: aload_0         /* $this$enhanceInflexible */
        //   487: iload           subtreeSize
        //   489: iconst_0       
        //   490: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //   493: areturn        
        //   494: iconst_3       
        //   495: anewarray       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   498: dup            
        //   499: iconst_0       
        //   500: aload_0         /* $this$enhanceInflexible */
        //   501: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   504: aastore        
        //   505: dup            
        //   506: iconst_1       
        //   507: aload           enhancedMutabilityAnnotations
        //   509: aastore        
        //   510: dup            
        //   511: iconst_2       
        //   512: aload           enhancedNullabilityAnnotations
        //   514: aastore        
        //   515: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:([Ljava/lang/Object;)Ljava/util/List;
        //   518: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.compositeAnnotationsOrSingle:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   521: astore          newAnnotations
        //   523: aload           newAnnotations
        //   525: aload           typeConstructor
        //   527: aload           enhancedArguments
        //   529: iload           enhancedNullability
        //   531: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   534: astore          enhancedType
        //   536: aload           effectiveQualifiers
        //   538: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNotNullTypeParameter:()Z
        //   541: ifeq            559
        //   544: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NotNullTypeParameter;
        //   547: dup            
        //   548: aload           enhancedType
        //   550: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NotNullTypeParameter.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)V
        //   553: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   556: goto            561
        //   559: aload           enhancedType
        //   561: astore          enhancement
        //   563: aload           enhancedNullabilityAnnotations
        //   565: ifnull          580
        //   568: aload           effectiveQualifiers
        //   570: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNullabilityQualifierForWarning:()Z
        //   573: ifeq            580
        //   576: iconst_1       
        //   577: goto            581
        //   580: iconst_0       
        //   581: istore          nullabilityForWarning
        //   583: iload           nullabilityForWarning
        //   585: ifeq            603
        //   588: aload_0         /* $this$enhanceInflexible */
        //   589: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   592: aload           enhancement
        //   594: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   597: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.wrapEnhancement:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   600: goto            608
        //   603: aload           enhancement
        //   605: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   608: astore          result
        //   610: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult;
        //   613: dup            
        //   614: aload           result
        //   616: dup            
        //   617: ifnonnull       631
        //   620: new             Lkotlin/TypeCastException;
        //   623: dup            
        //   624: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
        //   627: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   630: athrow         
        //   631: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   634: iload           subtreeSize
        //   636: iconst_1       
        //   637: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult.<init>:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //   640: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;>;ILkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SimpleResult;
        //    StackMapTable: 00 18 22 FF 00 0F 00 01 07 00 B5 00 01 07 00 E2 FF 00 0B 00 04 07 00 B5 07 00 B3 01 07 00 52 00 01 07 00 E2 FF 00 4F 00 0B 07 00 B5 07 00 B3 01 07 00 52 00 00 07 00 F0 07 00 E2 07 00 3D 07 00 DC 01 00 00 40 01 FF 00 33 00 14 07 00 B5 07 00 B3 01 07 00 52 00 00 07 00 F0 07 00 E2 07 00 3D 07 00 DC 01 01 00 00 00 00 07 01 11 00 01 07 01 17 00 00 FE 00 28 07 00 04 01 07 01 11 FF 00 4B 00 1E 07 00 B5 07 00 B3 01 07 00 52 00 00 07 00 F0 07 00 E2 07 00 3D 07 00 DC 01 01 00 00 00 00 07 01 11 00 01 07 01 17 00 00 00 00 00 07 01 22 01 00 00 07 01 11 00 00 FF 00 1E 00 1E 07 00 B5 07 00 B3 01 07 00 52 00 00 07 00 F0 07 00 E2 07 00 3D 07 00 DC 01 00 00 00 00 00 07 01 11 00 01 07 01 17 00 00 00 00 00 07 01 22 01 00 07 00 22 07 01 11 00 00 03 40 01 FF 00 32 00 1E 07 00 B5 07 00 B3 01 07 00 52 00 00 07 00 F0 07 00 E2 07 00 3D 07 00 DC 01 01 00 00 00 00 07 01 11 00 01 07 01 17 00 00 00 00 00 00 00 00 00 07 01 11 00 01 07 01 22 FF 00 0F 00 11 07 00 B5 00 01 07 00 52 00 00 07 00 F0 00 07 00 3D 07 00 DC 01 01 00 00 00 00 07 01 11 00 00 FF 00 30 00 0F 07 00 B5 00 01 00 00 00 07 00 F0 00 07 00 3D 07 00 DC 01 00 07 00 D0 01 07 00 3D 00 00 03 40 01 FF 00 18 00 10 07 00 B5 00 00 00 00 00 07 00 F0 00 07 00 3D 07 00 DC 00 00 07 00 D0 01 07 00 3D 01 00 00 FF 00 40 00 12 07 00 B5 00 00 00 00 00 07 00 F0 00 00 00 00 00 00 00 07 00 3D 01 00 07 00 B5 00 00 FF 00 01 00 10 07 00 B5 00 00 00 00 00 07 00 F0 00 00 00 00 00 00 00 07 00 3D 01 00 01 07 00 B5 FF 00 12 00 13 07 00 B5 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 00 07 00 B5 00 00 40 01 FF 00 15 00 13 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 00 07 00 B5 00 00 FF 00 04 00 10 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 01 07 00 68 FF 00 16 00 10 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 03 08 02 62 08 02 62 07 00 68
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
    
    private static final Annotations compositeAnnotationsOrSingle(@NotNull final List<? extends Annotations> $this$compositeAnnotationsOrSingle) {
        return switch ($this$compositeAnnotationsOrSingle.size()) {
            case 0 -> throw new IllegalStateException("At least one Annotations object expected".toString());
            case 1 -> CollectionsKt___CollectionsKt.single($this$compositeAnnotationsOrSingle);
            default -> new CompositeAnnotations(CollectionsKt___CollectionsKt.toList((Iterable<? extends Annotations>)$this$compositeAnnotationsOrSingle));
        };
    }
    
    public static final boolean shouldEnhance(@NotNull final TypeComponentPosition $this$shouldEnhance) {
        Intrinsics.checkParameterIsNotNull($this$shouldEnhance, "$this$shouldEnhance");
        return $this$shouldEnhance != TypeComponentPosition.INFLEXIBLE;
    }
    
    private static final <T> EnhancementResult<T> noChange(final T $this$noChange) {
        return new EnhancementResult<T>($this$noChange, null);
    }
    
    private static final <T> EnhancementResult<T> enhancedNullability(final T $this$enhancedNullability) {
        return new EnhancementResult<T>($this$enhancedNullability, TypeEnhancementKt.ENHANCED_NULLABILITY_ANNOTATIONS);
    }
    
    private static final <T> EnhancementResult<T> enhancedMutability(final T $this$enhancedMutability) {
        return new EnhancementResult<T>($this$enhancedMutability, TypeEnhancementKt.ENHANCED_MUTABILITY_ANNOTATIONS);
    }
    
    private static final EnhancementResult<ClassifierDescriptor> enhanceMutability(@NotNull final ClassifierDescriptor $this$enhanceMutability, final JavaTypeQualifiers qualifiers, final TypeComponentPosition position) {
        if (!shouldEnhance(position)) {
            return noChange($this$enhanceMutability);
        }
        if (!($this$enhanceMutability instanceof ClassDescriptor)) {
            return noChange($this$enhanceMutability);
        }
        final JavaToKotlinClassMap mapping = JavaToKotlinClassMap.INSTANCE;
        final MutabilityQualifier mutability = qualifiers.getMutability();
        if (mutability != null) {
            switch (TypeEnhancementKt$WhenMappings.$EnumSwitchMapping$0[mutability.ordinal()]) {
                case 1: {
                    if (position == TypeComponentPosition.FLEXIBLE_LOWER && mapping.isMutable((ClassDescriptor)$this$enhanceMutability)) {
                        return (EnhancementResult<ClassifierDescriptor>)enhancedMutability(mapping.convertMutableToReadOnly((ClassDescriptor)$this$enhanceMutability));
                    }
                    break;
                }
                case 2: {
                    if (position == TypeComponentPosition.FLEXIBLE_UPPER && mapping.isReadOnly((ClassDescriptor)$this$enhanceMutability)) {
                        return (EnhancementResult<ClassifierDescriptor>)enhancedMutability(mapping.convertReadOnlyToMutable((ClassDescriptor)$this$enhanceMutability));
                    }
                    break;
                }
            }
        }
        return noChange($this$enhanceMutability);
    }
    
    private static final EnhancementResult<Boolean> getEnhancedNullability(@NotNull final KotlinType $this$getEnhancedNullability, final JavaTypeQualifiers qualifiers, final TypeComponentPosition position) {
        if (!shouldEnhance(position)) {
            return noChange($this$getEnhancedNullability.isMarkedNullable());
        }
        final NullabilityQualifier nullability = qualifiers.getNullability();
        if (nullability != null) {
            switch (TypeEnhancementKt$WhenMappings.$EnumSwitchMapping$1[nullability.ordinal()]) {
                case 1: {
                    return enhancedNullability(true);
                }
                case 2: {
                    return enhancedNullability(false);
                }
            }
        }
        return noChange($this$getEnhancedNullability.isMarkedNullable());
    }
    
    static {
        final FqName enhanced_NULLABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkExpressionValueIsNotNull(enhanced_NULLABILITY_ANNOTATION, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        ENHANCED_NULLABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(enhanced_NULLABILITY_ANNOTATION);
        final FqName enhanced_MUTABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION;
        Intrinsics.checkExpressionValueIsNotNull(enhanced_MUTABILITY_ANNOTATION, "JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION");
        ENHANCED_MUTABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(enhanced_MUTABILITY_ANNOTATION);
    }
}
