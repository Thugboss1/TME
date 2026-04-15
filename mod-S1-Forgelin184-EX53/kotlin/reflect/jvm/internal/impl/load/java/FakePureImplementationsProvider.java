// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.HashMap;

public final class FakePureImplementationsProvider
{
    private static final HashMap<FqName, FqName> pureImplementations;
    public static final FakePureImplementationsProvider INSTANCE;
    
    @Nullable
    public final FqName getPurelyImplementedInterface(@NotNull final FqName classFqName) {
        Intrinsics.checkParameterIsNotNull(classFqName, "classFqName");
        return FakePureImplementationsProvider.pureImplementations.get(classFqName);
    }
    
    private final void implementedWith(@NotNull final FqName $this$implementedWith, final List<FqName> implementations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_3       
        //     5: getstatic       kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.pureImplementations:Ljava/util/HashMap;
        //     8: checkcast       Ljava/util/Map;
        //    11: astore          destination$iv
        //    13: iconst_0       
        //    14: istore          $i$f$associateWithTo
        //    16: aload_3         /* $this$associateWithTo$iv */
        //    17: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    22: astore          6
        //    24: aload           6
        //    26: invokeinterface java/util/Iterator.hasNext:()Z
        //    31: ifeq            79
        //    34: aload           6
        //    36: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    41: astore          element$iv
        //    43: aload           destination$iv
        //    45: aload           element$iv
        //    47: aload           element$iv
        //    49: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    52: astore          8
        //    54: astore          11
        //    56: astore          10
        //    58: iconst_0       
        //    59: istore          $i$a$-associateWithTo-FakePureImplementationsProvider$implementedWith$1
        //    61: aload_1         /* $this$implementedWith */
        //    62: astore          12
        //    64: aload           10
        //    66: aload           11
        //    68: aload           12
        //    70: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    75: pop            
        //    76: goto            24
        //    79: nop            
        //    80: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/name/FqName;>;)V
        //    StackMapTable: 00 02 FF 00 18 00 07 00 07 00 20 00 00 07 00 28 00 07 00 2E 00 00 FF 00 36 00 00 00 00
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
    
    private final List<FqName> fqNameListOf(final String... names) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$map$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$map */
        //     4: aload_2         /* $this$map$iv */
        //     5: astore          4
        //     7: new             Ljava/util/ArrayList;
        //    10: dup            
        //    11: aload_2         /* $this$map$iv */
        //    12: arraylength    
        //    13: invokespecial   java/util/ArrayList.<init>:(I)V
        //    16: checkcast       Ljava/util/Collection;
        //    19: astore          destination$iv$iv
        //    21: iconst_0       
        //    22: istore          $i$f$mapTo
        //    24: aload           $this$mapTo$iv$iv
        //    26: astore          7
        //    28: aload           7
        //    30: arraylength    
        //    31: istore          8
        //    33: iconst_0       
        //    34: istore          9
        //    36: iload           9
        //    38: iload           8
        //    40: if_icmpge       88
        //    43: aload           7
        //    45: iload           9
        //    47: aaload         
        //    48: astore          item$iv$iv
        //    50: aload           destination$iv$iv
        //    52: aload           item$iv$iv
        //    54: astore          11
        //    56: astore          13
        //    58: iconst_0       
        //    59: istore          $i$a$-unknown-FakePureImplementationsProvider$fqNameListOf$1
        //    61: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    64: dup            
        //    65: aload           p1
        //    67: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    70: astore          14
        //    72: aload           13
        //    74: aload           14
        //    76: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    81: pop            
        //    82: iinc            9, 1
        //    85: goto            36
        //    88: aload           destination$iv$iv
        //    90: checkcast       Ljava/util/List;
        //    93: areturn        
        //    Signature:
        //  ([Ljava/lang/String;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/name/FqName;>;
        //    StackMapTable: 00 02 FF 00 24 00 0A 00 00 00 00 00 07 00 51 00 07 00 53 01 01 00 00 FF 00 33 00 06 00 00 00 00 00 07 00 51 00 00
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
    
    private FakePureImplementationsProvider() {
    }
    
    static {
        final FakePureImplementationsProvider fakePureImplementationsProvider = INSTANCE = new FakePureImplementationsProvider();
        pureImplementations = new HashMap<FqName, FqName>();
        final FakePureImplementationsProvider fakePureImplementationsProvider2 = fakePureImplementationsProvider;
        final FqName mutableList = KotlinBuiltIns.FQ_NAMES.mutableList;
        Intrinsics.checkExpressionValueIsNotNull(mutableList, "FQ_NAMES.mutableList");
        fakePureImplementationsProvider2.implementedWith(mutableList, fakePureImplementationsProvider.fqNameListOf("java.util.ArrayList", "java.util.LinkedList"));
        final FakePureImplementationsProvider fakePureImplementationsProvider3 = fakePureImplementationsProvider;
        final FqName mutableSet = KotlinBuiltIns.FQ_NAMES.mutableSet;
        Intrinsics.checkExpressionValueIsNotNull(mutableSet, "FQ_NAMES.mutableSet");
        fakePureImplementationsProvider3.implementedWith(mutableSet, fakePureImplementationsProvider.fqNameListOf("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        final FakePureImplementationsProvider fakePureImplementationsProvider4 = fakePureImplementationsProvider;
        final FqName mutableMap = KotlinBuiltIns.FQ_NAMES.mutableMap;
        Intrinsics.checkExpressionValueIsNotNull(mutableMap, "FQ_NAMES.mutableMap");
        fakePureImplementationsProvider4.implementedWith(mutableMap, fakePureImplementationsProvider.fqNameListOf("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        fakePureImplementationsProvider.implementedWith(new FqName("java.util.function.Function"), fakePureImplementationsProvider.fqNameListOf("java.util.function.UnaryOperator"));
        fakePureImplementationsProvider.implementedWith(new FqName("java.util.function.BiFunction"), fakePureImplementationsProvider.fqNameListOf("java.util.function.BinaryOperator"));
    }
}
