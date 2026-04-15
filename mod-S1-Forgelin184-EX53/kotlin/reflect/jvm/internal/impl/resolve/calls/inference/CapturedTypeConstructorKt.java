// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public final class CapturedTypeConstructorKt
{
    @NotNull
    public static final KotlinType createCapturedType(@NotNull final TypeProjection typeProjection) {
        Intrinsics.checkParameterIsNotNull(typeProjection, "typeProjection");
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }
    
    public static final boolean isCaptured(@NotNull final KotlinType $this$isCaptured) {
        Intrinsics.checkParameterIsNotNull($this$isCaptured, "$this$isCaptured");
        return $this$isCaptured.getConstructor() instanceof CapturedTypeConstructor;
    }
    
    @NotNull
    public static final TypeSubstitution wrapWithCapturingSubstitution(@NotNull final TypeSubstitution $this$wrapWithCapturingSubstitution, final boolean needApproximation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$wrapWithCapturingSubstitution"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$wrapWithCapturingSubstitution */
        //     7: instanceof      Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    10: ifeq            227
        //    13: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    14: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getParameters:()[Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    20: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    21: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    24: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getArguments:()[Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    27: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    28: checkcast       Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getParameters:()[Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    34: invokestatic    kotlin/collections/ArraysKt.zip:([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;
        //    37: checkcast       Ljava/lang/Iterable;
        //    40: astore_2       
        //    41: astore          13
        //    43: iconst_0       
        //    44: istore_3        /* $i$f$map */
        //    45: aload_2         /* $this$map$iv */
        //    46: astore          4
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: aload_2         /* $this$map$iv */
        //    53: bipush          10
        //    55: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    58: invokespecial   java/util/ArrayList.<init>:(I)V
        //    61: checkcast       Ljava/util/Collection;
        //    64: astore          destination$iv$iv
        //    66: iconst_0       
        //    67: istore          $i$f$mapTo
        //    69: aload           $this$mapTo$iv$iv
        //    71: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    76: astore          7
        //    78: aload           7
        //    80: invokeinterface java/util/Iterator.hasNext:()Z
        //    85: ifeq            145
        //    88: aload           7
        //    90: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    95: astore          item$iv$iv
        //    97: aload           destination$iv$iv
        //    99: aload           item$iv$iv
        //   101: checkcast       Lkotlin/Pair;
        //   104: astore          9
        //   106: astore          14
        //   108: iconst_0       
        //   109: istore          $i$a$-map-CapturedTypeConstructorKt$wrapWithCapturingSubstitution$1
        //   111: aload           it
        //   113: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   116: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   119: aload           it
        //   121: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   124: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   127: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt.createCapturedIfNeeded:(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   130: astore          15
        //   132: aload           14
        //   134: aload           15
        //   136: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   141: pop            
        //   142: goto            78
        //   145: aload           destination$iv$iv
        //   147: checkcast       Ljava/util/List;
        //   150: astore          14
        //   152: aload           13
        //   154: aload           14
        //   156: checkcast       Ljava/util/Collection;
        //   159: astore_2       
        //   160: astore          13
        //   162: iconst_0       
        //   163: istore_3        /* $i$f$toTypedArray */
        //   164: aload_2         /* $this$toTypedArray$iv */
        //   165: astore          thisCollection$iv
        //   167: aload           thisCollection$iv
        //   169: iconst_0       
        //   170: anewarray       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   173: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   178: dup            
        //   179: ifnonnull       192
        //   182: new             Lkotlin/TypeCastException;
        //   185: dup            
        //   186: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   188: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   191: athrow         
        //   192: astore          14
        //   194: aload           13
        //   196: aload           14
        //   198: checkcast       [Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   201: iload_1         /* needApproximation */
        //   202: istore          16
        //   204: astore          17
        //   206: astore          18
        //   208: new             Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //   211: dup            
        //   212: aload           18
        //   214: aload           17
        //   216: iload           16
        //   218: invokespecial   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.<init>:([Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;[Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Z)V
        //   221: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   224: goto            240
        //   227: new             Lkotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2;
        //   230: dup            
        //   231: aload_0         /* $this$wrapWithCapturingSubstitution */
        //   232: iload_1         /* needApproximation */
        //   233: aload_0         /* $this$wrapWithCapturingSubstitution */
        //   234: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2.<init>:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;ZLkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)V
        //   237: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   240: areturn        
        //    StackMapTable: 00 05 FF 00 4E 00 0E 00 01 00 00 00 07 00 4B 00 07 00 51 00 00 00 00 00 07 00 53 00 00 FF 00 42 00 0E 00 01 00 00 00 07 00 4B 00 00 00 00 00 00 00 07 00 53 00 00 FF 00 2E 00 0E 00 01 00 00 00 00 00 00 00 00 00 00 00 07 00 53 00 01 07 00 7E FF 00 22 00 02 07 00 85 01 00 00 FF 00 0C 00 00 00 01 07 00 85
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
    
    private static final TypeProjection createCapturedIfNeeded(@NotNull final TypeProjection $this$createCapturedIfNeeded, final TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || $this$createCapturedIfNeeded.getProjectionKind() == Variance.INVARIANT) {
            return $this$createCapturedIfNeeded;
        }
        if (typeParameterDescriptor.getVariance() == $this$createCapturedIfNeeded.getProjectionKind()) {
            TypeProjection typeProjection;
            if ($this$createCapturedIfNeeded.isStarProjection()) {
                final StorageManager no_LOCKS = LockBasedStorageManager.NO_LOCKS;
                Intrinsics.checkExpressionValueIsNotNull(no_LOCKS, "LockBasedStorageManager.NO_LOCKS");
                typeProjection = new TypeProjectionImpl(new LazyWrappedType(no_LOCKS, (Function0<? extends KotlinType>)new CapturedTypeConstructorKt$createCapturedIfNeeded.CapturedTypeConstructorKt$createCapturedIfNeeded$1($this$createCapturedIfNeeded)));
            }
            else {
                typeProjection = new TypeProjectionImpl($this$createCapturedIfNeeded.getType());
            }
            return typeProjection;
        }
        return new TypeProjectionImpl(createCapturedType($this$createCapturedIfNeeded));
    }
}
