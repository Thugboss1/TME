// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class TypeParameterUtilsKt
{
    @NotNull
    public static final List<TypeParameterDescriptor> computeConstructorTypeParameters(@NotNull final ClassifierDescriptorWithTypeParameters $this$computeConstructorTypeParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$computeConstructorTypeParameters"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$computeConstructorTypeParameters */
        //     7: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getDeclaredTypeParameters:()Ljava/util/List;
        //    12: dup            
        //    13: ldc             "declaredTypeParameters"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: astore_1        /* declaredParameters */
        //    19: aload_0         /* $this$computeConstructorTypeParameters */
        //    20: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.isInner:()Z
        //    25: ifne            42
        //    28: aload_0         /* $this$computeConstructorTypeParameters */
        //    29: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    34: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    37: ifne            42
        //    40: aload_1         /* declaredParameters */
        //    41: areturn        
        //    42: aload_0         /* $this$computeConstructorTypeParameters */
        //    43: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    46: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getParents:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/sequences/Sequence;
        //    49: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$1.INSTANCE:Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$1;
        //    52: checkcast       Lkotlin/jvm/functions/Function1;
        //    55: invokestatic    kotlin/sequences/SequencesKt.takeWhile:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    58: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2.INSTANCE:Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2;
        //    61: checkcast       Lkotlin/jvm/functions/Function1;
        //    64: invokestatic    kotlin/sequences/SequencesKt.flatMap:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    67: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    70: astore_2        /* parametersFromContainingFunctions */
        //    71: aload_0         /* $this$computeConstructorTypeParameters */
        //    72: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    75: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getParents:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/sequences/Sequence;
        //    78: astore          $this$firstIsInstanceOrNull$iv
        //    80: iconst_0       
        //    81: istore          $i$f$firstIsInstanceOrNull
        //    83: aload           $this$firstIsInstanceOrNull$iv
        //    85: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    90: astore          6
        //    92: aload           6
        //    94: invokeinterface java/util/Iterator.hasNext:()Z
        //    99: ifeq            124
        //   102: aload           6
        //   104: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   109: astore          element$iv
        //   111: aload           element$iv
        //   113: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   116: ifeq            92
        //   119: aload           element$iv
        //   121: goto            125
        //   124: aconst_null    
        //   125: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   128: dup            
        //   129: ifnull          149
        //   132: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   137: dup            
        //   138: ifnull          149
        //   141: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   146: goto            151
        //   149: pop            
        //   150: aconst_null    
        //   151: astore          4
        //   153: iconst_0       
        //   154: istore          5
        //   156: aload           4
        //   158: dup            
        //   159: ifnull          165
        //   162: goto            169
        //   165: pop            
        //   166: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   169: astore_3        /* containingClassTypeConstructorParameters */
        //   170: aload_2         /* parametersFromContainingFunctions */
        //   171: invokeinterface java/util/List.isEmpty:()Z
        //   176: ifeq            201
        //   179: aload_3         /* containingClassTypeConstructorParameters */
        //   180: invokeinterface java/util/List.isEmpty:()Z
        //   185: ifeq            201
        //   188: aload_0         /* $this$computeConstructorTypeParameters */
        //   189: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters.getDeclaredTypeParameters:()Ljava/util/List;
        //   194: dup            
        //   195: ldc             "declaredTypeParameters"
        //   197: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   200: areturn        
        //   201: aload_2         /* parametersFromContainingFunctions */
        //   202: checkcast       Ljava/util/Collection;
        //   205: aload_3         /* containingClassTypeConstructorParameters */
        //   206: checkcast       Ljava/lang/Iterable;
        //   209: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   212: checkcast       Ljava/lang/Iterable;
        //   215: astore          $this$map$iv
        //   217: iconst_0       
        //   218: istore          $i$f$map
        //   220: aload           $this$map$iv
        //   222: astore          7
        //   224: new             Ljava/util/ArrayList;
        //   227: dup            
        //   228: aload           $this$map$iv
        //   230: bipush          10
        //   232: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   235: invokespecial   java/util/ArrayList.<init>:(I)V
        //   238: checkcast       Ljava/util/Collection;
        //   241: astore          destination$iv$iv
        //   243: iconst_0       
        //   244: istore          $i$f$mapTo
        //   246: aload           $this$mapTo$iv$iv
        //   248: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   253: astore          10
        //   255: aload           10
        //   257: invokeinterface java/util/Iterator.hasNext:()Z
        //   262: ifeq            324
        //   265: aload           10
        //   267: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   272: astore          item$iv$iv
        //   274: aload           destination$iv$iv
        //   276: aload           item$iv$iv
        //   278: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   281: astore          12
        //   283: astore          14
        //   285: iconst_0       
        //   286: istore          $i$a$-map-TypeParameterUtilsKt$computeConstructorTypeParameters$additional$1
        //   288: aload           it
        //   290: dup            
        //   291: ldc             "it"
        //   293: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   296: aload_0         /* $this$computeConstructorTypeParameters */
        //   297: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   300: aload_1         /* declaredParameters */
        //   301: invokeinterface java/util/List.size:()I
        //   306: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt.capturedCopyForInnerDeclaration:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;I)Lkotlin/reflect/jvm/internal/impl/descriptors/CapturedTypeParameterDescriptor;
        //   309: astore          15
        //   311: aload           14
        //   313: aload           15
        //   315: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   320: pop            
        //   321: goto            255
        //   324: aload           destination$iv$iv
        //   326: checkcast       Ljava/util/List;
        //   329: astore          additional
        //   331: aload_1         /* declaredParameters */
        //   332: checkcast       Ljava/util/Collection;
        //   335: aload           additional
        //   337: checkcast       Ljava/lang/Iterable;
        //   340: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   343: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;
        //    StackMapTable: 00 0B FC 00 2A 07 00 2B FF 00 31 00 07 07 00 16 07 00 2B 07 00 2B 00 00 00 07 00 51 00 00 FF 00 1F 00 03 07 00 16 07 00 2B 07 00 2B 00 00 40 07 00 04 57 07 00 04 41 07 00 2B 4D 07 00 2B 43 07 00 2B FC 00 1F 07 00 2B FF 00 35 00 0B 07 00 16 07 00 2B 00 00 00 00 00 00 07 00 6D 00 07 00 51 00 00 FF 00 44 00 09 00 07 00 2B 00 00 00 00 00 00 07 00 6D 00 00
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
    
    private static final CapturedTypeParameterDescriptor capturedCopyForInnerDeclaration(@NotNull final TypeParameterDescriptor $this$capturedCopyForInnerDeclaration, final DeclarationDescriptor declarationDescriptor, final int declaredTypeParametersCount) {
        return new CapturedTypeParameterDescriptor($this$capturedCopyForInnerDeclaration, declarationDescriptor, declaredTypeParametersCount);
    }
    
    @Nullable
    public static final PossiblyInnerType buildPossiblyInnerType(@NotNull final KotlinType $this$buildPossiblyInnerType) {
        Intrinsics.checkParameterIsNotNull($this$buildPossiblyInnerType, "$this$buildPossiblyInnerType");
        ClassifierDescriptor declarationDescriptor;
        if (!((declarationDescriptor = $this$buildPossiblyInnerType.getConstructor().getDeclarationDescriptor()) instanceof ClassifierDescriptorWithTypeParameters)) {
            declarationDescriptor = null;
        }
        return buildPossiblyInnerType($this$buildPossiblyInnerType, (ClassifierDescriptorWithTypeParameters)declarationDescriptor, 0);
    }
    
    private static final PossiblyInnerType buildPossiblyInnerType(@NotNull final KotlinType $this$buildPossiblyInnerType, final ClassifierDescriptorWithTypeParameters classifierDescriptor, final int index) {
        if (classifierDescriptor == null || ErrorUtils.isError(classifierDescriptor)) {
            return null;
        }
        final int toIndex = classifierDescriptor.getDeclaredTypeParameters().size() + index;
        if (classifierDescriptor.isInner()) {
            final List<TypeProjection> subList;
            final List argumentsSubList = subList = $this$buildPossiblyInnerType.getArguments().subList(index, toIndex);
            DeclarationDescriptor containingDeclaration;
            if (!((containingDeclaration = classifierDescriptor.getContainingDeclaration()) instanceof ClassifierDescriptorWithTypeParameters)) {
                containingDeclaration = null;
            }
            return new PossiblyInnerType(classifierDescriptor, subList, buildPossiblyInnerType($this$buildPossiblyInnerType, (ClassifierDescriptorWithTypeParameters)containingDeclaration, toIndex));
        }
        final boolean b = toIndex == $this$buildPossiblyInnerType.getArguments().size() || DescriptorUtils.isLocal(classifierDescriptor);
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)($this$buildPossiblyInnerType.getArguments().size() - toIndex + " trailing arguments were found in " + $this$buildPossiblyInnerType + " type"));
        }
        return new PossiblyInnerType(classifierDescriptor, $this$buildPossiblyInnerType.getArguments().subList(index, $this$buildPossiblyInnerType.getArguments().size()), null);
    }
}
