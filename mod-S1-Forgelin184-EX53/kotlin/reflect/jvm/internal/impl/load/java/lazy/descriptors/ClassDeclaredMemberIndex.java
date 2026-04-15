// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import org.jetbrains.annotations.Nullable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.jvm.functions.Function1;

public class ClassDeclaredMemberIndex implements DeclaredMemberIndex
{
    private final Function1<JavaMethod, Boolean> methodFilter;
    private final Map<Name, List<JavaMethod>> methods;
    private final Map<Name, JavaField> fields;
    @NotNull
    private final JavaClass jClass;
    private final Function1<JavaMember, Boolean> memberFilter;
    
    @NotNull
    @Override
    public Collection<JavaMethod> findMethodsByName(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        final List list = this.methods.get(name);
        return (list != null) ? list : ((Collection)CollectionsKt__CollectionsKt.emptyList());
    }
    
    @NotNull
    @Override
    public Set<Name> getMethodNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getMethods:()Ljava/util/Collection;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    15: aload_0         /* this */
        //    16: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lkotlin/jvm/functions/Function1;
        //    19: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    22: astore_1       
        //    23: iconst_0       
        //    24: istore_2       
        //    25: new             Ljava/util/LinkedHashSet;
        //    28: dup            
        //    29: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    32: checkcast       Ljava/util/Set;
        //    35: checkcast       Ljava/util/Collection;
        //    38: astore_2        /* destination$iv */
        //    39: iconst_0       
        //    40: istore_3        /* $i$f$mapTo */
        //    41: aload_1         /* $this$mapTo$iv */
        //    42: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    47: astore          4
        //    49: aload           4
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            103
        //    59: aload           4
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          item$iv
        //    68: aload_2         /* destination$iv */
        //    69: aload           item$iv
        //    71: astore          6
        //    73: astore          8
        //    75: iconst_0       
        //    76: istore          $i$a$-unknown-Object
        //    78: aload           receiver
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    88: astore          9
        //    90: aload           8
        //    92: aload           9
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            49
        //   103: aload_2         /* destination$iv */
        //   104: checkcast       Ljava/util/Set;
        //   107: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 31 00 05 00 00 07 00 2C 00 07 00 5D 00 00 F9 00 35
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
    
    @Nullable
    @Override
    public JavaField findFieldByName(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.fields.get(name);
    }
    
    @NotNull
    @Override
    public Set<Name> getFieldNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getFields:()Ljava/util/Collection;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    15: aload_0         /* this */
        //    16: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lkotlin/jvm/functions/Function1;
        //    19: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    22: astore_1       
        //    23: iconst_0       
        //    24: istore_2       
        //    25: new             Ljava/util/LinkedHashSet;
        //    28: dup            
        //    29: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    32: checkcast       Ljava/util/Set;
        //    35: checkcast       Ljava/util/Collection;
        //    38: astore_2        /* destination$iv */
        //    39: iconst_0       
        //    40: istore_3        /* $i$f$mapTo */
        //    41: aload_1         /* $this$mapTo$iv */
        //    42: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    47: astore          4
        //    49: aload           4
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            103
        //    59: aload           4
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          item$iv
        //    68: aload_2         /* destination$iv */
        //    69: aload           item$iv
        //    71: astore          6
        //    73: astore          8
        //    75: iconst_0       
        //    76: istore          $i$a$-unknown-Object
        //    78: aload           receiver
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    88: astore          9
        //    90: aload           8
        //    92: aload           9
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            49
        //   103: aload_2         /* destination$iv */
        //   104: checkcast       Ljava/util/Set;
        //   107: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 31 00 05 00 00 07 00 2C 00 07 00 5D 00 00 F9 00 35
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
    
