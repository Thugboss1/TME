// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class MemberScopeImpl implements MemberScope
{
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return null;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //     4: invokestatic    kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lkotlin/jvm/functions/Function1;
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScopeImpl.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1        /* $this$filterIsInstance$iv */
        //    14: iconst_0       
        //    15: istore_2        /* $i$f$filterIsInstance */
        //    16: aload_1         /* $this$filterIsInstance$iv */
        //    17: astore_3       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: invokespecial   java/util/ArrayList.<init>:()V
        //    25: checkcast       Ljava/util/Collection;
        //    28: astore          destination$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$filterIsInstanceTo
        //    33: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          6
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            81
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          element$iv$iv
        //    60: aload           element$iv$iv
        //    62: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    65: ifeq            41
        //    68: aload           destination$iv$iv
        //    70: aload           element$iv$iv
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: goto            41
        //    81: aload           destination$iv$iv
        //    83: checkcast       Ljava/util/List;
        //    86: checkcast       Ljava/lang/Iterable;
        //    89: astore_1       
        //    90: iconst_0       
        //    91: istore_2       
        //    92: new             Ljava/util/LinkedHashSet;
        //    95: dup            
        //    96: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    99: checkcast       Ljava/util/Set;
        //   102: checkcast       Ljava/util/Collection;
        //   105: astore_2        /* destination$iv */
        //   106: iconst_0       
        //   107: istore_3        /* $i$f$mapTo */
        //   108: aload_1         /* $this$mapTo$iv */
        //   109: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   114: astore          4
        //   116: aload           4
        //   118: invokeinterface java/util/Iterator.hasNext:()Z
        //   123: ifeq            170
        //   126: aload           4
        //   128: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   133: astore          item$iv
        //   135: aload_2         /* destination$iv */
        //   136: aload           item$iv
        //   138: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   141: astore          6
        //   143: astore          8
        //   145: iconst_0       
        //   146: istore          $i$a$-mapTo-MemberScopeImpl$getFunctionNames$1
        //   148: aload           it
        //   150: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   155: astore          9
        //   157: aload           8
        //   159: aload           9
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            116
        //   170: aload_2         /* destination$iv */
        //   171: checkcast       Ljava/util/Set;
        //   174: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 04 FF 00 29 00 07 00 00 00 00 07 00 23 00 07 00 49 00 00 F9 00 27 FF 00 22 00 05 00 00 07 00 23 00 07 00 49 00 00 F9 00 35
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
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //     4: invokestatic    kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lkotlin/jvm/functions/Function1;
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScopeImpl.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1        /* $this$filterIsInstance$iv */
        //    14: iconst_0       
        //    15: istore_2        /* $i$f$filterIsInstance */
        //    16: aload_1         /* $this$filterIsInstance$iv */
        //    17: astore_3       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: invokespecial   java/util/ArrayList.<init>:()V
        //    25: checkcast       Ljava/util/Collection;
        //    28: astore          destination$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$filterIsInstanceTo
        //    33: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          6
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            81
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          element$iv$iv
        //    60: aload           element$iv$iv
        //    62: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/VariableDescriptor;
        //    65: ifeq            41
        //    68: aload           destination$iv$iv
        //    70: aload           element$iv$iv
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: goto            41
        //    81: aload           destination$iv$iv
        //    83: checkcast       Ljava/util/List;
        //    86: checkcast       Ljava/lang/Iterable;
        //    89: astore_1       
        //    90: iconst_0       
        //    91: istore_2       
        //    92: new             Ljava/util/LinkedHashSet;
        //    95: dup            
        //    96: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    99: checkcast       Ljava/util/Set;
        //   102: checkcast       Ljava/util/Collection;
        //   105: astore_2        /* destination$iv */
        //   106: iconst_0       
        //   107: istore_3        /* $i$f$mapTo */
        //   108: aload_1         /* $this$mapTo$iv */
        //   109: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   114: astore          4
        //   116: aload           4
        //   118: invokeinterface java/util/Iterator.hasNext:()Z
        //   123: ifeq            170
        //   126: aload           4
        //   128: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   133: astore          item$iv
        //   135: aload_2         /* destination$iv */
        //   136: aload           item$iv
        //   138: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/VariableDescriptor;
        //   141: astore          6
        //   143: astore          8
        //   145: iconst_0       
        //   146: istore          $i$a$-mapTo-MemberScopeImpl$getVariableNames$1
        //   148: aload           it
        //   150: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/VariableDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   155: astore          9
        //   157: aload           8
        //   159: aload           9
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            116
        //   170: aload_2         /* destination$iv */
        //   171: checkcast       Ljava/util/Set;
        //   174: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 04 FF 00 29 00 07 00 00 00 00 07 00 23 00 07 00 49 00 00 F9 00 27 FF 00 22 00 05 00 00 07 00 23 00 07 00 49 00 00 F9 00 35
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
    
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        DefaultImpls.recordLookup(this, name, location);
    }
}
