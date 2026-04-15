// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class StarProjectionImplKt
{
    @NotNull
    public static final KotlinType starProjectionType(@NotNull final TypeParameterDescriptor $this$starProjectionType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$starProjectionType"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$starProjectionType */
        //     7: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    12: dup            
        //    13: ifnonnull       26
        //    16: new             Lkotlin/TypeCastException;
        //    19: dup            
        //    20: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassifierDescriptorWithTypeParameters"
        //    22: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    25: athrow         
        //    26: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //    29: astore_1        /* classDescriptor */
        //    30: aload_1         /* classDescriptor */
        //    31: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    36: dup            
        //    37: ldc             "classDescriptor.typeConstructor"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    47: dup            
        //    48: ldc             "classDescriptor.typeConstructor.parameters"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: checkcast       Ljava/lang/Iterable;
        //    56: astore_3        /* $this$map$iv */
        //    57: iconst_0       
        //    58: istore          $i$f$map
        //    60: aload_3         /* $this$map$iv */
        //    61: astore          5
        //    63: new             Ljava/util/ArrayList;
        //    66: dup            
        //    67: aload_3         /* $this$map$iv */
        //    68: bipush          10
        //    70: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    73: invokespecial   java/util/ArrayList.<init>:(I)V
        //    76: checkcast       Ljava/util/Collection;
        //    79: astore          destination$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$mapTo
        //    84: aload           $this$mapTo$iv$iv
        //    86: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    91: astore          8
        //    93: aload           8
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            154
        //   103: aload           8
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: astore          item$iv$iv
        //   112: aload           destination$iv$iv
        //   114: aload           item$iv$iv
        //   116: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   119: astore          10
        //   121: astore          12
        //   123: iconst_0       
        //   124: istore          $i$a$-map-StarProjectionImplKt$starProjectionType$typeParameters$1
        //   126: aload           it
        //   128: dup            
        //   129: ldc             "it"
        //   131: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   134: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   139: astore          13
        //   141: aload           12
        //   143: aload           13
        //   145: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   150: pop            
        //   151: goto            93
        //   154: aload           destination$iv$iv
        //   156: checkcast       Ljava/util/List;
        //   159: astore_2        /* typeParameters */
        //   160: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt$starProjectionType$1;
        //   163: dup            
        //   164: aload_2         /* typeParameters */
        //   165: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImplKt$starProjectionType$1.<init>:(Ljava/util/List;)V
        //   168: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   171: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.create:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   174: aload_0         /* $this$starProjectionType */
        //   175: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   180: dup            
        //   181: ldc             "this.upperBounds"
        //   183: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   186: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   189: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   192: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   195: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   198: dup            
        //   199: ifnull          205
        //   202: goto            225
        //   205: pop            
        //   206: aload_0         /* $this$starProjectionType */
        //   207: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   210: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   213: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getDefaultBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   216: dup            
        //   217: ldc             "builtIns.defaultBound"
        //   219: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   225: areturn        
        //    StackMapTable: 00 05 5A 07 00 22 FF 00 42 00 09 07 00 14 00 00 00 00 00 07 00 44 00 07 00 4A 00 00 F9 00 3C FF 00 32 00 01 07 00 14 00 01 07 00 71 FF 00 13 00 00 00 01 07 00 71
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
