// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class SpecialTypesKt
{
    @Nullable
    public static final AbbreviatedType getAbbreviatedType(@NotNull final KotlinType $this$getAbbreviatedType) {
        Intrinsics.checkParameterIsNotNull($this$getAbbreviatedType, "$this$getAbbreviatedType");
        UnwrappedType unwrap;
        if (!((unwrap = $this$getAbbreviatedType.unwrap()) instanceof AbbreviatedType)) {
            unwrap = null;
        }
        return (AbbreviatedType)unwrap;
    }
    
    @Nullable
    public static final SimpleType getAbbreviation(@NotNull final KotlinType $this$getAbbreviation) {
        Intrinsics.checkParameterIsNotNull($this$getAbbreviation, "$this$getAbbreviation");
        final AbbreviatedType abbreviatedType = getAbbreviatedType($this$getAbbreviation);
        return (abbreviatedType != null) ? abbreviatedType.getAbbreviation() : null;
    }
    
    @NotNull
    public static final SimpleType withAbbreviation(@NotNull final SimpleType $this$withAbbreviation, @NotNull final SimpleType abbreviatedType) {
        Intrinsics.checkParameterIsNotNull($this$withAbbreviation, "$this$withAbbreviation");
        Intrinsics.checkParameterIsNotNull(abbreviatedType, "abbreviatedType");
        if (KotlinTypeKt.isError($this$withAbbreviation)) {
            return $this$withAbbreviation;
        }
        return new AbbreviatedType($this$withAbbreviation, abbreviatedType);
    }
    
    public static final boolean isDefinitelyNotNullType(@NotNull final KotlinType $this$isDefinitelyNotNullType) {
        Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
        return $this$isDefinitelyNotNullType.unwrap() instanceof DefinitelyNotNullType;
    }
    
    @NotNull
    public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(@NotNull final SimpleType $this$makeSimpleTypeDefinitelyNotNullOrNotNull) {
        Intrinsics.checkParameterIsNotNull($this$makeSimpleTypeDefinitelyNotNullOrNotNull, "$this$makeSimpleTypeDefinitelyNotNullOrNotNull");
        final DefinitelyNotNullType definitelyNotNull$descriptors = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors($this$makeSimpleTypeDefinitelyNotNullOrNotNull);
        SimpleType nullableAsSpecified = (definitelyNotNull$descriptors != null) ? definitelyNotNull$descriptors : makeIntersectionTypeDefinitelyNotNullOrNotNull($this$makeSimpleTypeDefinitelyNotNullOrNotNull);
        if (nullableAsSpecified == null) {
            nullableAsSpecified = $this$makeSimpleTypeDefinitelyNotNullOrNotNull.makeNullableAsSpecified(false);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public static final UnwrappedType makeDefinitelyNotNullOrNotNull(@NotNull final UnwrappedType $this$makeDefinitelyNotNullOrNotNull) {
        Intrinsics.checkParameterIsNotNull($this$makeDefinitelyNotNullOrNotNull, "$this$makeDefinitelyNotNullOrNotNull");
        final DefinitelyNotNullType definitelyNotNull$descriptors = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors($this$makeDefinitelyNotNullOrNotNull);
        UnwrappedType nullableAsSpecified = (definitelyNotNull$descriptors != null) ? definitelyNotNull$descriptors : ((UnwrappedType)makeIntersectionTypeDefinitelyNotNullOrNotNull($this$makeDefinitelyNotNullOrNotNull));
        if (nullableAsSpecified == null) {
            nullableAsSpecified = $this$makeDefinitelyNotNullOrNotNull.makeNullableAsSpecified(false);
        }
        return nullableAsSpecified;
    }
    
    private static final SimpleType makeIntersectionTypeDefinitelyNotNullOrNotNull(@NotNull final KotlinType $this$makeIntersectionTypeDefinitelyNotNullOrNotNull) {
        TypeConstructor constructor;
        if (!((constructor = $this$makeIntersectionTypeDefinitelyNotNullOrNotNull.getConstructor()) instanceof IntersectionTypeConstructor)) {
            constructor = null;
        }
        final IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor)constructor;
        if (intersectionTypeConstructor == null) {
            return null;
        }
        final IntersectionTypeConstructor typeConstructor = intersectionTypeConstructor;
        final IntersectionTypeConstructor definitelyNotNullOrNotNull = makeDefinitelyNotNullOrNotNull(typeConstructor);
        if (definitelyNotNullOrNotNull != null) {
            final IntersectionTypeConstructor definitelyNotNullConstructor = definitelyNotNullOrNotNull;
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope($this$makeIntersectionTypeDefinitelyNotNullOrNotNull.getAnnotations(), definitelyNotNullConstructor, CollectionsKt__CollectionsKt.emptyList(), false, definitelyNotNullConstructor.createScopeForKotlinType());
        }
        return null;
    }
    
    private static final IntersectionTypeConstructor makeDefinitelyNotNullOrNotNull(@NotNull final IntersectionTypeConstructor $this$makeDefinitelyNotNullOrNotNull) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$transformComponents$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$transformComponents */
        //     4: iconst_0       
        //     5: istore_3        /* changed$iv */
        //     6: aload_1         /* $this$transformComponents$iv */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$map$iv$iv
        //    15: iconst_0       
        //    16: istore          $i$f$map
        //    18: aload           $this$map$iv$iv
        //    20: astore          6
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload           $this$map$iv$iv
        //    28: bipush          10
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          9
        //    53: aload           9
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            141
        //    63: aload           9
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv$iv
        //    72: aload           destination$iv$iv$iv
        //    74: aload           item$iv$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    79: astore          11
        //    81: astore          12
        //    83: iconst_0       
        //    84: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //    86: aload           it$iv
        //    88: astore          it
        //    90: iconst_0       
        //    91: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$1
        //    93: aload           it
        //    95: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeUtils.isNullableType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    98: ifeq            124
        //   101: iconst_1       
        //   102: istore_3        /* changed$iv */
        //   103: aload           it$iv
        //   105: astore          it
        //   107: iconst_0       
        //   108: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$2
        //   110: aload           it
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   115: invokestatic    kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.makeDefinitelyNotNullOrNotNull:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   118: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   121: goto            126
        //   124: aload           it$iv
        //   126: astore          14
        //   128: aload           12
        //   130: aload           14
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: goto            53
        //   141: aload           destination$iv$iv$iv
        //   143: checkcast       Ljava/util/List;
        //   146: astore          newSupertypes$iv
        //   148: iload_3         /* changed$iv */
        //   149: ifne            156
        //   152: aconst_null    
        //   153: goto            168
        //   156: new             Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   159: dup            
        //   160: aload           newSupertypes$iv
        //   162: checkcast       Ljava/util/Collection;
        //   165: invokespecial   kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   168: areturn        
        //    StackMapTable: 00 06 FF 00 35 00 0A 00 00 00 01 00 00 00 07 00 8E 00 07 00 94 00 00 FE 00 46 00 07 00 13 07 00 8E FF 00 01 00 0D 00 00 00 01 00 00 00 07 00 8E 00 07 00 94 00 00 07 00 8E 00 01 07 00 13 FF 00 0E 00 08 00 00 00 01 00 00 00 07 00 8E 00 00 FF 00 0E 00 11 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 A9 00 00 FF 00 0B 00 00 00 01 07 00 60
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
