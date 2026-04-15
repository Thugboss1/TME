// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

final class SignatureEnhancementBuilder
{
    private final Map<String, PredefinedFunctionEnhancementInfo> signatures;
    
    @NotNull
    public final Map<String, PredefinedFunctionEnhancementInfo> build() {
        return this.signatures;
    }
    
    public SignatureEnhancementBuilder() {
        this.signatures = new LinkedHashMap<String, PredefinedFunctionEnhancementInfo>();
    }
    
    public static final /* synthetic */ Map access$getSignatures$p(final SignatureEnhancementBuilder $this) {
        return $this.signatures;
    }
    
    public final class ClassEnhancementBuilder
    {
        @NotNull
        private final String className;
        
        public final void function(@NotNull final String name, @NotNull final Function1<? super FunctionEnhancementBuilder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(block, "block");
            final Map access$getSignatures$p = SignatureEnhancementBuilder.access$getSignatures$p(SignatureEnhancementBuilder.this);
            final FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(name);
            block.invoke(functionEnhancementBuilder);
            final Pair<String, PredefinedFunctionEnhancementInfo> build = functionEnhancementBuilder.build();
            access$getSignatures$p.put(build.getFirst(), build.getSecond());
        }
        
        @NotNull
        public final String getClassName() {
            return this.className;
        }
        
        public ClassEnhancementBuilder(final String className) {
            Intrinsics.checkParameterIsNotNull(className, "className");
            this.className = className;
        }
        
        public final class FunctionEnhancementBuilder
        {
            private final List<Pair<String, TypeEnhancementInfo>> parameters;
            private Pair<String, TypeEnhancementInfo> returnType;
            @NotNull
            private final String functionName;
            
            public final void parameter(@NotNull final String type, @NotNull final JavaTypeQualifiers... qualifiers) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "type"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_2         /* qualifiers */
                //     7: ldc             "qualifiers"
                //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    12: aload_0         /* this */
                //    13: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //    16: checkcast       Ljava/util/Collection;
                //    19: astore_3       
                //    20: aload_1         /* type */
                //    21: aload_2         /* qualifiers */
                //    22: astore          4
                //    24: astore          14
                //    26: iconst_0       
                //    27: istore          5
                //    29: aload           4
                //    31: arraylength    
                //    32: ifne            39
                //    35: iconst_1       
                //    36: goto            40
                //    39: iconst_0       
                //    40: istore          15
                //    42: aload           14
                //    44: iload           15
                //    46: ifeq            53
                //    49: aconst_null    
                //    50: goto            217
                //    53: aload_2         /* qualifiers */
                //    54: invokestatic    kotlin/collections/ArraysKt.withIndex:([Ljava/lang/Object;)Ljava/lang/Iterable;
                //    57: astore          4
                //    59: astore          14
                //    61: iconst_0       
                //    62: istore          $i$f$associateBy
                //    64: aload           $this$associateBy$iv
                //    66: bipush          10
                //    68: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    71: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
                //    74: bipush          16
                //    76: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
                //    79: istore          capacity$iv
                //    81: aload           $this$associateBy$iv
                //    83: astore          7
                //    85: new             Ljava/util/LinkedHashMap;
                //    88: dup            
                //    89: iload           capacity$iv
                //    91: invokespecial   java/util/LinkedHashMap.<init>:(I)V
                //    94: checkcast       Ljava/util/Map;
                //    97: astore          destination$iv$iv
                //    99: iconst_0       
                //   100: istore          $i$f$associateByTo
                //   102: aload           $this$associateByTo$iv$iv
                //   104: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   109: astore          10
                //   111: aload           10
                //   113: invokeinterface java/util/Iterator.hasNext:()Z
                //   118: ifeq            197
                //   121: aload           10
                //   123: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   128: astore          element$iv$iv
                //   130: aload           destination$iv$iv
                //   132: aload           element$iv$iv
                //   134: checkcast       Lkotlin/collections/IndexedValue;
                //   137: astore          12
                //   139: astore          17
                //   141: iconst_0       
                //   142: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$parameter$1
                //   144: aload           it
                //   146: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
                //   149: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
                //   152: astore          18
                //   154: aload           17
                //   156: aload           18
                //   158: aload           element$iv$iv
                //   160: checkcast       Lkotlin/collections/IndexedValue;
                //   163: astore          12
                //   165: astore          18
                //   167: astore          17
                //   169: iconst_0       
                //   170: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$parameter$2
                //   172: aload           it
                //   174: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
                //   177: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
                //   180: astore          19
                //   182: aload           17
                //   184: aload           18
                //   186: aload           19
                //   188: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                //   193: pop            
                //   194: goto            111
                //   197: aload           destination$iv$iv
                //   199: nop            
                //   200: astore          17
                //   202: aload           14
                //   204: aload           17
                //   206: astore          20
                //   208: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   211: dup            
                //   212: aload           20
                //   214: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.<init>:(Ljava/util/Map;)V
                //   217: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   220: astore          4
                //   222: iconst_0       
                //   223: istore          5
                //   225: aload_3        
                //   226: aload           4
                //   228: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   233: pop            
                //   234: return         
                //    StackMapTable: 00 06 FF 00 27 00 0F 00 00 07 00 28 07 00 26 00 00 00 00 00 00 00 00 00 00 07 00 2A 00 00 40 01 FF 00 0C 00 04 00 00 07 00 28 07 00 26 00 01 07 00 2A FF 00 39 00 0F 00 00 00 07 00 26 00 00 00 00 07 00 4A 00 07 00 52 00 00 00 07 00 2A 00 00 FF 00 55 00 0F 00 00 00 07 00 26 00 00 00 00 07 00 4A 00 00 00 00 00 07 00 2A 00 00 FF 00 13 00 04 00 00 00 07 00 26 00 02 07 00 2A 07 00 71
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
            
