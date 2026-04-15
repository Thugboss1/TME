// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public final class MappingUtilKt
{
    @NotNull
    public static final TypeConstructorSubstitution createMappedTypeParametersSubstitution(@NotNull final ClassDescriptor from, @NotNull final ClassDescriptor to) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "from"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* to */
        //     7: ldc             "to"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* from */
        //    13: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    18: invokeinterface java/util/List.size:()I
        //    23: aload_1         /* to */
        //    24: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    29: invokeinterface java/util/List.size:()I
        //    34: if_icmpne       41
        //    37: iconst_1       
        //    38: goto            42
        //    41: iconst_0       
        //    42: istore_2       
        //    43: iconst_0       
        //    44: istore_3       
        //    45: getstatic       kotlin/_Assertions.ENABLED:Z
        //    48: ifeq            144
        //    51: iload_2        
        //    52: ifne            144
        //    55: iconst_0       
        //    56: istore          $i$a$-assert-MappingUtilKt$createMappedTypeParametersSubstitution$1
        //    58: new             Ljava/lang/StringBuilder;
        //    61: dup            
        //    62: invokespecial   java/lang/StringBuilder.<init>:()V
        //    65: aload_0         /* from */
        //    66: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    69: ldc             " and "
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    74: aload_1         /* to */
        //    75: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    78: ldc             " should have same number of type parameters, "
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: ldc             "but "
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: aload_0         /* from */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    94: invokeinterface java/util/List.size:()I
        //    99: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   102: ldc             " / "
        //   104: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   107: aload_1         /* to */
        //   108: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   113: invokeinterface java/util/List.size:()I
        //   118: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   121: ldc             " found"
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: astore          null
        //   131: new             Ljava/lang/AssertionError;
        //   134: dup            
        //   135: aload           4
        //   137: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   140: checkcast       Ljava/lang/Throwable;
        //   143: athrow         
        //   144: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.Companion:Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
        //   147: aload_0         /* from */
        //   148: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   153: dup            
        //   154: ldc             "from.declaredTypeParameters"
        //   156: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   159: checkcast       Ljava/lang/Iterable;
        //   162: astore_2       
        //   163: astore          11
        //   165: iconst_0       
        //   166: istore_3        /* $i$f$map */
        //   167: aload_2         /* $this$map$iv */
        //   168: astore          4
        //   170: new             Ljava/util/ArrayList;
        //   173: dup            
        //   174: aload_2         /* $this$map$iv */
        //   175: bipush          10
        //   177: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   180: invokespecial   java/util/ArrayList.<init>:(I)V
        //   183: checkcast       Ljava/util/Collection;
        //   186: astore          destination$iv$iv
        //   188: iconst_0       
        //   189: istore          $i$f$mapTo
        //   191: aload           $this$mapTo$iv$iv
        //   193: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   198: astore          7
        //   200: aload           7
        //   202: invokeinterface java/util/Iterator.hasNext:()Z
        //   207: ifeq            255
        //   210: aload           7
        //   212: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   217: astore          item$iv$iv
        //   219: aload           destination$iv$iv
        //   221: aload           item$iv$iv
        //   223: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   226: astore          9
        //   228: astore          12
        //   230: iconst_0       
        //   231: istore          $i$a$-unknown-MappingUtilKt$createMappedTypeParametersSubstitution$2
        //   233: aload           p1
        //   235: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   240: astore          13
        //   242: aload           12
        //   244: aload           13
        //   246: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   251: pop            
        //   252: goto            200
        //   255: aload           destination$iv$iv
        //   257: checkcast       Ljava/util/List;
        //   260: astore          12
        //   262: aload           11
        //   264: aload           12
        //   266: checkcast       Ljava/lang/Iterable;
        //   269: aload_1         /* to */
        //   270: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   275: dup            
        //   276: ldc             "to.declaredTypeParameters"
        //   278: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   281: checkcast       Ljava/lang/Iterable;
        //   284: astore_2       
        //   285: astore          12
        //   287: astore          11
        //   289: iconst_0       
        //   290: istore_3        /* $i$f$map */
        //   291: aload_2         /* $this$map$iv */
        //   292: astore          4
        //   294: new             Ljava/util/ArrayList;
        //   297: dup            
        //   298: aload_2         /* $this$map$iv */
        //   299: bipush          10
        //   301: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   304: invokespecial   java/util/ArrayList.<init>:(I)V
        //   307: checkcast       Ljava/util/Collection;
        //   310: astore          destination$iv$iv
        //   312: iconst_0       
        //   313: istore          $i$f$mapTo
        //   315: aload           $this$mapTo$iv$iv
        //   317: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   322: astore          7
        //   324: aload           7
        //   326: invokeinterface java/util/Iterator.hasNext:()Z
        //   331: ifeq            397
        //   334: aload           7
        //   336: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   341: astore          item$iv$iv
        //   343: aload           destination$iv$iv
        //   345: aload           item$iv$iv
        //   347: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   350: astore          9
        //   352: astore          13
        //   354: iconst_0       
        //   355: istore          $i$a$-map-MappingUtilKt$createMappedTypeParametersSubstitution$3
        //   357: aload           it
        //   359: dup            
        //   360: ldc             "it"
        //   362: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   365: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   370: dup            
        //   371: ldc             "it.defaultType"
        //   373: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   376: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   379: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   382: astore          14
        //   384: aload           13
        //   386: aload           14
        //   388: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   393: pop            
        //   394: goto            324
        //   397: aload           destination$iv$iv
        //   399: checkcast       Ljava/util/List;
        //   402: astore          13
        //   404: aload           11
        //   406: aload           12
        //   408: aload           13
        //   410: checkcast       Ljava/lang/Iterable;
        //   413: invokestatic    kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   416: checkcast       Ljava/lang/Iterable;
        //   419: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   422: iconst_0       
        //   423: iconst_2       
        //   424: aconst_null    
        //   425: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.createByConstructorsMap$default:(Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;Ljava/util/Map;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   428: areturn        
        //    StackMapTable: 00 07 29 40 01 FB 00 65 FF 00 37 00 0C 00 07 00 14 00 00 00 07 00 63 00 07 00 69 00 00 00 07 00 6B 00 00 FF 00 36 00 0C 00 07 00 14 00 00 00 07 00 63 00 00 00 00 00 07 00 6B 00 00 FF 00 44 00 0D 00 00 00 00 00 07 00 63 00 07 00 69 00 00 00 07 00 6B 07 00 56 00 00 FF 00 48 00 0D 00 00 00 00 00 07 00 63 00 00 00 00 00 07 00 6B 07 00 56 00 00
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
