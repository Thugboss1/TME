// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin._Assertions;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class TypeUtilsKt
{
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull final KotlinType $this$builtIns) {
        Intrinsics.checkParameterIsNotNull($this$builtIns, "$this$builtIns");
        final KotlinBuiltIns builtIns = $this$builtIns.getConstructor().getBuiltIns();
        Intrinsics.checkExpressionValueIsNotNull(builtIns, "constructor.builtIns");
        return builtIns;
    }
    
    @NotNull
    public static final KotlinType makeNullable(@NotNull final KotlinType $this$makeNullable) {
        Intrinsics.checkParameterIsNotNull($this$makeNullable, "$this$makeNullable");
        final KotlinType nullable = TypeUtils.makeNullable($this$makeNullable);
        Intrinsics.checkExpressionValueIsNotNull(nullable, "TypeUtils.makeNullable(this)");
        return nullable;
    }
    
    @NotNull
    public static final KotlinType makeNotNullable(@NotNull final KotlinType $this$makeNotNullable) {
        Intrinsics.checkParameterIsNotNull($this$makeNotNullable, "$this$makeNotNullable");
        final KotlinType notNullable = TypeUtils.makeNotNullable($this$makeNotNullable);
        Intrinsics.checkExpressionValueIsNotNull(notNullable, "TypeUtils.makeNotNullable(this)");
        return notNullable;
    }
    
    public static final boolean isTypeParameter(@NotNull final KotlinType $this$isTypeParameter) {
        Intrinsics.checkParameterIsNotNull($this$isTypeParameter, "$this$isTypeParameter");
        return TypeUtils.isTypeParameter($this$isTypeParameter);
    }
    
    public static final boolean isSubtypeOf(@NotNull final KotlinType $this$isSubtypeOf, @NotNull final KotlinType superType) {
        Intrinsics.checkParameterIsNotNull($this$isSubtypeOf, "$this$isSubtypeOf");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return KotlinTypeChecker.DEFAULT.isSubtypeOf($this$isSubtypeOf, superType);
    }
    
    @NotNull
    public static final KotlinType replaceAnnotations(@NotNull final KotlinType $this$replaceAnnotations, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull($this$replaceAnnotations, "$this$replaceAnnotations");
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        if ($this$replaceAnnotations.getAnnotations().isEmpty() && newAnnotations.isEmpty()) {
            return $this$replaceAnnotations;
        }
        return $this$replaceAnnotations.unwrap().replaceAnnotations(newAnnotations);
    }
    
    @NotNull
    public static final TypeProjection createProjection(@NotNull final KotlinType type, @NotNull final Variance projectionKind, @Nullable final TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(projectionKind, "projectionKind");
        return new TypeProjectionImpl((((typeParameterDescriptor != null) ? typeParameterDescriptor.getVariance() : null) == projectionKind) ? Variance.INVARIANT : projectionKind, type);
    }
    
    @NotNull
    public static final TypeProjection asTypeProjection(@NotNull final KotlinType $this$asTypeProjection) {
        Intrinsics.checkParameterIsNotNull($this$asTypeProjection, "$this$asTypeProjection");
        return new TypeProjectionImpl($this$asTypeProjection);
    }
    
    public static final boolean contains(@NotNull final KotlinType $this$contains, @NotNull final Function1<? super UnwrappedType, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull($this$contains, "$this$contains");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return TypeUtils.contains($this$contains, (Function1<UnwrappedType, Boolean>)predicate);
    }
    
    @NotNull
    public static final KotlinType replaceArgumentsWithStarProjections(@NotNull final KotlinType $this$replaceArgumentsWithStarProjections) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$replaceArgumentsWithStarProjections"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$replaceArgumentsWithStarProjections */
        //     7: astore_1        /* $this$replaceArgumentsWith$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$replaceArgumentsWith */
        //    10: aload_1         /* $this$replaceArgumentsWith$iv */
        //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    14: astore_3        /* unwrapped$iv */
        //    15: aload_3         /* unwrapped$iv */
        //    16: astore          4
        //    18: aload           4
        //    20: instanceof      Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //    23: ifeq            402
        //    26: aload_3         /* unwrapped$iv */
        //    27: checkcast       Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //    30: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    33: astore          $this$replaceArgumentsWith$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$replaceArgumentsWith
        //    38: aload           $this$replaceArgumentsWith$iv$iv
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    43: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    48: invokeinterface java/util/List.isEmpty:()Z
        //    53: ifne            69
        //    56: aload           $this$replaceArgumentsWith$iv$iv
        //    58: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    61: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    66: ifnonnull       74
        //    69: aload           $this$replaceArgumentsWith$iv$iv
        //    71: goto            207
        //    74: aload           $this$replaceArgumentsWith$iv$iv
        //    76: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    79: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    84: dup            
        //    85: ldc             "constructor.parameters"
        //    87: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: astore          $this$map$iv$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$map
        //    98: aload           $this$map$iv$iv$iv
        //   100: astore          9
        //   102: new             Ljava/util/ArrayList;
        //   105: dup            
        //   106: aload           $this$map$iv$iv$iv
        //   108: bipush          10
        //   110: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokespecial   java/util/ArrayList.<init>:(I)V
        //   116: checkcast       Ljava/util/Collection;
        //   119: astore          destination$iv$iv$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$mapTo
        //   124: aload           $this$mapTo$iv$iv$iv$iv
        //   126: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   131: astore          12
        //   133: aload           12
        //   135: invokeinterface java/util/Iterator.hasNext:()Z
        //   140: ifeq            190
        //   143: aload           12
        //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   150: astore          item$iv$iv$iv$iv
        //   152: aload           destination$iv$iv$iv$iv
        //   154: aload           item$iv$iv$iv$iv
        //   156: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   159: astore          14
        //   161: astore          19
        //   163: iconst_0       
        //   164: istore          $i$a$-unknown-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   166: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   169: dup            
        //   170: aload           p1
        //   172: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   175: astore          20
        //   177: aload           19
        //   179: aload           20
        //   181: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   186: pop            
        //   187: goto            133
        //   190: aload           destination$iv$iv$iv$iv
        //   192: checkcast       Ljava/util/List;
        //   195: astore          newArguments$iv$iv
        //   197: aload           $this$replaceArgumentsWith$iv$iv
        //   199: aload           newArguments$iv$iv
        //   201: aconst_null    
        //   202: iconst_2       
        //   203: aconst_null    
        //   204: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   207: aload_3         /* unwrapped$iv */
        //   208: checkcast       Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   211: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getUpperBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   214: astore          5
        //   216: astore          15
        //   218: iconst_0       
        //   219: istore          $i$f$replaceArgumentsWith
        //   221: aload           $this$replaceArgumentsWith$iv$iv
        //   223: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   226: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   231: invokeinterface java/util/List.isEmpty:()Z
        //   236: ifne            252
        //   239: aload           $this$replaceArgumentsWith$iv$iv
        //   241: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   244: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   249: ifnonnull       257
        //   252: aload           $this$replaceArgumentsWith$iv$iv
        //   254: goto            390
        //   257: aload           $this$replaceArgumentsWith$iv$iv
        //   259: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   262: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   267: dup            
        //   268: ldc             "constructor.parameters"
        //   270: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   273: checkcast       Ljava/lang/Iterable;
        //   276: astore          $this$map$iv$iv$iv
        //   278: iconst_0       
        //   279: istore          $i$f$map
        //   281: aload           $this$map$iv$iv$iv
        //   283: astore          9
        //   285: new             Ljava/util/ArrayList;
        //   288: dup            
        //   289: aload           $this$map$iv$iv$iv
        //   291: bipush          10
        //   293: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   296: invokespecial   java/util/ArrayList.<init>:(I)V
        //   299: checkcast       Ljava/util/Collection;
        //   302: astore          destination$iv$iv$iv$iv
        //   304: iconst_0       
        //   305: istore          $i$f$mapTo
        //   307: aload           $this$mapTo$iv$iv$iv$iv
        //   309: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   314: astore          12
        //   316: aload           12
        //   318: invokeinterface java/util/Iterator.hasNext:()Z
        //   323: ifeq            373
        //   326: aload           12
        //   328: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   333: astore          item$iv$iv$iv$iv
        //   335: aload           destination$iv$iv$iv$iv
        //   337: aload           item$iv$iv$iv$iv
        //   339: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   342: astore          16
        //   344: astore          19
        //   346: iconst_0       
        //   347: istore          $i$a$-unknown-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   349: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   352: dup            
        //   353: aload           p1
        //   355: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   358: astore          20
        //   360: aload           19
        //   362: aload           20
        //   364: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   369: pop            
        //   370: goto            316
        //   373: aload           destination$iv$iv$iv$iv
        //   375: checkcast       Ljava/util/List;
        //   378: astore          newArguments$iv$iv
        //   380: aload           $this$replaceArgumentsWith$iv$iv
        //   382: aload           newArguments$iv$iv
        //   384: aconst_null    
        //   385: iconst_2       
        //   386: aconst_null    
        //   387: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   390: astore          16
        //   392: aload           15
        //   394: aload           16
        //   396: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   399: goto            602
        //   402: aload           4
        //   404: instanceof      Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   407: ifeq            594
        //   410: aload_3         /* unwrapped$iv */
        //   411: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   414: astore          $this$replaceArgumentsWith$iv$iv
        //   416: iconst_0       
        //   417: istore          $i$f$replaceArgumentsWith
        //   419: aload           $this$replaceArgumentsWith$iv$iv
        //   421: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   424: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   429: invokeinterface java/util/List.isEmpty:()Z
        //   434: ifne            450
        //   437: aload           $this$replaceArgumentsWith$iv$iv
        //   439: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   442: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   447: ifnonnull       455
        //   450: aload           $this$replaceArgumentsWith$iv$iv
        //   452: goto            588
        //   455: aload           $this$replaceArgumentsWith$iv$iv
        //   457: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   460: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   465: dup            
        //   466: ldc             "constructor.parameters"
        //   468: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   471: checkcast       Ljava/lang/Iterable;
        //   474: astore          $this$map$iv$iv$iv
        //   476: iconst_0       
        //   477: istore          $i$f$map
        //   479: aload           $this$map$iv$iv$iv
        //   481: astore          9
        //   483: new             Ljava/util/ArrayList;
        //   486: dup            
        //   487: aload           $this$map$iv$iv$iv
        //   489: bipush          10
        //   491: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   494: invokespecial   java/util/ArrayList.<init>:(I)V
        //   497: checkcast       Ljava/util/Collection;
        //   500: astore          destination$iv$iv$iv$iv
        //   502: iconst_0       
        //   503: istore          $i$f$mapTo
        //   505: aload           $this$mapTo$iv$iv$iv$iv
        //   507: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   512: astore          12
        //   514: aload           12
        //   516: invokeinterface java/util/Iterator.hasNext:()Z
        //   521: ifeq            571
        //   524: aload           12
        //   526: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   531: astore          item$iv$iv$iv$iv
        //   533: aload           destination$iv$iv$iv$iv
        //   535: aload           item$iv$iv$iv$iv
        //   537: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   540: astore          17
        //   542: astore          19
        //   544: iconst_0       
        //   545: istore          $i$a$-unknown-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   547: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   550: dup            
        //   551: aload           p1
        //   553: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   556: astore          20
        //   558: aload           19
        //   560: aload           20
        //   562: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   567: pop            
        //   568: goto            514
        //   571: aload           destination$iv$iv$iv$iv
        //   573: checkcast       Ljava/util/List;
        //   576: astore          newArguments$iv$iv
        //   578: aload           $this$replaceArgumentsWith$iv$iv
        //   580: aload           newArguments$iv$iv
        //   582: aconst_null    
        //   583: iconst_2       
        //   584: aconst_null    
        //   585: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   588: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   591: goto            602
        //   594: new             Lkotlin/NoWhenBranchMatchedException;
        //   597: dup            
        //   598: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   601: athrow         
        //   602: aload_3         /* unwrapped$iv */
        //   603: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   606: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.inheritEnhancement:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   609: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   612: areturn        
        //    StackMapTable: 00 12 FF 00 45 00 06 00 00 00 07 00 5C 00 07 00 98 00 00 04 FF 00 3A 00 0D 00 00 00 07 00 5C 00 07 00 98 00 00 00 00 07 00 B5 00 07 00 BB 00 00 F9 00 38 FF 00 10 00 04 00 00 00 07 00 5C 00 01 07 00 98 FF 00 2C 00 10 00 00 00 07 00 5C 00 07 00 98 00 00 00 00 00 00 00 00 00 07 00 98 00 00 04 FF 00 3A 00 10 00 00 00 07 00 5C 00 07 00 98 00 00 00 00 07 00 B5 00 07 00 BB 00 00 07 00 98 00 00 FF 00 38 00 10 00 00 00 07 00 5C 00 07 00 98 00 00 00 00 07 00 B5 00 00 00 00 07 00 98 00 00 FF 00 10 00 10 00 00 00 07 00 5C 00 00 00 00 00 00 00 00 00 00 00 07 00 98 00 01 07 00 98 FF 00 0B 00 05 00 00 00 07 00 5C 07 00 5C 00 00 FF 00 2F 00 06 00 00 00 07 00 5C 00 07 00 98 00 00 04 FF 00 3A 00 0D 00 00 00 07 00 5C 00 07 00 98 00 00 00 00 07 00 B5 00 07 00 BB 00 00 F9 00 38 FF 00 10 00 04 00 00 00 07 00 5C 00 01 07 00 98 FF 00 05 00 00 00 00 FF 00 07 00 04 00 00 00 07 00 5C 00 01 07 00 5C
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
    
    public static final boolean canHaveUndefinedNullability(@NotNull final UnwrappedType $this$canHaveUndefinedNullability) {
        Intrinsics.checkParameterIsNotNull($this$canHaveUndefinedNullability, "$this$canHaveUndefinedNullability");
        return $this$canHaveUndefinedNullability.getConstructor() instanceof NewTypeVariableConstructor || $this$canHaveUndefinedNullability.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor || $this$canHaveUndefinedNullability instanceof NewCapturedType;
    }
    
    @NotNull
    public static final KotlinType getRepresentativeUpperBound(@NotNull final TypeParameterDescriptor $this$representativeUpperBound) {
        Intrinsics.checkParameterIsNotNull($this$representativeUpperBound, "$this$representativeUpperBound");
        final List<KotlinType> upperBounds = $this$representativeUpperBound.getUpperBounds();
        Intrinsics.checkExpressionValueIsNotNull(upperBounds, "upperBounds");
        final boolean b = !upperBounds.isEmpty();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Upper bounds should not be empty: " + $this$representativeUpperBound));
        }
        final List<KotlinType> upperBounds2 = $this$representativeUpperBound.getUpperBounds();
        Intrinsics.checkExpressionValueIsNotNull(upperBounds2, "upperBounds");
        final Iterable $this$firstOrNull$iv = upperBounds2;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final KotlinType it = (KotlinType)element$iv;
                final int n2 = 0;
                ClassifierDescriptor declarationDescriptor;
                if (!((declarationDescriptor = it.getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                    declarationDescriptor = null;
                }
                final ClassDescriptor classDescriptor2 = (ClassDescriptor)declarationDescriptor;
                boolean b2;
                if (classDescriptor2 != null) {
                    final ClassDescriptor classDescriptor = classDescriptor2;
                    b2 = (classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS);
                }
                else {
                    b2 = false;
                }
                if (b2) {
                    final Object o = element$iv;
                    KotlinType kotlinType;
                    if ((kotlinType = (KotlinType)o) == null) {
                        final List<KotlinType> upperBounds3 = $this$representativeUpperBound.getUpperBounds();
                        Intrinsics.checkExpressionValueIsNotNull(upperBounds3, "upperBounds");
                        final Object first = CollectionsKt___CollectionsKt.first((List<?>)upperBounds3);
                        Intrinsics.checkExpressionValueIsNotNull(first, "upperBounds.first()");
                        kotlinType = (KotlinType)first;
                    }
                    return kotlinType;
                }
            }
            final Object o = null;
            continue;
        }
    }
}