            public final void returns(@NotNull final String type, @NotNull final JavaTypeQualifiers... qualifiers) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "type"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_2         /* qualifiers */
                //     7: ldc             "qualifiers"
                //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    12: aload_0         /* this */
                //    13: aload_1         /* type */
                //    14: aload_2         /* qualifiers */
                //    15: invokestatic    kotlin/collections/ArraysKt.withIndex:([Ljava/lang/Object;)Ljava/lang/Iterable;
                //    18: astore_3       
                //    19: astore          14
                //    21: astore          13
                //    23: iconst_0       
                //    24: istore          $i$f$associateBy
                //    26: aload_3         /* $this$associateBy$iv */
                //    27: bipush          10
                //    29: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    32: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
                //    35: bipush          16
                //    37: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
                //    40: istore          capacity$iv
                //    42: aload_3         /* $this$associateBy$iv */
                //    43: astore          6
                //    45: new             Ljava/util/LinkedHashMap;
                //    48: dup            
                //    49: iload           capacity$iv
                //    51: invokespecial   java/util/LinkedHashMap.<init>:(I)V
                //    54: checkcast       Ljava/util/Map;
                //    57: astore          destination$iv$iv
                //    59: iconst_0       
                //    60: istore          $i$f$associateByTo
                //    62: aload           $this$associateByTo$iv$iv
                //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    69: astore          9
                //    71: aload           9
                //    73: invokeinterface java/util/Iterator.hasNext:()Z
                //    78: ifeq            157
                //    81: aload           9
                //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //    88: astore          element$iv$iv
                //    90: aload           destination$iv$iv
                //    92: aload           element$iv$iv
                //    94: checkcast       Lkotlin/collections/IndexedValue;
                //    97: astore          11
                //    99: astore          17
                //   101: iconst_0       
                //   102: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$returns$1
                //   104: aload           it
                //   106: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
                //   109: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
                //   112: astore          18
                //   114: aload           17
                //   116: aload           18
                //   118: aload           element$iv$iv
                //   120: checkcast       Lkotlin/collections/IndexedValue;
                //   123: astore          11
                //   125: astore          18
                //   127: astore          17
                //   129: iconst_0       
                //   130: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$returns$2
                //   132: aload           it
                //   134: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
                //   137: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
                //   140: astore          19
                //   142: aload           17
                //   144: aload           18
                //   146: aload           19
                //   148: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                //   153: pop            
                //   154: goto            71
                //   157: aload           destination$iv$iv
                //   159: nop            
                //   160: astore          17
                //   162: aload           13
                //   164: aload           14
                //   166: aload           17
                //   168: astore          20
                //   170: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   173: dup            
                //   174: aload           20
                //   176: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.<init>:(Ljava/util/Map;)V
                //   179: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   182: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   185: return         
                //    StackMapTable: 00 02 FF 00 47 00 0F 00 00 00 00 00 00 00 07 00 4A 00 07 00 52 00 00 00 07 00 02 07 00 2A 00 00 FF 00 55 00 0F 00 00 00 00 00 00 00 07 00 4A 00 00 00 00 00 07 00 02 07 00 2A 00 00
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
            
            public final void returns(@NotNull final JvmPrimitiveType type) {
                Intrinsics.checkParameterIsNotNull(type, "type");
                this.returnType = TuplesKt.to(type.getDesc(), (TypeEnhancementInfo)null);
            }
            
