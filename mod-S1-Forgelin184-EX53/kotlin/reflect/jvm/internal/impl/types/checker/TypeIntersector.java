// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin._Assertions;
import kotlin.jvm.functions.Function2;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.List;

public final class TypeIntersector
{
    public static final TypeIntersector INSTANCE;
    
    @NotNull
    public final SimpleType intersectTypes$descriptors(@NotNull final List<? extends SimpleType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* types */
        //     7: invokeinterface java/util/List.size:()I
        //    12: iconst_1       
        //    13: if_icmple       20
        //    16: iconst_1       
        //    17: goto            21
        //    20: iconst_0       
        //    21: istore_2       
        //    22: iconst_0       
        //    23: istore_3       
        //    24: getstatic       kotlin/_Assertions.ENABLED:Z
        //    27: ifeq            76
        //    30: iload_2        
        //    31: ifne            76
        //    34: iconst_0       
        //    35: istore          $i$a$-assert-TypeIntersector$intersectTypes$1
        //    37: new             Ljava/lang/StringBuilder;
        //    40: dup            
        //    41: invokespecial   java/lang/StringBuilder.<init>:()V
        //    44: ldc             "Size should be at least 2, but it is "
        //    46: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    49: aload_1         /* types */
        //    50: invokeinterface java/util/List.size:()I
        //    55: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    58: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    61: astore          null
        //    63: new             Ljava/lang/AssertionError;
        //    66: dup            
        //    67: aload           4
        //    69: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    72: checkcast       Ljava/lang/Throwable;
        //    75: athrow         
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: invokespecial   java/util/ArrayList.<init>:()V
        //    83: astore_2        /* inputTypes */
        //    84: aload_1         /* types */
        //    85: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    90: astore          4
        //    92: aload           4
        //    94: invokeinterface java/util/Iterator.hasNext:()Z
        //    99: ifeq            307
        //   102: aload           4
        //   104: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   109: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   112: astore_3        /* type */
        //   113: aload_3         /* type */
        //   114: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   117: instanceof      Lkotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   120: ifeq            298
        //   123: aload_2         /* inputTypes */
        //   124: aload_3         /* type */
        //   125: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   128: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //   133: dup            
        //   134: ldc             "type.constructor.supertypes"
        //   136: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: astore          5
        //   144: astore          19
        //   146: iconst_0       
        //   147: istore          $i$f$map
        //   149: aload           $this$map$iv
        //   151: astore          7
        //   153: new             Ljava/util/ArrayList;
        //   156: dup            
        //   157: aload           $this$map$iv
        //   159: bipush          10
        //   161: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   164: invokespecial   java/util/ArrayList.<init>:(I)V
        //   167: checkcast       Ljava/util/Collection;
        //   170: astore          destination$iv$iv
        //   172: iconst_0       
        //   173: istore          $i$f$mapTo
        //   175: aload           $this$mapTo$iv$iv
        //   177: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   182: astore          10
        //   184: aload           10
        //   186: invokeinterface java/util/Iterator.hasNext:()Z
        //   191: ifeq            277
        //   194: aload           10
        //   196: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   201: astore          item$iv$iv
        //   203: aload           destination$iv$iv
        //   205: aload           item$iv$iv
        //   207: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   210: astore          12
        //   212: astore          20
        //   214: iconst_0       
        //   215: istore          $i$a$-map-TypeIntersector$intersectTypes$2
        //   217: aload           it
        //   219: dup            
        //   220: ldc             "it"
        //   222: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   225: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   228: astore          14
        //   230: iconst_0       
        //   231: istore          15
        //   233: iconst_0       
        //   234: istore          16
        //   236: aload           14
        //   238: astore          it
        //   240: iconst_0       
        //   241: istore          $i$a$-let-TypeIntersector$intersectTypes$2$1
        //   243: aload_3         /* type */
        //   244: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   247: ifeq            259
        //   250: aload           it
        //   252: iconst_1       
        //   253: invokevirtual   kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   256: goto            261
        //   259: aload           it
        //   261: nop            
        //   262: astore          21
        //   264: aload           20
        //   266: aload           21
        //   268: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   273: pop            
        //   274: goto            184
        //   277: aload           destination$iv$iv
        //   279: checkcast       Ljava/util/List;
        //   282: astore          20
        //   284: aload           19
        //   286: aload           20
        //   288: checkcast       Ljava/util/Collection;
        //   291: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   294: pop            
        //   295: goto            304
        //   298: aload_2         /* inputTypes */
        //   299: aload_3         /* type */
        //   300: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   303: pop            
        //   304: goto            92
        //   307: aload_2         /* inputTypes */
        //   308: checkcast       Ljava/lang/Iterable;
        //   311: astore          4
        //   313: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.START:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   316: astore          initial$iv
        //   318: iconst_0       
        //   319: istore          $i$f$fold
        //   321: aload           initial$iv
        //   323: astore          accumulator$iv
        //   325: aload           $this$fold$iv
        //   327: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   332: astore          8
        //   334: aload           8
        //   336: invokeinterface java/util/Iterator.hasNext:()Z
        //   341: ifeq            379
        //   344: aload           8
        //   346: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   351: astore          element$iv
        //   353: aload           accumulator$iv
        //   355: aload           element$iv
        //   357: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   360: astore          10
        //   362: astore          p1
        //   364: iconst_0       
        //   365: istore          $i$a$-unknown-TypeIntersector$intersectTypes$resultNullability$1
        //   367: aload           p1
        //   369: aload           p2
        //   371: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.combine:(Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;)Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   374: astore          accumulator$iv
        //   376: goto            334
        //   379: aload           accumulator$iv
        //   381: astore_3        /* resultNullability */
        //   382: aload_2         /* inputTypes */
        //   383: checkcast       Ljava/lang/Iterable;
        //   386: astore          5
        //   388: new             Ljava/util/LinkedHashSet;
        //   391: dup            
        //   392: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   395: checkcast       Ljava/util/Collection;
        //   398: astore          destination$iv
        //   400: iconst_0       
        //   401: istore          $i$f$mapTo
        //   403: aload           $this$mapTo$iv
        //   405: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   410: astore          8
        //   412: aload           8
        //   414: invokeinterface java/util/Iterator.hasNext:()Z
        //   419: ifeq            477
        //   422: aload           8
        //   424: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   429: astore          item$iv
        //   431: aload           destination$iv
        //   433: aload           item$iv
        //   435: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   438: astore          10
        //   440: astore          19
        //   442: iconst_0       
        //   443: istore          $i$a$-mapTo-TypeIntersector$intersectTypes$correctNullability$1
        //   445: aload_3         /* resultNullability */
        //   446: getstatic       kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector$ResultNullability;
        //   449: if_acmpne       460
        //   452: aload           it
        //   454: invokestatic    kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   457: goto            462
        //   460: aload           it
        //   462: astore          20
        //   464: aload           19
        //   466: aload           20
        //   468: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   473: pop            
        //   474: goto            412
        //   477: aload           destination$iv
        //   479: checkcast       Ljava/util/LinkedHashSet;
        //   482: astore          correctNullability
        //   484: aload_0         /* this */
        //   485: aload           correctNullability
        //   487: checkcast       Ljava/util/Set;
        //   490: invokespecial   kotlin/reflect/jvm/internal/impl/types/checker/TypeIntersector.intersectTypesWithoutIntersectionType:(Ljava/util/Set;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   493: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/SimpleType;>;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    StackMapTable: 00 11 14 40 01 36 FF 00 0F 00 05 07 00 02 00 07 00 43 00 07 00 4A 00 00 FF 00 5B 00 14 07 00 02 00 07 00 43 07 00 54 07 00 4A 00 00 00 07 00 72 00 07 00 4A 00 00 00 00 00 00 00 00 07 00 43 00 00 FF 00 4A 00 15 07 00 02 00 07 00 43 07 00 54 07 00 4A 00 00 00 07 00 72 00 07 00 4A 00 00 00 00 00 00 07 00 54 00 07 00 43 07 00 72 00 00 FF 00 01 00 15 07 00 02 00 07 00 43 07 00 54 07 00 4A 00 00 00 07 00 72 00 07 00 4A 00 00 00 00 00 00 00 00 07 00 43 07 00 72 00 01 07 00 54 FF 00 0F 00 14 07 00 02 00 07 00 43 00 07 00 4A 00 00 00 07 00 72 00 00 00 00 00 00 00 00 00 00 07 00 43 00 00 FF 00 14 00 05 07 00 02 00 07 00 43 07 00 54 07 00 4A 00 00 FF 00 05 00 05 07 00 02 00 07 00 43 00 07 00 4A 00 00 F9 00 02 FF 00 1A 00 09 07 00 02 00 07 00 43 00 00 00 00 07 00 07 07 00 4A 00 00 FA 00 2C FF 00 20 00 09 07 00 02 00 00 07 00 07 00 00 07 00 72 00 07 00 4A 00 00 FF 00 2F 00 14 07 00 02 00 00 07 00 07 00 00 07 00 72 00 07 00 4A 00 07 00 54 00 00 00 00 00 00 00 00 07 00 72 00 00 FF 00 01 00 14 07 00 02 00 00 07 00 07 00 00 07 00 72 00 07 00 4A 00 00 00 00 00 00 00 00 00 00 07 00 72 00 01 07 00 54 FF 00 0E 00 07 07 00 02 00 00 00 00 00 07 00 72 00 00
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
    
    private final SimpleType intersectTypesWithoutIntersectionType(final Set<? extends SimpleType> inputTypes) {
        if (inputTypes.size() != 0) {
            return CollectionsKt___CollectionsKt.single((Iterable<? extends SimpleType>)inputTypes);
        }
        final Function0 errorMessage = (Function0)new TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage.TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1((Set)inputTypes);
        final Collection filteredEqualTypes = this.filterTypes(inputTypes, (Function2<? super SimpleType, ? super SimpleType, Boolean>)new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes.TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1((TypeIntersector)this));
        final boolean b = !filteredEqualTypes.isEmpty();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError(errorMessage.invoke());
        }
        final SimpleType intersectionType = IntegerLiteralTypeConstructor.Companion.findIntersectionType(filteredEqualTypes);
        if (intersectionType != null) {
            final SimpleType it = intersectionType;
            final int n = 0;
            return it;
        }
        final Collection filteredSuperAndEqualTypes = this.filterTypes(filteredEqualTypes, (Function2<? super SimpleType, ? super SimpleType, Boolean>)new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes.TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1(NewKotlinTypeChecker.INSTANCE));
        final boolean b2 = !filteredSuperAndEqualTypes.isEmpty();
        if (_Assertions.ENABLED && !b2) {
            throw new AssertionError(errorMessage.invoke());
        }
        if (filteredSuperAndEqualTypes.size() < 2) {
            return CollectionsKt___CollectionsKt.single((Iterable<? extends SimpleType>)filteredSuperAndEqualTypes);
        }
        final IntersectionTypeConstructor constructor = new IntersectionTypeConstructor(inputTypes);
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(Annotations.Companion.getEMPTY(), constructor, CollectionsKt__CollectionsKt.emptyList(), false, constructor.createScopeForKotlinType());
    }
    