    public ClassDeclaredMemberIndex(@NotNull final JavaClass jClass, @NotNull final Function1<? super JavaMember, Boolean> memberFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "jClass"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* memberFilter */
        //     7: ldc             "memberFilter"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_1         /* jClass */
        //    18: putfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    21: aload_0         /* this */
        //    22: aload_2         /* memberFilter */
        //    23: putfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lkotlin/jvm/functions/Function1;
        //    26: aload_0         /* this */
        //    27: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex$methodFilter$1;
        //    30: dup            
        //    31: aload_0         /* this */
        //    32: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex$methodFilter$1.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex;)V
        //    35: checkcast       Lkotlin/jvm/functions/Function1;
        //    38: putfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lkotlin/jvm/functions/Function1;
        //    41: aload_0         /* this */
        //    42: aload_0         /* this */
        //    43: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    46: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getMethods:()Ljava/util/Collection;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    57: aload_0         /* this */
        //    58: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lkotlin/jvm/functions/Function1;
        //    61: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    64: astore_3       
        //    65: astore          17
        //    67: iconst_0       
        //    68: istore          $i$f$groupBy
        //    70: aload_3         /* $this$groupBy$iv */
        //    71: astore          5
        //    73: new             Ljava/util/LinkedHashMap;
        //    76: dup            
        //    77: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    80: checkcast       Ljava/util/Map;
        //    83: astore          destination$iv$iv
        //    85: iconst_0       
        //    86: istore          $i$f$groupByTo
        //    88: aload           $this$groupByTo$iv$iv
        //    90: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    95: astore          8
        //    97: aload           8
        //    99: invokeinterface java/util/Iterator.hasNext:()Z
        //   104: ifeq            208
        //   107: aload           8
        //   109: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   114: astore          element$iv$iv
        //   116: aload           element$iv$iv
        //   118: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //   121: astore          m
        //   123: iconst_0       
        //   124: istore          $i$a$-groupBy-ClassDeclaredMemberIndex$methods$1
        //   126: aload           m
        //   128: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   133: astore          key$iv$iv
        //   135: aload           destination$iv$iv
        //   137: astore          $this$getOrPut$iv$iv$iv
        //   139: iconst_0       
        //   140: istore          $i$f$getOrPut
        //   142: aload           $this$getOrPut$iv$iv$iv
        //   144: aload           key$iv$iv
        //   146: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   151: astore          value$iv$iv$iv
        //   153: aload           value$iv$iv$iv
        //   155: ifnonnull       187
        //   158: iconst_0       
        //   159: istore          $i$a$-getOrPut-SequencesKt___SequencesKt$groupByTo$list$1$iv$iv
        //   161: new             Ljava/util/ArrayList;
        //   164: dup            
        //   165: invokespecial   java/util/ArrayList.<init>:()V
        //   168: astore          answer$iv$iv$iv
        //   170: aload           $this$getOrPut$iv$iv$iv
        //   172: aload           key$iv$iv
        //   174: aload           answer$iv$iv$iv
        //   176: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   181: pop            
        //   182: aload           answer$iv$iv$iv
        //   184: goto            189
        //   187: aload           value$iv$iv$iv
        //   189: nop            
        //   190: checkcast       Ljava/util/List;
        //   193: astore          list$iv$iv
        //   195: aload           list$iv$iv
        //   197: aload           element$iv$iv
        //   199: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   204: pop            
        //   205: goto            97
        //   208: aload           destination$iv$iv
        //   210: nop            
        //   211: astore          18
        //   213: aload           17
        //   215: aload           18
        //   217: putfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methods:Ljava/util/Map;
        //   220: aload_0         /* this */
        //   221: aload_0         /* this */
        //   222: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   225: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getFields:()Ljava/util/Collection;
        //   230: checkcast       Ljava/lang/Iterable;
        //   233: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   236: aload_0         /* this */
        //   237: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lkotlin/jvm/functions/Function1;
        //   240: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   243: astore_3       
        //   244: astore          17
        //   246: iconst_0       
        //   247: istore          $i$f$associateBy
        //   249: aload_3         /* $this$associateBy$iv */
        //   250: astore          5
        //   252: new             Ljava/util/LinkedHashMap;
        //   255: dup            
        //   256: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   259: checkcast       Ljava/util/Map;
        //   262: astore          destination$iv$iv
        //   264: iconst_0       
        //   265: istore          $i$f$associateByTo
        //   267: aload           $this$associateByTo$iv$iv
        //   269: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   274: astore          8
        //   276: aload           8
        //   278: invokeinterface java/util/Iterator.hasNext:()Z
        //   283: ifeq            333
        //   286: aload           8
        //   288: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   293: astore          element$iv$iv
        //   295: aload           destination$iv$iv
        //   297: aload           element$iv$iv
        //   299: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //   302: astore          10
        //   304: astore          18
        //   306: iconst_0       
        //   307: istore          $i$a$-associateBy-ClassDeclaredMemberIndex$fields$1
        //   309: aload           m
        //   311: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   316: astore          19
        //   318: aload           18
        //   320: aload           19
        //   322: aload           element$iv$iv
        //   324: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   329: pop            
        //   330: goto            276
        //   333: aload           destination$iv$iv
        //   335: nop            
        //   336: astore          18
        //   338: aload           17
        //   340: aload           18
        //   342: putfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.fields:Ljava/util/Map;
        //   345: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMember;Ljava/lang/Boolean;>;)V
        //    StackMapTable: 00 06 FF 00 61 00 12 07 00 02 00 00 00 00 00 07 00 24 00 07 00 5D 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 59 00 12 07 00 02 00 00 00 00 00 07 00 24 00 07 00 5D 07 00 04 00 00 00 00 00 07 00 04 00 07 00 02 00 00 FF 00 01 00 12 07 00 02 00 00 00 00 00 07 00 24 00 07 00 5D 07 00 04 00 00 00 00 00 00 00 07 00 02 00 01 07 00 04 FF 00 12 00 12 07 00 02 00 00 00 00 00 07 00 24 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 43 00 12 00 00 00 00 00 00 07 00 24 00 07 00 5D 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 38 00 12 00 00 00 00 00 00 07 00 24 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