            @NotNull
            public final Pair<String, PredefinedFunctionEnhancementInfo> build() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     3: astore_1       
                //     4: iconst_0       
                //     5: istore_2       
                //     6: iconst_0       
                //     7: istore_3       
                //     8: aload_1        
                //     9: astore          $this$with
                //    11: iconst_0       
                //    12: istore          $i$a$-with-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1
                //    14: aload           $this$with
                //    16: aload_0         /* this */
                //    17: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
                //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.getClassName:()Ljava/lang/String;
                //    23: aload           $this$with
                //    25: aload_0         /* this */
                //    26: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.functionName:Ljava/lang/String;
                //    29: aload_0         /* this */
                //    30: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //    33: checkcast       Ljava/lang/Iterable;
                //    36: astore          6
                //    38: astore          7
                //    40: astore          8
                //    42: astore          9
                //    44: astore          10
                //    46: iconst_0       
                //    47: istore          $i$f$map
                //    49: aload           $this$map$iv
                //    51: astore          12
                //    53: new             Ljava/util/ArrayList;
                //    56: dup            
                //    57: aload           $this$map$iv
                //    59: bipush          10
                //    61: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    64: invokespecial   java/util/ArrayList.<init>:(I)V
                //    67: checkcast       Ljava/util/Collection;
                //    70: astore          destination$iv$iv
                //    72: iconst_0       
                //    73: istore          $i$f$mapTo
                //    75: aload           $this$mapTo$iv$iv
                //    77: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    82: astore          15
                //    84: aload           15
                //    86: invokeinterface java/util/Iterator.hasNext:()Z
                //    91: ifeq            140
                //    94: aload           15
                //    96: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   101: astore          item$iv$iv
                //   103: aload           destination$iv$iv
                //   105: aload           item$iv$iv
                //   107: checkcast       Lkotlin/Pair;
                //   110: astore          17
                //   112: astore          18
                //   114: iconst_0       
                //   115: istore          $i$a$-map-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1$1
                //   117: aload           it
                //   119: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
                //   122: checkcast       Ljava/lang/String;
                //   125: astore          20
                //   127: aload           18
                //   129: aload           20
                //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   136: pop            
                //   137: goto            84
                //   140: aload           destination$iv$iv
                //   142: checkcast       Ljava/util/List;
                //   145: astore          18
                //   147: aload           10
                //   149: aload           9
                //   151: aload           8
                //   153: aload           7
                //   155: aload           18
                //   157: aload_0         /* this */
                //   158: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   161: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
                //   164: checkcast       Ljava/lang/String;
                //   167: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.jvmDescriptor:(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
                //   170: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.signature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                //   173: aload_0         /* this */
                //   174: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   177: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
                //   180: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   183: aload_0         /* this */
                //   184: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //   187: checkcast       Ljava/lang/Iterable;
                //   190: astore          6
                //   192: astore          7
                //   194: astore          10
                //   196: iconst_0       
                //   197: istore          $i$f$map
                //   199: aload           $this$map$iv
                //   201: astore          12
                //   203: new             Ljava/util/ArrayList;
                //   206: dup            
                //   207: aload           $this$map$iv
                //   209: bipush          10
                //   211: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //   214: invokespecial   java/util/ArrayList.<init>:(I)V
                //   217: checkcast       Ljava/util/Collection;
                //   220: astore          destination$iv$iv
                //   222: iconst_0       
                //   223: istore          $i$f$mapTo
                //   225: aload           $this$mapTo$iv$iv
                //   227: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   232: astore          15
                //   234: aload           15
                //   236: invokeinterface java/util/Iterator.hasNext:()Z
                //   241: ifeq            290
                //   244: aload           15
                //   246: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   251: astore          item$iv$iv
                //   253: aload           destination$iv$iv
                //   255: aload           item$iv$iv
                //   257: checkcast       Lkotlin/Pair;
                //   260: astore          17
                //   262: astore          18
                //   264: iconst_0       
                //   265: istore          $i$a$-map-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1$2
                //   267: aload           it
                //   269: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
                //   272: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   275: astore          20
                //   277: aload           18
                //   279: aload           20
                //   281: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   286: pop            
                //   287: goto            234
                //   290: aload           destination$iv$iv
                //   292: checkcast       Ljava/util/List;
                //   295: astore          18
                //   297: aload           10
                //   299: aload           7
                //   301: aload           18
                //   303: astore          21
                //   305: astore          22
                //   307: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
                //   310: dup            
                //   311: aload           22
                //   313: aload           21
                //   315: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Ljava/util/List;)V
                //   318: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   321: nop            
                //   322: nop            
                //   323: areturn        
                //    Signature:
                //  ()Lkotlin/Pair<Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;>;
                //    StackMapTable: 00 04 FF 00 54 00 10 07 00 02 00 00 00 00 00 00 07 00 2A 07 00 A0 07 00 2A 07 00 A0 00 00 07 00 26 00 07 00 52 00 00 F9 00 37 FF 00 5D 00 10 00 00 00 00 00 00 00 07 00 71 00 00 07 00 2A 00 00 07 00 26 00 07 00 52 00 00 F9 00 37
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
            
            public FunctionEnhancementBuilder(final String functionName) {
                Intrinsics.checkParameterIsNotNull(functionName, "functionName");
                this.functionName = functionName;
                this.parameters = new ArrayList<Pair<String, TypeEnhancementInfo>>();
                this.returnType = TuplesKt.to("V", (TypeEnhancementInfo)null);
            }
        }
    }
}
