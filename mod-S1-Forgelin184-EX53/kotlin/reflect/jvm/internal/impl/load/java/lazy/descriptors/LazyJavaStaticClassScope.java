// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;

public final class LazyJavaStaticClassScope extends LazyJavaStaticScope
{
    private final JavaClass jClass;
    @NotNull
    private final LazyJavaClassDescriptor ownerDescriptor;
    
    @NotNull
    @Override
    protected ClassDeclaredMemberIndex computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.jClass, (Function1<? super JavaMember, Boolean>)LazyJavaStaticClassScope$computeMemberIndex.LazyJavaStaticClassScope$computeMemberIndex$1.INSTANCE);
    }
    
    @NotNull
    @Override
    protected Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        final Set $this$apply;
        final Set set = $this$apply = CollectionsKt___CollectionsKt.toMutableSet((Iterable<?>)this.getDeclaredMemberIndex().invoke().getMethodNames());
        final int n = 0;
        final Set set2 = $this$apply;
        final LazyJavaStaticClassScope parentJavaStaticClassScope = UtilKt.getParentJavaStaticClassScope(this.getOwnerDescriptor());
        final Set<Name> set3 = (parentJavaStaticClassScope != null) ? parentJavaStaticClassScope.getFunctionNames() : null;
        final Set set4 = set2;
        Set<Object> emptySet;
        if ((emptySet = (Set<Object>)set3) == null) {
            emptySet = SetsKt__SetsKt.emptySet();
        }
        set4.addAll(emptySet);
        if (this.jClass.isEnum()) {
            $this$apply.addAll(CollectionsKt__CollectionsKt.listOf(new Name[] { DescriptorUtils.ENUM_VALUE_OF, DescriptorUtils.ENUM_VALUES }));
        }
        return set;
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        final Set $this$apply;
        final Set<Object> set = $this$apply = CollectionsKt___CollectionsKt.toMutableSet((Iterable<?>)this.getDeclaredMemberIndex().invoke().getFieldNames());
        final int n = 0;
        this.flatMapJavaStaticSupertypesScopes(this.getOwnerDescriptor(), (Set<Object>)$this$apply, (Function1<? super MemberScope, ? extends Collection<?>>)LazyJavaStaticClassScope$computePropertyNames$1.LazyJavaStaticClassScope$computePropertyNames$1$1.INSTANCE);
        return (Set<Name>)set;
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return null;
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(name, "name");
        final Set functionsFromSupertypes = this.getStaticFunctionsFromJavaSuperClasses(name, this.getOwnerDescriptor());
        final Collection<CallableMemberDescriptor> resolveOverridesForStaticMembers = DescriptorResolverUtils.resolveOverridesForStaticMembers(name, functionsFromSupertypes, (Collection<CallableMemberDescriptor>)result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter());
        Intrinsics.checkExpressionValueIsNotNull(resolveOverridesForStaticMembers, "resolveOverridesForStati\u2026components.errorReporter)");
        result.addAll((Collection<? extends CallableMemberDescriptor>)resolveOverridesForStaticMembers);
        if (this.jClass.isEnum()) {
            if (Intrinsics.areEqual(name, DescriptorUtils.ENUM_VALUE_OF)) {
                final SimpleFunctionDescriptor enumValueOfMethod = DescriptorFactory.createEnumValueOfMethod(this.getOwnerDescriptor());
                Intrinsics.checkExpressionValueIsNotNull(enumValueOfMethod, "createEnumValueOfMethod(ownerDescriptor)");
                result.add((D)enumValueOfMethod);
            }
            else if (Intrinsics.areEqual(name, DescriptorUtils.ENUM_VALUES)) {
                final SimpleFunctionDescriptor enumValuesMethod = DescriptorFactory.createEnumValuesMethod(this.getOwnerDescriptor());
                Intrinsics.checkExpressionValueIsNotNull(enumValuesMethod, "createEnumValuesMethod(ownerDescriptor)");
                result.add((D)enumValuesMethod);
            }
        }
    }
    
    @Override
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* result */
        //     7: ldc             "result"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_0         /* this */
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    17: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    20: astore          20
        //    22: astore          19
        //    24: iconst_0       
        //    25: istore          4
        //    27: new             Ljava/util/LinkedHashSet;
        //    30: dup            
        //    31: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    34: checkcast       Ljava/util/Set;
        //    37: astore          21
        //    39: aload           19
        //    41: aload           20
        //    43: aload           21
        //    45: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$1;
        //    48: dup            
        //    49: aload_1         /* name */
        //    50: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$1.<init>:(Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //    53: checkcast       Lkotlin/jvm/functions/Function1;
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
        //    59: astore_3        /* propertiesFromSupertypes */
        //    60: aload_2         /* result */
        //    61: astore          4
        //    63: iconst_0       
        //    64: istore          5
        //    66: aload           4
        //    68: invokeinterface java/util/Collection.isEmpty:()Z
        //    73: ifne            80
        //    76: iconst_1       
        //    77: goto            81
        //    80: iconst_0       
        //    81: ifeq            126
        //    84: aload_2         /* result */
        //    85: aload_1         /* name */
        //    86: aload_3         /* propertiesFromSupertypes */
        //    87: checkcast       Ljava/util/Collection;
        //    90: aload_2         /* result */
        //    91: aload_0         /* this */
        //    92: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    95: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    98: aload_0         /* this */
        //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   108: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForStaticMembers:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;)Ljava/util/Collection;
        //   111: dup            
        //   112: ldc             "resolveOverridesForStati\u2026components.errorReporter)"
        //   114: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   117: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   122: pop            
        //   123: goto            429
        //   126: aload_2         /* result */
        //   127: aload_3         /* propertiesFromSupertypes */
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore          4
        //   133: astore          19
        //   135: iconst_0       
        //   136: istore          $i$f$groupBy
        //   138: aload           $this$groupBy$iv
        //   140: astore          6
        //   142: new             Ljava/util/LinkedHashMap;
        //   145: dup            
        //   146: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   149: checkcast       Ljava/util/Map;
        //   152: astore          destination$iv$iv
        //   154: iconst_0       
        //   155: istore          $i$f$groupByTo
        //   157: aload           $this$groupByTo$iv$iv
        //   159: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   164: astore          9
        //   166: aload           9
        //   168: invokeinterface java/util/Iterator.hasNext:()Z
        //   173: ifeq            276
        //   176: aload           9
        //   178: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   183: astore          element$iv$iv
        //   185: aload           element$iv$iv
        //   187: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   190: astore          it
        //   192: iconst_0       
        //   193: istore          $i$a$-groupBy-LazyJavaStaticClassScope$computeNonDeclaredProperties$1
        //   195: aload_0         /* this */
        //   196: aload           it
        //   198: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getRealOriginal:(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   201: astore          key$iv$iv
        //   203: aload           destination$iv$iv
        //   205: astore          $this$getOrPut$iv$iv$iv
        //   207: iconst_0       
        //   208: istore          $i$f$getOrPut
        //   210: aload           $this$getOrPut$iv$iv$iv
        //   212: aload           key$iv$iv
        //   214: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   219: astore          value$iv$iv$iv
        //   221: aload           value$iv$iv$iv
        //   223: ifnonnull       255
        //   226: iconst_0       
        //   227: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   229: new             Ljava/util/ArrayList;
        //   232: dup            
        //   233: invokespecial   java/util/ArrayList.<init>:()V
        //   236: astore          answer$iv$iv$iv
        //   238: aload           $this$getOrPut$iv$iv$iv
        //   240: aload           key$iv$iv
        //   242: aload           answer$iv$iv$iv
        //   244: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   249: pop            
        //   250: aload           answer$iv$iv$iv
        //   252: goto            257
        //   255: aload           value$iv$iv$iv
        //   257: nop            
        //   258: checkcast       Ljava/util/List;
        //   261: astore          list$iv$iv
        //   263: aload           list$iv$iv
        //   265: aload           element$iv$iv
        //   267: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   272: pop            
        //   273: goto            166
        //   276: aload           destination$iv$iv
        //   278: nop            
        //   279: astore          20
        //   281: aload           19
        //   283: aload           20
        //   285: astore          4
        //   287: astore          19
        //   289: iconst_0       
        //   290: istore          $i$f$flatMap
        //   292: aload           $this$flatMap$iv
        //   294: astore          6
        //   296: new             Ljava/util/ArrayList;
        //   299: dup            
        //   300: invokespecial   java/util/ArrayList.<init>:()V
        //   303: checkcast       Ljava/util/Collection;
        //   306: astore          destination$iv$iv
        //   308: iconst_0       
        //   309: istore          $i$f$flatMapTo
        //   311: aload           $this$flatMapTo$iv$iv
        //   313: astore          9
        //   315: iconst_0       
        //   316: istore          10
        //   318: aload           9
        //   320: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   325: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   330: astore          11
        //   332: aload           11
        //   334: invokeinterface java/util/Iterator.hasNext:()Z
        //   339: ifeq            409
        //   342: aload           11
        //   344: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   349: checkcast       Ljava/util/Map$Entry;
        //   352: astore          element$iv$iv
        //   354: aload           element$iv$iv
        //   356: astore          it
        //   358: iconst_0       
        //   359: istore          $i$a$-flatMap-LazyJavaStaticClassScope$computeNonDeclaredProperties$2
        //   361: aload_1         /* name */
        //   362: aload           it
        //   364: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   369: checkcast       Ljava/util/Collection;
        //   372: aload_2         /* result */
        //   373: aload_0         /* this */
        //   374: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //   377: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   380: aload_0         /* this */
        //   381: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   384: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   387: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   390: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForStaticMembers:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;)Ljava/util/Collection;
        //   393: checkcast       Ljava/lang/Iterable;
        //   396: astore          list$iv$iv
        //   398: aload           destination$iv$iv
        //   400: aload           list$iv$iv
        //   402: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   405: pop            
        //   406: goto            332
        //   409: aload           destination$iv$iv
        //   411: checkcast       Ljava/util/List;
        //   414: astore          20
        //   416: aload           19
        //   418: aload           20
        //   420: checkcast       Ljava/util/Collection;
        //   423: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   428: pop            
        //   429: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;)V
        //    StackMapTable: 00 0A FC 00 50 07 00 5B 40 01 2C FF 00 27 00 14 07 00 02 07 00 6E 07 00 62 00 00 00 00 07 00 E5 00 07 00 EB 00 00 00 00 00 00 00 00 00 07 00 62 00 00 FF 00 58 00 14 07 00 02 07 00 6E 07 00 62 00 00 00 00 07 00 E5 00 07 00 EB 07 01 04 00 00 00 00 00 07 01 04 00 00 07 00 62 00 00 FF 00 01 00 14 07 00 02 07 00 6E 07 00 62 00 00 00 00 07 00 E5 00 07 00 EB 07 01 04 00 00 00 00 00 00 00 00 07 00 62 00 01 07 01 04 FF 00 12 00 14 07 00 02 07 00 6E 07 00 62 00 00 00 00 07 00 E5 00 00 00 00 00 00 00 00 00 00 00 07 00 62 00 00 FF 00 37 00 14 07 00 02 07 00 6E 07 00 62 00 00 00 00 07 00 62 00 00 00 07 00 EB 00 00 00 00 00 00 00 07 00 62 00 00 FF 00 4C 00 14 00 00 00 00 00 00 00 07 00 62 00 00 00 00 00 00 00 00 00 00 00 07 00 62 00 00 FF 00 13 00 00 00 00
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
    
    private final Set<SimpleFunctionDescriptor> getStaticFunctionsFromJavaSuperClasses(final Name name, final ClassDescriptor descriptor) {
        final LazyJavaStaticClassScope parentJavaStaticClassScope = UtilKt.getParentJavaStaticClassScope(descriptor);
        if (parentJavaStaticClassScope != null) {
            final LazyJavaStaticClassScope staticScope = parentJavaStaticClassScope;
            return CollectionsKt___CollectionsKt.toSet((Iterable<? extends SimpleFunctionDescriptor>)staticScope.getContributedFunctions(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return SetsKt__SetsKt.emptySet();
    }
    
    private final <R> Set<R> flatMapJavaStaticSupertypesScopes(final ClassDescriptor root, final Set<R> result, final Function1<? super MemberScope, ? extends Collection<? extends R>> onJavaStaticScope) {
        DFS.dfs((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf(root), (DFS.Neighbors<Object>)LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1.INSTANCE, (DFS.NodeHandler<Object, Object>)new LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$2(root, (Set)result, (Function1)onJavaStaticScope));
        return result;
    }
    
    private final PropertyDescriptor getRealOriginal(@NotNull final PropertyDescriptor $this$realOriginal) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //     6: dup            
        //     7: ldc_w           "this.kind"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.isReal:()Z
        //    16: ifeq            21
        //    19: aload_1         /* $this$realOriginal */
        //    20: areturn        
        //    21: aload_1         /* $this$realOriginal */
        //    22: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    27: dup            
        //    28: ldc_w           "this.overriddenDescriptors"
        //    31: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: astore_2        /* $this$map$iv */
        //    38: iconst_0       
        //    39: istore_3        /* $i$f$map */
        //    40: aload_2         /* $this$map$iv */
        //    41: astore          4
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: aload_2         /* $this$map$iv */
        //    48: bipush          10
        //    50: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    53: invokespecial   java/util/ArrayList.<init>:(I)V
        //    56: checkcast       Ljava/util/Collection;
        //    59: astore          destination$iv$iv
        //    61: iconst_0       
        //    62: istore          $i$f$mapTo
        //    64: aload           $this$mapTo$iv$iv
        //    66: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    71: astore          7
        //    73: aload           7
        //    75: invokeinterface java/util/Iterator.hasNext:()Z
        //    80: ifeq            134
        //    83: aload           7
        //    85: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    90: astore          item$iv$iv
        //    92: aload           destination$iv$iv
        //    94: aload           item$iv$iv
        //    96: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    99: astore          9
        //   101: astore          11
        //   103: iconst_0       
        //   104: istore          $i$a$-map-LazyJavaStaticClassScope$realOriginal$1
        //   106: aload_0         /* this */
        //   107: aload           it
        //   109: dup            
        //   110: ldc_w           "it"
        //   113: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   116: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getRealOriginal:(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   119: astore          12
        //   121: aload           11
        //   123: aload           12
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            73
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: invokestatic    kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   145: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   148: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   151: areturn        
        //    StackMapTable: 00 03 15 FF 00 33 00 08 07 00 02 00 00 00 00 07 00 62 00 07 00 EB 00 00 FF 00 3C 00 06 00 00 00 00 00 07 00 62 00 00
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
    protected LazyJavaClassDescriptor getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    public LazyJavaStaticClassScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaClass jClass, @NotNull final LazyJavaClassDescriptor ownerDescriptor) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        Intrinsics.checkParameterIsNotNull(ownerDescriptor, "ownerDescriptor");
        super(c);
        this.jClass = jClass;
        this.ownerDescriptor = ownerDescriptor;
    }
}
