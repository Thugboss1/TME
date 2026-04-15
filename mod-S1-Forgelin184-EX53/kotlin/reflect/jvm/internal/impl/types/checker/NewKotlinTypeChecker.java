// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class NewKotlinTypeChecker implements KotlinTypeChecker
{
    public static final NewKotlinTypeChecker INSTANCE;
    
    @Override
    public boolean isSubtypeOf(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        Intrinsics.checkParameterIsNotNull(subtype, "subtype");
        Intrinsics.checkParameterIsNotNull(supertype, "supertype");
        return this.isSubtypeOf(new ClassicTypeCheckerContext(true, false, 2, null), subtype.unwrap(), supertype.unwrap());
    }
    
    @Override
    public boolean equalTypes(@NotNull final KotlinType a, @NotNull final KotlinType b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return this.equalTypes(new ClassicTypeCheckerContext(false, false, 2, null), a.unwrap(), b.unwrap());
    }
    
    public final boolean equalTypes(@NotNull final ClassicTypeCheckerContext $this$equalTypes, @NotNull final UnwrappedType a, @NotNull final UnwrappedType b) {
        Intrinsics.checkParameterIsNotNull($this$equalTypes, "$this$equalTypes");
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return AbstractTypeChecker.INSTANCE.equalTypes($this$equalTypes, a, b);
    }
    
    public final boolean isSubtypeOf(@NotNull final ClassicTypeCheckerContext $this$isSubtypeOf, @NotNull final UnwrappedType subType, @NotNull final UnwrappedType superType) {
        Intrinsics.checkParameterIsNotNull($this$isSubtypeOf, "$this$isSubtypeOf");
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return AbstractTypeChecker.INSTANCE.isSubtypeOf($this$isSubtypeOf, subType, superType);
    }
    
    @NotNull
    public final SimpleType transformToNewType(@NotNull final SimpleType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* type */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    10: astore_2        /* constructor */
        //    11: aload_2         /* constructor */
        //    12: astore_3       
        //    13: aload_3        
        //    14: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    17: ifeq            289
        //    20: aload_2         /* constructor */
        //    21: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    24: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    27: astore          5
        //    29: iconst_0       
        //    30: istore          6
        //    32: iconst_0       
        //    33: istore          7
        //    35: aload           5
        //    37: astore          it
        //    39: iconst_0       
        //    40: istore          $i$a$-takeIf-NewKotlinTypeChecker$transformToNewType$lowerType$1
        //    42: aload           it
        //    44: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    49: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //    52: if_acmpne       59
        //    55: iconst_1       
        //    56: goto            60
        //    59: iconst_0       
        //    60: ifeq            68
        //    63: aload           5
        //    65: goto            69
        //    68: aconst_null    
        //    69: dup            
        //    70: ifnull          88
        //    73: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    78: dup            
        //    79: ifnull          88
        //    82: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    85: goto            90
        //    88: pop            
        //    89: aconst_null    
        //    90: astore          lowerType
        //    92: aload_2         /* constructor */
        //    93: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //    96: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //    99: ifnonnull       251
        //   102: aload_2         /* constructor */
        //   103: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   106: aload_2         /* constructor */
        //   107: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   110: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getProjection:()Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   113: aload_2         /* constructor */
        //   114: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   117: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getSupertypes:()Ljava/util/Collection;
        //   120: checkcast       Ljava/lang/Iterable;
        //   123: astore          5
        //   125: astore          25
        //   127: astore          22
        //   129: iconst_0       
        //   130: istore          $i$f$map
        //   132: aload           $this$map$iv
        //   134: astore          7
        //   136: new             Ljava/util/ArrayList;
        //   139: dup            
        //   140: aload           $this$map$iv
        //   142: bipush          10
        //   144: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   147: invokespecial   java/util/ArrayList.<init>:(I)V
        //   150: checkcast       Ljava/util/Collection;
        //   153: astore          destination$iv$iv
        //   155: iconst_0       
        //   156: istore          $i$f$mapTo
        //   158: aload           $this$mapTo$iv$iv
        //   160: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   165: astore          10
        //   167: aload           10
        //   169: invokeinterface java/util/Iterator.hasNext:()Z
        //   174: ifeq            220
        //   177: aload           10
        //   179: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   184: astore          item$iv$iv
        //   186: aload           destination$iv$iv
        //   188: aload           item$iv$iv
        //   190: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   193: astore          12
        //   195: astore          26
        //   197: iconst_0       
        //   198: istore          $i$a$-map-NewKotlinTypeChecker$transformToNewType$1
        //   200: aload           it
        //   202: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   205: astore          27
        //   207: aload           26
        //   209: aload           27
        //   211: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   216: pop            
        //   217: goto            167
        //   220: aload           destination$iv$iv
        //   222: checkcast       Ljava/util/List;
        //   225: astore          26
        //   227: aload           22
        //   229: aload           25
        //   231: aload           26
        //   233: astore          28
        //   235: astore          29
        //   237: new             Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   240: dup            
        //   241: aload           29
        //   243: aload           28
        //   245: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.<init>:(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Ljava/util/List;)V
        //   248: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.setNewTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;)V
        //   251: new             Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   254: dup            
        //   255: getstatic       kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus.FOR_SUBTYPING:Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;
        //   258: aload_2         /* constructor */
        //   259: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl;
        //   262: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorImpl.getNewTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   265: dup            
        //   266: ifnonnull       272
        //   269: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   272: aload           lowerType
        //   274: aload_1         /* type */
        //   275: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   278: aload_1         /* type */
        //   279: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   282: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Z)V
        //   285: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   288: areturn        
        //   289: aload_3        
        //   290: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   293: ifeq            464
        //   296: aload_2         /* constructor */
        //   297: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor;
        //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerValueTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   303: checkcast       Ljava/lang/Iterable;
        //   306: astore          $this$map$iv
        //   308: iconst_0       
        //   309: istore          $i$f$map
        //   311: aload           $this$map$iv
        //   313: astore          7
        //   315: new             Ljava/util/ArrayList;
        //   318: dup            
        //   319: aload           $this$map$iv
        //   321: bipush          10
        //   323: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   326: invokespecial   java/util/ArrayList.<init>:(I)V
        //   329: checkcast       Ljava/util/Collection;
        //   332: astore          destination$iv$iv
        //   334: iconst_0       
        //   335: istore          $i$f$mapTo
        //   337: aload           $this$mapTo$iv$iv
        //   339: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   344: astore          10
        //   346: aload           10
        //   348: invokeinterface java/util/Iterator.hasNext:()Z
        //   353: ifeq            403
        //   356: aload           10
        //   358: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   363: astore          item$iv$iv
        //   365: aload           destination$iv$iv
        //   367: aload           item$iv$iv
        //   369: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   372: astore          12
        //   374: astore          24
        //   376: iconst_0       
        //   377: istore          $i$a$-map-NewKotlinTypeChecker$transformToNewType$newConstructor$1
        //   379: aload           it
        //   381: aload_1         /* type */
        //   382: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   385: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNullableAsSpecified:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   388: astore          25
        //   390: aload           24
        //   392: aload           25
        //   394: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   399: pop            
        //   400: goto            346
        //   403: aload           destination$iv$iv
        //   405: checkcast       Ljava/util/List;
        //   408: astore          24
        //   410: aload           24
        //   412: checkcast       Ljava/util/Collection;
        //   415: astore          30
        //   417: new             Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   420: dup            
        //   421: aload           30
        //   423: invokespecial   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   426: astore          newConstructor
        //   428: aload_1         /* type */
        //   429: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   432: aload           newConstructor
        //   434: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   437: astore          23
        //   439: astore          22
        //   441: iconst_0       
        //   442: istore          5
        //   444: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   447: astore          24
        //   449: aload           22
        //   451: aload           23
        //   453: aload           24
        //   455: iconst_0       
        //   456: aload_1         /* type */
        //   457: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   460: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   463: areturn        
        //   464: aload_3        
        //   465: instanceof      Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   468: ifeq            693
        //   471: aload_1         /* type */
        //   472: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   475: ifeq            693
        //   478: aload_2         /* constructor */
        //   479: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   482: astore          $this$transformComponents$iv
        //   484: iconst_0       
        //   485: istore          $i$f$transformComponents
        //   487: iconst_0       
        //   488: istore          changed$iv
        //   490: aload           $this$transformComponents$iv
        //   492: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   495: checkcast       Ljava/lang/Iterable;
        //   498: astore          $this$map$iv$iv
        //   500: iconst_0       
        //   501: istore          $i$f$map
        //   503: aload           $this$map$iv$iv
        //   505: astore          11
        //   507: new             Ljava/util/ArrayList;
        //   510: dup            
        //   511: aload           $this$map$iv$iv
        //   513: bipush          10
        //   515: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   518: invokespecial   java/util/ArrayList.<init>:(I)V
        //   521: checkcast       Ljava/util/Collection;
        //   524: astore          destination$iv$iv$iv
        //   526: iconst_0       
        //   527: istore          $i$f$mapTo
        //   529: aload           $this$mapTo$iv$iv$iv
        //   531: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   536: astore          14
        //   538: aload           14
        //   540: invokeinterface java/util/Iterator.hasNext:()Z
        //   545: ifeq            614
        //   548: aload           14
        //   550: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   555: astore          item$iv$iv$iv
        //   557: aload           destination$iv$iv$iv
        //   559: aload           item$iv$iv$iv
        //   561: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   564: astore          16
        //   566: astore          17
        //   568: iconst_0       
        //   569: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //   571: aload           it$iv
        //   573: astore          it
        //   575: iconst_1       
        //   576: ifeq            597
        //   579: iconst_1       
        //   580: istore          changed$iv
        //   582: aload           it$iv
        //   584: astore          it
        //   586: iconst_0       
        //   587: istore          $i$a$-transformComponents-NewKotlinTypeChecker$transformToNewType$newConstructor$2
        //   589: aload           it
        //   591: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   594: goto            599
        //   597: aload           it$iv
        //   599: astore          19
        //   601: aload           17
        //   603: aload           19
        //   605: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   610: pop            
        //   611: goto            538
        //   614: aload           destination$iv$iv$iv
        //   616: checkcast       Ljava/util/List;
        //   619: astore          newSupertypes$iv
        //   621: iload           changed$iv
        //   623: ifne            630
        //   626: aconst_null    
        //   627: goto            642
        //   630: new             Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   633: dup            
        //   634: aload           newSupertypes$iv
        //   636: checkcast       Ljava/util/Collection;
        //   639: invokespecial   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   642: dup            
        //   643: ifnull          649
        //   646: goto            654
        //   649: pop            
        //   650: aload_2         /* constructor */
        //   651: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   654: astore          newConstructor
        //   656: aload_1         /* type */
        //   657: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   660: aload           newConstructor
        //   662: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   665: astore          23
        //   667: astore          22
        //   669: iconst_0       
        //   670: istore          5
        //   672: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   675: astore          24
        //   677: aload           22
        //   679: aload           23
        //   681: aload           24
        //   683: iconst_0       
        //   684: aload           newConstructor
        //   686: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.createScopeForKotlinType:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   689: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   692: areturn        
        //   693: aload_1         /* type */
        //   694: areturn        
        //    StackMapTable: 00 17 FF 00 3B 00 06 00 07 00 4C 07 00 64 00 00 07 00 58 00 00 40 01 F8 00 07 40 07 00 58 52 07 00 04 41 07 00 6A FF 00 4C 00 1A 00 07 00 4C 07 00 64 00 07 00 6A 00 00 00 07 00 81 00 07 00 87 00 00 00 00 00 00 00 00 00 00 00 07 00 52 00 00 07 00 58 00 00 FF 00 34 00 1A 00 07 00 4C 07 00 64 00 07 00 6A 00 00 00 07 00 81 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 52 00 00 07 00 58 00 00 FF 00 1E 00 05 00 07 00 4C 07 00 64 00 07 00 6A 00 00 FF 00 14 00 05 00 07 00 4C 00 00 07 00 6A 00 04 08 00 FB 08 00 FB 07 00 A2 07 00 97 FF 00 10 00 04 00 07 00 4C 07 00 64 07 00 64 00 00 FF 00 38 00 0B 00 07 00 4C 00 00 00 00 00 00 07 00 81 00 07 00 87 00 00 F9 00 38 FF 00 3C 00 04 00 07 00 4C 07 00 64 07 00 64 00 00 FF 00 49 00 0F 00 07 00 4C 07 00 64 00 00 00 00 00 01 00 00 00 07 00 81 00 07 00 87 00 00 FE 00 3A 00 07 00 1E 07 00 81 FF 00 01 00 12 00 07 00 4C 07 00 64 00 00 00 00 00 01 00 00 00 07 00 81 00 07 00 87 00 00 07 00 81 00 01 07 00 1E FF 00 0E 00 0D 00 07 00 4C 07 00 64 00 00 00 00 00 01 00 00 00 07 00 81 00 00 FF 00 0F 00 16 00 07 00 4C 07 00 64 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 95 00 00 FF 00 0B 00 03 00 07 00 4C 07 00 64 00 01 07 00 BF 46 07 00 BF FF 00 04 00 02 00 07 00 4C 00 01 07 00 BF 26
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
    
    @NotNull
    public final UnwrappedType transformToNewType(@NotNull final UnwrappedType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        UnwrappedType $this$inheritEnhancement;
        if (type instanceof SimpleType) {
            $this$inheritEnhancement = this.transformToNewType((SimpleType)type);
        }
        else {
            if (!(type instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            final SimpleType newLower = this.transformToNewType(((FlexibleType)type).getLowerBound());
            final SimpleType newUpper = this.transformToNewType(((FlexibleType)type).getUpperBound());
            $this$inheritEnhancement = ((newLower != ((FlexibleType)type).getLowerBound() || newUpper != ((FlexibleType)type).getUpperBound()) ? KotlinTypeFactory.flexibleType(newLower, newUpper) : type);
        }
        return TypeWithEnhancementKt.inheritEnhancement($this$inheritEnhancement, type);
    }
    
    private NewKotlinTypeChecker() {
    }
    
    static {
        INSTANCE = new NewKotlinTypeChecker();
    }
}
