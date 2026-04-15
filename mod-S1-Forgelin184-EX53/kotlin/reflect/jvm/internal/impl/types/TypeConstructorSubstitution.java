// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class TypeConstructorSubstitution extends TypeSubstitution
{
    public static final Companion Companion;
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.get(key.getConstructor());
    }
    
    @Nullable
    public abstract TypeProjection get(@NotNull final TypeConstructor p0);
    
    static {
        Companion = new Companion(null);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final TypeConstructorSubstitution createByConstructorsMap(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map) {
        return TypeConstructorSubstitution.Companion.createByConstructorsMap$default(TypeConstructorSubstitution.Companion, map, false, 2, null);
    }
    
    @JvmStatic
    @NotNull
    public static final TypeSubstitution create(@NotNull final TypeConstructor typeConstructor, @NotNull final List<? extends TypeProjection> arguments) {
        return TypeConstructorSubstitution.Companion.create(typeConstructor, arguments);
    }
    
    public static final class Companion
    {
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TypeConstructorSubstitution createByConstructorsMap(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map, final boolean approximateCapturedTypes) {
            Intrinsics.checkParameterIsNotNull(map, "map");
            return (TypeConstructorSubstitution)new TypeConstructorSubstitution$Companion$createByConstructorsMap.TypeConstructorSubstitution$Companion$createByConstructorsMap$1((Map)map, approximateCapturedTypes);
        }
        
        public static /* synthetic */ TypeConstructorSubstitution createByConstructorsMap$default(final Companion companion, final Map map, boolean approximateCapturedTypes, final int n, final Object o) {
            if ((n & 0x2) != 0x0) {
                approximateCapturedTypes = false;
            }
            return companion.createByConstructorsMap(map, approximateCapturedTypes);
        }
        
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final KotlinType kotlinType) {
            Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
            return this.create(kotlinType.getConstructor(), kotlinType.getArguments());
        }
        
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final TypeConstructor typeConstructor, @NotNull final List<? extends TypeProjection> arguments) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "typeConstructor"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* arguments */
            //     7: ldc             "arguments"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_1         /* typeConstructor */
            //    13: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    18: dup            
            //    19: ldc             "typeConstructor.parameters"
            //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    24: astore_3        /* parameters */
            //    25: aload_3         /* parameters */
            //    26: invokestatic    kotlin/collections/CollectionsKt.lastOrNull:(Ljava/util/List;)Ljava/lang/Object;
            //    29: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //    32: dup            
            //    33: ifnull          44
            //    36: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.isCapturedFromOuterDeclaration:()Z
            //    41: goto            46
            //    44: pop            
            //    45: iconst_0       
            //    46: ifeq            208
            //    49: aload_0         /* this */
            //    50: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
            //    53: aload_1         /* typeConstructor */
            //    54: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    59: dup            
            //    60: ldc             "typeConstructor.parameters"
            //    62: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    65: checkcast       Ljava/lang/Iterable;
            //    68: astore          4
            //    70: astore          13
            //    72: iconst_0       
            //    73: istore          $i$f$map
            //    75: aload           $this$map$iv
            //    77: astore          6
            //    79: new             Ljava/util/ArrayList;
            //    82: dup            
            //    83: aload           $this$map$iv
            //    85: bipush          10
            //    87: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    90: invokespecial   java/util/ArrayList.<init>:(I)V
            //    93: checkcast       Ljava/util/Collection;
            //    96: astore          destination$iv$iv
            //    98: iconst_0       
            //    99: istore          $i$f$mapTo
            //   101: aload           $this$mapTo$iv$iv
            //   103: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   108: astore          9
            //   110: aload           9
            //   112: invokeinterface java/util/Iterator.hasNext:()Z
            //   117: ifeq            171
            //   120: aload           9
            //   122: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   127: astore          item$iv$iv
            //   129: aload           destination$iv$iv
            //   131: aload           item$iv$iv
            //   133: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   136: astore          11
            //   138: astore          14
            //   140: iconst_0       
            //   141: istore          $i$a$-map-TypeConstructorSubstitution$Companion$create$1
            //   143: aload           it
            //   145: dup            
            //   146: ldc             "it"
            //   148: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   151: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   156: astore          15
            //   158: aload           14
            //   160: aload           15
            //   162: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   167: pop            
            //   168: goto            110
            //   171: aload           destination$iv$iv
            //   173: checkcast       Ljava/util/List;
            //   176: astore          14
            //   178: aload           13
            //   180: aload           14
            //   182: checkcast       Ljava/lang/Iterable;
            //   185: aload_2         /* arguments */
            //   186: checkcast       Ljava/lang/Iterable;
            //   189: invokestatic    kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
            //   192: checkcast       Ljava/lang/Iterable;
            //   195: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
            //   198: iconst_0       
            //   199: iconst_2       
            //   200: aconst_null    
            //   201: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.createByConstructorsMap$default:(Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;Ljava/util/Map;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
            //   204: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   207: areturn        
            //   208: new             Lkotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
            //   211: dup            
            //   212: aload_3         /* parameters */
            //   213: aload_2         /* arguments */
            //   214: invokespecial   kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.<init>:(Ljava/util/List;Ljava/util/List;)V
            //   217: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   220: areturn        
            //    Signature:
            //  (Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;>;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //    StackMapTable: 00 05 FF 00 2C 00 04 07 00 02 07 00 3C 07 00 52 07 00 52 00 01 07 00 4C 41 01 FF 00 3F 00 0E 00 00 07 00 52 00 00 00 00 07 00 5F 00 07 00 65 00 00 00 07 00 02 00 00 FF 00 3C 00 0E 00 00 07 00 52 00 00 00 00 07 00 5F 00 00 00 00 00 07 00 02 00 00 FF 00 24 00 04 00 00 07 00 52 07 00 52 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private Companion() {
        }
    }
}