    private final Collection<SimpleType> filterTypes(final Collection<? extends SimpleType> inputTypes, final Function2<? super SimpleType, ? super SimpleType, Boolean> predicate) {
        final ArrayList filteredTypes = new ArrayList((Collection<? extends E>)inputTypes);
        final Iterator iterator2 = filteredTypes.iterator();
        Intrinsics.checkExpressionValueIsNotNull(iterator2, "filteredTypes.iterator()");
        final Iterator iterator = iterator2;
        while (iterator.hasNext()) {
            final SimpleType upper = iterator.next();
            final Iterable $this$any$iv = filteredTypes;
            final int $i$f$any = 0;
            boolean b = false;
            Label_0169: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final SimpleType lower = (SimpleType)element$iv;
                        final int n = 0;
                        boolean b2 = false;
                        Label_0161: {
                            if (lower != upper) {
                                final SimpleType value = lower;
                                Intrinsics.checkExpressionValueIsNotNull(value, "lower");
                                final SimpleType value2 = upper;
                                Intrinsics.checkExpressionValueIsNotNull(value2, "upper");
                                if (predicate.invoke(value, value2)) {
                                    b2 = true;
                                    break Label_0161;
                                }
                            }
                            b2 = false;
                        }
                        if (b2) {
                            b = true;
                            break Label_0169;
                        }
                    }
                    b = false;
                }
            }
            final boolean shouldFilter = b;
            if (shouldFilter) {
                iterator.remove();
            }
        }
        return filteredTypes;
    }
    
    private final boolean isStrictSupertype(final KotlinType subtype, final KotlinType supertype) {
        final NewKotlinTypeChecker $this$with = NewKotlinTypeChecker.INSTANCE;
        final int n = 0;
        return $this$with.isSubtypeOf(subtype, supertype) && !$this$with.isSubtypeOf(supertype, subtype);
    }
    
    private TypeIntersector() {
    }
    
    static {
        INSTANCE = new TypeIntersector();
    }
    
    private enum ResultNullability
    {
        START, 
        ACCEPT_NULL, 
        UNKNOWN, 
        NOT_NULL;
        
        @NotNull
        public abstract ResultNullability combine(@NotNull final UnwrappedType p0);
        
        @NotNull
        protected final ResultNullability getResultNullability(@NotNull final UnwrappedType $this$resultNullability) {
            Intrinsics.checkParameterIsNotNull($this$resultNullability, "$this$resultNullability");
            return $this$resultNullability.isMarkedNullable() ? ResultNullability.ACCEPT_NULL : (NullabilityChecker.INSTANCE.isSubtypeOfAny($this$resultNullability) ? ResultNullability.NOT_NULL : ResultNullability.UNKNOWN);
        }
        
        static final class START extends ResultNullability
        {
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkParameterIsNotNull(nextType, "nextType");
                return this.getResultNullability(nextType);
            }
            
            START(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
                super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
            }
        }
        
        static final class ACCEPT_NULL extends ResultNullability
        {
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkParameterIsNotNull(nextType, "nextType");
                return this.getResultNullability(nextType);
            }
            
            ACCEPT_NULL(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
                super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
            }
        }
        
        static final class UNKNOWN extends ResultNullability
        {
            @NotNull
            @Override
            public ResultNullability combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkParameterIsNotNull(nextType, "nextType");
                final ResultNullability it = this.getResultNullability(nextType);
                final int n = 0;
                return (it == ResultNullability.ACCEPT_NULL) ? this : it;
            }
            
            UNKNOWN(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
                super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
            }
        }
        
        static final class NOT_NULL extends ResultNullability
        {
            @NotNull
            @Override
            public NOT_NULL combine(@NotNull final UnwrappedType nextType) {
                Intrinsics.checkParameterIsNotNull(nextType, "nextType");
                return this;
            }
            
            NOT_NULL(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
                super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
            }
        }
    }
}
