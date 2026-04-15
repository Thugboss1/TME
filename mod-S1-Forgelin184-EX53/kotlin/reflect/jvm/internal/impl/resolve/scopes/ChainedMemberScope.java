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
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class ChainedMemberScope implements MemberScope
{
    @NotNull
    private final String debugName;
    private final List<MemberScope> scopes;
    public static final Companion Companion;
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        final List scopes$iv = this.scopes;
        final int $i$f$getFirstClassifierDiscriminateHeaders = 0;
        ClassifierDescriptor result$iv = null;
        for (final Object scope$iv : scopes$iv) {
            final MemberScope it = (MemberScope)scope$iv;
            final int n = 0;
            final ClassifierDescriptor newResult$iv = it.getContributedClassifier(name, location);
            if (newResult$iv != null) {
                if (!(newResult$iv instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters)newResult$iv).isExpect()) {
                    return newResult$iv;
                }
                if (result$iv != null) {
                    continue;
                }
                result$iv = newResult$iv;
            }
        }
        return result$iv;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:Ljava/util/List;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: invokeinterface java/util/List.isEmpty:()Z
        //    26: ifeq            38
        //    29: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    32: checkcast       Ljava/util/Collection;
        //    35: goto            124
        //    38: aconst_null    
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          result$iv
        //    44: aload_3         /* scopes$iv */
        //    45: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    50: astore          6
        //    52: aload           6
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            108
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          scope$iv
        //    71: aload           result$iv
        //    73: aload           scope$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    78: astore          8
        //    80: astore          10
        //    82: iconst_0       
        //    83: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedVariables$1
        //    85: aload           it
        //    87: aload_1         /* name */
        //    88: aload_2         /* location */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    94: astore          11
        //    96: aload           10
        //    98: aload           11
        //   100: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   103: astore          result$iv
        //   105: goto            52
        //   108: aload           result$iv
        //   110: dup            
        //   111: ifnull          117
        //   114: goto            124
        //   117: pop            
        //   118: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   121: checkcast       Ljava/util/Collection;
        //   124: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 05 FF 00 26 00 04 00 07 00 2A 07 00 2C 07 00 24 00 00 FF 00 0D 00 07 00 07 00 2A 07 00 2C 00 00 07 00 59 07 00 2E 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 59 00 00 FF 00 08 00 00 00 01 07 00 59 46 07 00 59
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
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:Ljava/util/List;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: invokeinterface java/util/List.isEmpty:()Z
        //    26: ifeq            38
        //    29: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    32: checkcast       Ljava/util/Collection;
        //    35: goto            124
        //    38: aconst_null    
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          result$iv
        //    44: aload_3         /* scopes$iv */
        //    45: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    50: astore          6
        //    52: aload           6
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            108
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          scope$iv
        //    71: aload           result$iv
        //    73: aload           scope$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    78: astore          8
        //    80: astore          10
        //    82: iconst_0       
        //    83: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedFunctions$1
        //    85: aload           it
        //    87: aload_1         /* name */
        //    88: aload_2         /* location */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    94: astore          11
        //    96: aload           10
        //    98: aload           11
        //   100: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   103: astore          result$iv
        //   105: goto            52
        //   108: aload           result$iv
        //   110: dup            
        //   111: ifnull          117
        //   114: goto            124
        //   117: pop            
        //   118: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   121: checkcast       Ljava/util/Collection;
        //   124: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 05 FF 00 26 00 04 00 07 00 2A 07 00 2C 07 00 24 00 00 FF 00 0D 00 07 00 07 00 2A 07 00 2C 00 00 07 00 59 07 00 2E 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 59 00 00 FF 00 08 00 00 00 01 07 00 59 46 07 00 59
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
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameFilter */
        //     7: ldc             "nameFilter"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:Ljava/util/List;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: invokeinterface java/util/List.isEmpty:()Z
        //    26: ifeq            38
        //    29: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    32: checkcast       Ljava/util/Collection;
        //    35: goto            124
        //    38: aconst_null    
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          result$iv
        //    44: aload_3         /* scopes$iv */
        //    45: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    50: astore          6
        //    52: aload           6
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            108
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          scope$iv
        //    71: aload           result$iv
        //    73: aload           scope$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    78: astore          8
        //    80: astore          10
        //    82: iconst_0       
        //    83: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedDescriptors$1
        //    85: aload           it
        //    87: aload_1         /* kindFilter */
        //    88: aload_2         /* nameFilter */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    94: astore          11
        //    96: aload           10
        //    98: aload           11
        //   100: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   103: astore          result$iv
        //   105: goto            52
        //   108: aload           result$iv
        //   110: dup            
        //   111: ifnull          117
        //   114: goto            124
        //   117: pop            
        //   118: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   121: checkcast       Ljava/util/Collection;
        //   124: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 05 FF 00 26 00 04 00 07 00 70 07 00 72 07 00 24 00 00 FF 00 0D 00 07 00 07 00 70 07 00 72 00 00 07 00 59 07 00 2E 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 59 00 00 FF 00 08 00 00 00 01 07 00 59 46 07 00 59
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
    public Set<Name> getFunctionNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: iconst_0       
        //     9: istore_2       
        //    10: new             Ljava/util/LinkedHashSet;
        //    13: dup            
        //    14: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    17: checkcast       Ljava/util/Set;
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore_2        /* destination$iv */
        //    24: iconst_0       
        //    25: istore_3        /* $i$f$flatMapTo */
        //    26: aload_1         /* $this$flatMapTo$iv */
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          4
        //    34: aload           4
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            85
        //    44: aload           4
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv
        //    53: aload           element$iv
        //    55: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    58: astore          it
        //    60: iconst_0       
        //    61: istore          $i$a$-flatMapTo-ChainedMemberScope$getFunctionNames$1
        //    63: aload           it
        //    65: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
        //    70: checkcast       Ljava/lang/Iterable;
        //    73: astore          list$iv
        //    75: aload_2         /* destination$iv */
        //    76: aload           list$iv
        //    78: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    81: pop            
        //    82: goto            34
        //    85: aload_2         /* destination$iv */
        //    86: checkcast       Ljava/util/Set;
        //    89: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 22 00 05 00 00 07 00 59 00 07 00 2E 00 00 F9 00 32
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
        //     1: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: iconst_0       
        //     9: istore_2       
        //    10: new             Ljava/util/LinkedHashSet;
        //    13: dup            
        //    14: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    17: checkcast       Ljava/util/Set;
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore_2        /* destination$iv */
        //    24: iconst_0       
        //    25: istore_3        /* $i$f$flatMapTo */
        //    26: aload_1         /* $this$flatMapTo$iv */
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          4
        //    34: aload           4
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            85
        //    44: aload           4
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv
        //    53: aload           element$iv
        //    55: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    58: astore          it
        //    60: iconst_0       
        //    61: istore          $i$a$-flatMapTo-ChainedMemberScope$getVariableNames$1
        //    63: aload           it
        //    65: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getVariableNames:()Ljava/util/Set;
        //    70: checkcast       Ljava/lang/Iterable;
        //    73: astore          list$iv
        //    75: aload_2         /* destination$iv */
        //    76: aload           list$iv
        //    78: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    81: pop            
        //    82: goto            34
        //    85: aload_2         /* destination$iv */
        //    86: checkcast       Ljava/util/Set;
        //    89: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 22 00 05 00 00 07 00 59 00 07 00 2E 00 00 F9 00 32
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
    public String toString() {
        return this.debugName;
    }
    
    public ChainedMemberScope(@NotNull final String debugName, @NotNull final List<? extends MemberScope> scopes) {
        Intrinsics.checkParameterIsNotNull(debugName, "debugName");
        Intrinsics.checkParameterIsNotNull(scopes, "scopes");
        this.debugName = debugName;
        this.scopes = (List<MemberScope>)scopes;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        @NotNull
        public final MemberScope create(@NotNull final String debugName, @NotNull final List<? extends MemberScope> scopes) {
            Intrinsics.checkParameterIsNotNull(debugName, "debugName");
            Intrinsics.checkParameterIsNotNull(scopes, "scopes");
            return switch (scopes.size()) {
                case 0 -> Empty.INSTANCE;
                case 1 -> CollectionsKt___CollectionsKt.single(scopes);
                default -> new ChainedMemberScope(debugName, scopes);
            };
        }
        
        private Companion() {
        }
    }
}
