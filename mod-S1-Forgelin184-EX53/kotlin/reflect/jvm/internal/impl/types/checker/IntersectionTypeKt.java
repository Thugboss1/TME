// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.List;

public final class IntersectionTypeKt
{
    @NotNull
    public static final UnwrappedType intersectTypes(@NotNull final List<? extends UnwrappedType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* types */
        //     7: invokeinterface java/util/List.size:()I
        //    12: tableswitch {
        //                0: 36
        //                1: 56
        //          default: 64
        //        }
        //    36: ldc             "Expected some types"
        //    38: astore_1       
        //    39: iconst_0       
        //    40: istore_2       
        //    41: new             Ljava/lang/IllegalStateException;
        //    44: dup            
        //    45: aload_1        
        //    46: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    49: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    52: checkcast       Ljava/lang/Throwable;
        //    55: athrow         
        //    56: aload_0         /* types */
        //    57: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //    60: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    63: areturn        
        //    64: iconst_0       
        //    65: istore_1        /* hasFlexibleTypes */
        //    66: iconst_0       
        //    67: istore_2        /* hasErrorType */
        //    68: aload_0         /* types */
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: astore          $this$map$iv
        //    74: iconst_0       
        //    75: istore          $i$f$map
        //    77: aload           $this$map$iv
        //    79: astore          6
        //    81: new             Ljava/util/ArrayList;
        //    84: dup            
        //    85: aload           $this$map$iv
        //    87: bipush          10
        //    89: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    92: invokespecial   java/util/ArrayList.<init>:(I)V
        //    95: checkcast       Ljava/util/Collection;
        //    98: astore          destination$iv$iv
        //   100: iconst_0       
        //   101: istore          $i$f$mapTo
        //   103: aload           $this$mapTo$iv$iv
        //   105: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   110: astore          9
        //   112: aload           9
        //   114: invokeinterface java/util/Iterator.hasNext:()Z
        //   119: ifeq            244
        //   122: aload           9
        //   124: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   129: astore          item$iv$iv
        //   131: aload           destination$iv$iv
        //   133: aload           item$iv$iv
        //   135: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   138: astore          11
        //   140: astore          14
        //   142: iconst_0       
        //   143: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$lowerBounds$1
        //   145: iload_2         /* hasErrorType */
        //   146: ifne            160
        //   149: aload           it
        //   151: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   154: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   157: ifeq            164
        //   160: iconst_1       
        //   161: goto            165
        //   164: iconst_0       
        //   165: istore_2        /* hasErrorType */
        //   166: aload           it
        //   168: astore          13
        //   170: aload           13
        //   172: instanceof      Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   175: ifeq            186
        //   178: aload           it
        //   180: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   183: goto            229
        //   186: aload           13
        //   188: instanceof      Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   191: ifeq            221
        //   194: aload           it
        //   196: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   199: invokestatic    kotlin/reflect/jvm/internal/impl/types/DynamicTypesKt.isDynamic:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   202: ifeq            208
        //   205: aload           it
        //   207: areturn        
        //   208: iconst_1       
        //   209: istore_1        /* hasFlexibleTypes */
        //   210: aload           it
        //   212: checkcast       Lkotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   215: invokevirtual   kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   218: goto            229
        //   221: new             Lkotlin/NoWhenBranchMatchedException;
        //   224: dup            
        //   225: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   228: athrow         
        //   229: astore          15
        //   231: aload           14
        //   233: aload           15
        //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            112
        //   244: aload           destination$iv$iv
        //   246: checkcast       Ljava/util/List;
        //   249: astore_3        /* lowerBounds */
        //   250: iload_2         /* hasErrorType */
        //   251: ifeq            286
        //   254: new             Ljava/lang/StringBuilder;
        //   257: dup            
        //   258: invokespecial   java/lang/StringBuilder.<init>:()V
        //   261: ldc             "Intersection of error types: "
        //   263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   266: aload_0         /* types */
        //   267: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   270: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   273: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorType:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   276: dup            
        //   277: ldc             "ErrorUtils.createErrorTy\u2026 of error types: $types\")"
        //   279: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   282: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   285: areturn        
        //   286: iload_1         /* hasFlexibleTypes */
        //   287: ifne            301
        //   290: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   293: aload_3         /* lowerBounds */
        //   294: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   297: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   300: areturn        
        //   301: aload_0         /* types */
        //   302: checkcast       Ljava/lang/Iterable;
        //   305: astore          $this$map$iv
        //   307: iconst_0       
        //   308: istore          $i$f$map
        //   310: aload           $this$map$iv
        //   312: astore          7
        //   314: new             Ljava/util/ArrayList;
        //   317: dup            
        //   318: aload           $this$map$iv
        //   320: bipush          10
        //   322: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   325: invokespecial   java/util/ArrayList.<init>:(I)V
        //   328: checkcast       Ljava/util/Collection;
        //   331: astore          destination$iv$iv
        //   333: iconst_0       
        //   334: istore          $i$f$mapTo
        //   336: aload           $this$mapTo$iv$iv
        //   338: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   343: astore          10
        //   345: aload           10
        //   347: invokeinterface java/util/Iterator.hasNext:()Z
        //   352: ifeq            401
        //   355: aload           10
        //   357: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   362: astore          item$iv$iv
        //   364: aload           destination$iv$iv
        //   366: aload           item$iv$iv
        //   368: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   371: astore          12
        //   373: astore          14
        //   375: iconst_0       
        //   376: istore          $i$a$-map-IntersectionTypeKt$intersectTypes$upperBounds$1
        //   378: aload           it
        //   380: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   383: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   386: astore          15
        //   388: aload           14
        //   390: aload           15
        //   392: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   397: pop            
        //   398: goto            345
        //   401: aload           destination$iv$iv
        //   403: checkcast       Ljava/util/List;
        //   406: astore          upperBounds
        //   408: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   411: aload_3         /* lowerBounds */
        //   412: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   415: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector;
        //   418: aload           upperBounds
        //   420: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypes$descriptors:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   423: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   426: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;>;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    StackMapTable: 00 10 FA 00 24 FC 00 13 07 00 12 07 FF 00 2F 00 0A 07 00 12 01 01 00 00 00 00 07 00 39 00 07 00 3F 00 00 FF 00 2F 00 0F 07 00 12 01 00 00 00 00 00 07 00 39 00 07 00 3F 00 07 00 2C 00 00 07 00 39 00 00 03 40 01 FF 00 14 00 0F 07 00 12 00 01 00 00 00 00 07 00 39 00 07 00 3F 00 07 00 2C 00 07 00 2C 07 00 39 00 00 FF 00 15 00 0F 07 00 12 00 01 00 00 00 00 07 00 39 00 07 00 3F 00 07 00 2C 00 00 07 00 39 00 00 FF 00 0C 00 00 00 00 FF 00 07 00 0F 07 00 12 01 01 00 00 00 00 07 00 39 00 07 00 3F 00 00 00 00 07 00 39 00 01 07 00 51 FF 00 0E 00 08 07 00 12 01 01 00 00 00 00 07 00 39 00 00 FF 00 29 00 04 07 00 12 01 00 07 00 12 00 00 FF 00 0E 00 04 07 00 12 00 00 07 00 12 00 00 FF 00 2B 00 0B 00 00 00 07 00 12 00 00 00 00 07 00 39 00 07 00 3F 00 00 F9 00 37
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
