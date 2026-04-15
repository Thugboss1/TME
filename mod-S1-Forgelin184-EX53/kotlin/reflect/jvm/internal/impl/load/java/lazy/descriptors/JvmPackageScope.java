// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class JvmPackageScope implements MemberScope
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final LazyJavaPackageScope javaScope;
    private final NotNullLazyValue kotlinScopes$delegate;
    private final LazyJavaResolverContext c;
    private final LazyJavaPackageFragment packageFragment;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()Ljava/util/List;")) };
    }
    
    @NotNull
    public final LazyJavaPackageScope getJavaScope$descriptors_jvm() {
        return this.javaScope;
    }
    
    private final List<MemberScope> getKotlinScopes() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<MemberScope>>)this.kotlinScopes$delegate, (Object)this, (KProperty<?>)JvmPackageScope.$$delegatedProperties[0]);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        final ClassDescriptor javaClassifier = this.javaScope.getContributedClassifier(name, location);
        if (javaClassifier != null) {
            return javaClassifier;
        }
        final List scopes$iv = this.getKotlinScopes();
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
        //    13: aload_1         /* name */
        //    14: aload_2         /* location */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.recordLookup:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
        //    18: aload_0         /* this */
        //    19: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    22: astore_3       
        //    23: aload_0         /* this */
        //    24: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()Ljava/util/List;
        //    27: astore          restScopes$iv
        //    29: iconst_0       
        //    30: istore          $i$f$getFromAllScopes
        //    32: aload_3         /* firstScope$iv */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedVariables$1
        //    41: aload           it
        //    43: aload_1         /* name */
        //    44: aload_2         /* location */
        //    45: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    50: astore          result$iv
        //    52: aload           restScopes$iv
        //    54: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    59: astore          6
        //    61: aload           6
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            117
        //    71: aload           6
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          scope$iv
        //    80: aload           result$iv
        //    82: aload           scope$iv
        //    84: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    87: astore          7
        //    89: astore          11
        //    91: iconst_0       
        //    92: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedVariables$1
        //    94: aload           it
        //    96: aload_1         /* name */
        //    97: aload_2         /* location */
        //    98: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   103: astore          12
        //   105: aload           11
        //   107: aload           12
        //   109: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   112: astore          result$iv
        //   114: goto            61
        //   117: aload           result$iv
        //   119: dup            
        //   120: ifnull          126
        //   123: goto            133
        //   126: pop            
        //   127: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   130: checkcast       Ljava/util/Collection;
        //   133: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 FF 00 3D 00 09 00 07 00 60 07 00 62 00 00 00 07 00 64 00 07 00 89 00 00 FF 00 37 00 09 00 00 00 00 00 00 00 00 07 00 89 00 00 FF 00 08 00 00 00 01 07 00 89 46 07 00 89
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
        //    13: aload_1         /* name */
        //    14: aload_2         /* location */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.recordLookup:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
        //    18: aload_0         /* this */
        //    19: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    22: astore_3       
        //    23: aload_0         /* this */
        //    24: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()Ljava/util/List;
        //    27: astore          restScopes$iv
        //    29: iconst_0       
        //    30: istore          $i$f$getFromAllScopes
        //    32: aload_3         /* firstScope$iv */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedFunctions$1
        //    41: aload           it
        //    43: aload_1         /* name */
        //    44: aload_2         /* location */
        //    45: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    50: astore          result$iv
        //    52: aload           restScopes$iv
        //    54: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    59: astore          6
        //    61: aload           6
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            117
        //    71: aload           6
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          scope$iv
        //    80: aload           result$iv
        //    82: aload           scope$iv
        //    84: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    87: astore          7
        //    89: astore          11
        //    91: iconst_0       
        //    92: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedFunctions$1
        //    94: aload           it
        //    96: aload_1         /* name */
        //    97: aload_2         /* location */
        //    98: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   103: astore          12
        //   105: aload           11
        //   107: aload           12
        //   109: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   112: astore          result$iv
        //   114: goto            61
        //   117: aload           result$iv
        //   119: dup            
        //   120: ifnull          126
        //   123: goto            133
        //   126: pop            
        //   127: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   130: checkcast       Ljava/util/Collection;
        //   133: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 04 FF 00 3D 00 09 00 07 00 60 07 00 62 00 00 00 07 00 64 00 07 00 89 00 00 FF 00 37 00 09 00 00 00 00 00 00 00 00 07 00 89 00 00 FF 00 08 00 00 00 01 07 00 89 46 07 00 89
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
        //    13: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    16: astore_3       
        //    17: aload_0         /* this */
        //    18: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()Ljava/util/List;
        //    21: astore          restScopes$iv
        //    23: iconst_0       
        //    24: istore          $i$f$getFromAllScopes
        //    26: aload_3         /* firstScope$iv */
        //    27: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    30: astore          it
        //    32: iconst_0       
        //    33: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedDescriptors$1
        //    35: aload           it
        //    37: aload_1         /* kindFilter */
        //    38: aload_2         /* nameFilter */
        //    39: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    44: astore          result$iv
        //    46: aload           restScopes$iv
        //    48: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            111
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          scope$iv
        //    74: aload           result$iv
        //    76: aload           scope$iv
        //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    81: astore          7
        //    83: astore          11
        //    85: iconst_0       
        //    86: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedDescriptors$1
        //    88: aload           it
        //    90: aload_1         /* kindFilter */
        //    91: aload_2         /* nameFilter */
        //    92: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    97: astore          12
        //    99: aload           11
        //   101: aload           12
        //   103: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   106: astore          result$iv
        //   108: goto            55
        //   111: aload           result$iv
        //   113: dup            
        //   114: ifnull          120
        //   117: goto            127
        //   120: pop            
        //   121: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   124: checkcast       Ljava/util/Collection;
        //   127: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 04 FF 00 37 00 09 00 07 00 A8 07 00 AA 00 00 00 07 00 64 00 07 00 89 00 00 FF 00 37 00 09 00 00 00 00 00 00 00 00 07 00 89 00 00 FF 00 08 00 00 00 01 07 00 89 46 07 00 89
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
        //     1: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()Ljava/util/List;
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
        //    61: istore          $i$a$-flatMapTo-JvmPackageScope$getFunctionNames$1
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
        //    86: astore_1        /* $this$flatMapTo$iv */
        //    87: iconst_0       
        //    88: istore_2       
        //    89: iconst_0       
        //    90: istore_3       
        //    91: aload_1        
        //    92: checkcast       Ljava/util/Set;
        //    95: astore          $this$apply
        //    97: iconst_0       
        //    98: istore          $i$a$-apply-JvmPackageScope$getFunctionNames$2
        //   100: aload           $this$apply
        //   102: aload_0         /* this */
        //   103: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //   106: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.getFunctionNames:()Ljava/util/Set;
        //   109: checkcast       Ljava/util/Collection;
        //   112: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //   117: pop            
        //   118: nop            
        //   119: aload_1        
        //   120: checkcast       Ljava/util/Set;
        //   123: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 22 00 05 07 00 02 00 07 00 89 00 07 00 64 00 00 F9 00 32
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
        //     1: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()Ljava/util/List;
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
        //    61: istore          $i$a$-flatMapTo-JvmPackageScope$getVariableNames$1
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
        //    86: astore_1        /* $this$flatMapTo$iv */
        //    87: iconst_0       
        //    88: istore_2       
        //    89: iconst_0       
        //    90: istore_3       
        //    91: aload_1        
        //    92: checkcast       Ljava/util/Set;
        //    95: astore          $this$apply
        //    97: iconst_0       
        //    98: istore          $i$a$-apply-JvmPackageScope$getVariableNames$2
        //   100: aload           $this$apply
        //   102: aload_0         /* this */
        //   103: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //   106: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.getVariableNames:()Ljava/util/Set;
        //   109: checkcast       Ljava/util/Collection;
        //   112: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //   117: pop            
        //   118: nop            
        //   119: aload_1        
        //   120: checkcast       Ljava/util/Set;
        //   123: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 22 00 05 07 00 02 00 07 00 89 00 07 00 64 00 00 F9 00 32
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
        UtilsKt.record(this.c.getComponents().getLookupTracker(), location, this.packageFragment, name);
    }
    
    public JvmPackageScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaPackage jPackage, @NotNull final LazyJavaPackageFragment packageFragment) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(jPackage, "jPackage");
        Intrinsics.checkParameterIsNotNull(packageFragment, "packageFragment");
        this.c = c;
        this.packageFragment = packageFragment;
        this.javaScope = new LazyJavaPackageScope(this.c, jPackage, this.packageFragment);
        this.kotlinScopes$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new JvmPackageScope$kotlinScopes.JvmPackageScope$kotlinScopes$2(this));
    }
}
