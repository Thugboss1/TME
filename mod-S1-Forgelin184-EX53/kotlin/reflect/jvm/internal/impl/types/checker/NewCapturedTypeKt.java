// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class NewCapturedTypeKt
{
    @Nullable
    public static final SimpleType captureFromArguments(@NotNull final SimpleType type, @NotNull final CaptureStatus status, @NotNull final Function2<? super Integer, ? super NewCapturedType, Unit> acceptNewCapturedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* status */
        //     7: ldc             "status"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* acceptNewCapturedType */
        //    13: ldc             "acceptNewCapturedType"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* type */
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    22: invokeinterface java/util/List.size:()I
        //    27: aload_0         /* type */
        //    28: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    31: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    36: invokeinterface java/util/List.size:()I
        //    41: if_icmpeq       46
        //    44: aconst_null    
        //    45: areturn        
        //    46: aload_0         /* type */
        //    47: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    50: astore_3        /* arguments */
        //    51: aload_3         /* arguments */
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: astore          $this$all$iv
        //    57: iconst_0       
        //    58: istore          $i$f$all
        //    60: aload           $this$all$iv
        //    62: instanceof      Ljava/util/Collection;
        //    65: ifeq            85
        //    68: aload           $this$all$iv
        //    70: checkcast       Ljava/util/Collection;
        //    73: invokeinterface java/util/Collection.isEmpty:()Z
        //    78: ifeq            85
        //    81: iconst_1       
        //    82: goto            149
        //    85: aload           $this$all$iv
        //    87: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    92: astore          6
        //    94: aload           6
        //    96: invokeinterface java/util/Iterator.hasNext:()Z
        //   101: ifeq            148
        //   104: aload           6
        //   106: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   111: astore          element$iv
        //   113: aload           element$iv
        //   115: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   118: astore          it
        //   120: iconst_0       
        //   121: istore          $i$a$-all-NewCapturedTypeKt$captureFromArguments$1
        //   123: aload           it
        //   125: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   130: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   133: if_acmpne       140
        //   136: iconst_1       
        //   137: goto            141
        //   140: iconst_0       
        //   141: ifne            94
        //   144: iconst_0       
        //   145: goto            149
        //   148: iconst_1       
        //   149: ifeq            154
        //   152: aconst_null    
        //   153: areturn        
        //   154: aload_3         /* arguments */
        //   155: checkcast       Ljava/lang/Iterable;
        //   158: astore          $this$map$iv
        //   160: iconst_0       
        //   161: istore          $i$f$map
        //   163: aload           $this$map$iv
        //   165: astore          7
        //   167: new             Ljava/util/ArrayList;
        //   170: dup            
        //   171: aload           $this$map$iv
        //   173: bipush          10
        //   175: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   178: invokespecial   java/util/ArrayList.<init>:(I)V
        //   181: checkcast       Ljava/util/Collection;
        //   184: astore          destination$iv$iv
        //   186: iconst_0       
        //   187: istore          $i$f$mapTo
        //   189: aload           $this$mapTo$iv$iv
        //   191: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   196: astore          10
        //   198: aload           10
        //   200: invokeinterface java/util/Iterator.hasNext:()Z
        //   205: ifeq            322
        //   208: aload           10
        //   210: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   215: astore          item$iv$iv
        //   217: aload           destination$iv$iv
        //   219: aload           item$iv$iv
        //   221: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   224: astore          12
        //   226: astore          20
        //   228: iconst_0       
        //   229: istore          $i$a$-map-NewCapturedTypeKt$captureFromArguments$newArguments$1
        //   231: aload           projection
        //   233: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   238: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   241: if_acmpne       249
        //   244: aload           projection
        //   246: goto            307
        //   249: aload           projection
        //   251: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   256: ifne            285
        //   259: aload           projection
        //   261: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   266: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   269: if_acmpne       285
        //   272: aload           projection
        //   274: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   279: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   282: goto            286
        //   285: aconst_null    
        //   286: astore          lowerType
        //   288: new             Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   291: dup            
        //   292: aload_1         /* status */
        //   293: aload           lowerType
        //   295: aload           projection
        //   297: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;)V
        //   300: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   303: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   306: nop            
        //   307: astore          21
        //   309: aload           20
        //   311: aload           21
        //   313: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   318: pop            
        //   319: goto            198
        //   322: aload           destination$iv$iv
        //   324: checkcast       Ljava/util/List;
        //   327: astore          newArguments
        //   329: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.Companion:Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
        //   332: aload_0         /* type */
        //   333: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   336: aload           newArguments
        //   338: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.create:(Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   341: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitution.buildSubstitutor:()Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   344: astore          substitutor
        //   346: iconst_0       
        //   347: istore          6
        //   349: aload_3         /* arguments */
        //   350: checkcast       Ljava/util/Collection;
        //   353: invokeinterface java/util/Collection.size:()I
        //   358: istore          7
        //   360: iload           6
        //   362: iload           7
        //   364: if_icmpge       668
        //   367: aload_3         /* arguments */
        //   368: iload           index
        //   370: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   375: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   378: astore          oldProjection
        //   380: aload           newArguments
        //   382: iload           index
        //   384: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   389: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   392: astore          newProjection
        //   394: aload           oldProjection
        //   396: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   401: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   404: if_acmpne       410
        //   407: goto            662
        //   410: aload_0         /* type */
        //   411: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   414: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   419: iload           index
        //   421: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   426: dup            
        //   427: ldc             "type.constructor.parameters[index]"
        //   429: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   432: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   435: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   440: dup            
        //   441: ldc             "type.constructor.parameters[index].upperBounds"
        //   443: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   446: checkcast       Ljava/lang/Iterable;
        //   449: astore          $this$map$iv
        //   451: iconst_0       
        //   452: istore          $i$f$map
        //   454: aload           $this$map$iv
        //   456: astore          13
        //   458: new             Ljava/util/ArrayList;
        //   461: dup            
        //   462: aload           $this$map$iv
        //   464: bipush          10
        //   466: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   469: invokespecial   java/util/ArrayList.<init>:(I)V
        //   472: checkcast       Ljava/util/Collection;
        //   475: astore          destination$iv$iv
        //   477: iconst_0       
        //   478: istore          $i$f$mapTo
        //   480: aload           $this$mapTo$iv$iv
        //   482: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   487: astore          16
        //   489: aload           16
        //   491: invokeinterface java/util/Iterator.hasNext:()Z
        //   496: ifeq            556
        //   499: aload           16
        //   501: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   506: astore          item$iv$iv
        //   508: aload           destination$iv$iv
        //   510: aload           item$iv$iv
        //   512: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   515: astore          18
        //   517: astore          20
        //   519: iconst_0       
        //   520: istore          $i$a$-map-NewCapturedTypeKt$captureFromArguments$upperBounds$1
        //   522: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //   525: aload           substitutor
        //   527: aload           it
        //   529: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   532: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   535: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   538: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.transformToNewType:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   541: astore          21
        //   543: aload           20
        //   545: aload           21
        //   547: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   552: pop            
        //   553: goto            489
        //   556: aload           destination$iv$iv
        //   558: checkcast       Ljava/util/List;
        //   561: astore          upperBounds
        //   563: aload           oldProjection
        //   565: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   570: ifne            612
        //   573: aload           oldProjection
        //   575: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   580: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   583: if_acmpne       612
        //   586: aload           upperBounds
        //   588: checkcast       Ljava/util/Collection;
        //   591: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //   594: aload           oldProjection
        //   596: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   601: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   604: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.transformToNewType:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   607: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   610: astore          upperBounds
        //   612: aload           newProjection
        //   614: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   619: dup            
        //   620: ifnonnull       633
        //   623: new             Lkotlin/TypeCastException;
        //   626: dup            
        //   627: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType"
        //   629: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   632: athrow         
        //   633: checkcast       Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //   636: astore          capturedType
        //   638: aload           capturedType
        //   640: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //   643: aload           upperBounds
        //   645: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.initializeSupertypes:(Ljava/util/List;)V
        //   648: aload_2         /* acceptNewCapturedType */
        //   649: iload           index
        //   651: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   654: aload           capturedType
        //   656: invokeinterface kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   661: pop            
        //   662: iinc            index, 1
        //   665: goto            360
        //   668: aload_0         /* type */
        //   669: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   672: aload_0         /* type */
        //   673: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   676: aload           newArguments
        //   678: aload_0         /* type */
        //   679: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   682: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   685: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lkotlin/jvm/functions/Function2<-Ljava/lang/Integer;-Lkotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;Lkotlin/Unit;>;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    StackMapTable: 00 16 2E FD 00 26 07 00 1D 07 00 2C FF 00 08 00 07 07 00 17 07 00 38 07 00 3A 07 00 1D 00 00 07 00 3C 00 00 2D 40 01 F8 00 06 40 01 04 FF 00 2B 00 0B 07 00 17 07 00 38 07 00 3A 07 00 1D 00 00 00 00 07 00 2E 00 07 00 3C 00 00 FF 00 32 00 15 07 00 17 07 00 38 07 00 3A 07 00 1D 00 00 00 00 07 00 2E 00 07 00 3C 00 07 00 45 00 00 00 00 00 00 00 07 00 2E 00 00 23 40 07 00 6D FF 00 14 00 15 07 00 17 07 00 38 07 00 3A 07 00 1D 00 00 00 00 07 00 2E 00 07 00 3C 00 00 00 00 00 00 00 00 00 07 00 2E 00 01 07 00 45 FF 00 0E 00 09 07 00 17 00 07 00 3A 07 00 1D 00 00 00 00 07 00 2E 00 00 FF 00 25 00 08 07 00 17 00 07 00 3A 07 00 1D 07 00 1D 07 00 91 01 01 00 00 FD 00 31 07 00 45 07 00 45 FF 00 4E 00 11 07 00 17 00 07 00 3A 07 00 1D 07 00 1D 07 00 91 01 01 07 00 45 07 00 45 00 00 00 00 07 00 2E 00 07 00 3C 00 00 F9 00 42 FF 00 37 00 0B 07 00 17 00 07 00 3A 07 00 1D 07 00 1D 07 00 91 01 01 00 07 00 45 07 00 1D 00 00 FF 00 14 00 0B 07 00 17 00 07 00 3A 07 00 1D 07 00 1D 07 00 91 01 01 00 00 07 00 1D 00 01 07 00 67 F8 00 1C FF 00 05 00 05 07 00 17 00 00 00 07 00 1D 00 00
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
