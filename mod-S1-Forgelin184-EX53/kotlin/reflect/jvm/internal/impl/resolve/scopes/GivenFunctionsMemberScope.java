// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;

public abstract class GivenFunctionsMemberScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue allDescriptors$delegate;
    @NotNull
    private final ClassDescriptor containingClass;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;")) };
    }
    
    private final List<DeclarationDescriptor> getAllDescriptors() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<DeclarationDescriptor>>)this.allDescriptors$delegate, (Object)this, (KProperty<?>)GivenFunctionsMemberScope.$$delegatedProperties[0]);
    }
    
    @NotNull
    protected abstract List<FunctionDescriptor> computeDeclaredFunctions();
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        if (!kindFilter.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask())) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.getAllDescriptors();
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
        //    13: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.getAllDescriptors:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$filterIsInstance$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$filterIsInstance
        //    23: aload_3         /* $this$filterIsInstance$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$filterIsInstanceTo
        //    41: aload           $this$filterIsInstanceTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            90
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    74: ifeq            50
        //    77: aload           destination$iv$iv
        //    79: aload           element$iv$iv
        //    81: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    86: pop            
        //    87: goto            50
        //    90: aload           destination$iv$iv
        //    92: checkcast       Ljava/util/List;
        //    95: checkcast       Ljava/lang/Iterable;
        //    98: astore_3        /* $this$filter$iv */
        //    99: iconst_0       
        //   100: istore          $i$f$filter
        //   102: aload_3         /* $this$filter$iv */
        //   103: astore          5
        //   105: new             Ljava/util/ArrayList;
        //   108: dup            
        //   109: invokespecial   java/util/ArrayList.<init>:()V
        //   112: checkcast       Ljava/util/Collection;
        //   115: astore          destination$iv$iv
        //   117: iconst_0       
        //   118: istore          $i$f$filterTo
        //   120: aload           $this$filterTo$iv$iv
        //   122: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   127: astore          8
        //   129: aload           8
        //   131: invokeinterface java/util/Iterator.hasNext:()Z
        //   136: ifeq            185
        //   139: aload           8
        //   141: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   146: astore          element$iv$iv
        //   148: aload           element$iv$iv
        //   150: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   153: astore          it
        //   155: iconst_0       
        //   156: istore          $i$a$-filter-GivenFunctionsMemberScope$getContributedFunctions$1
        //   158: aload           it
        //   160: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   165: aload_1         /* name */
        //   166: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   169: ifeq            129
        //   172: aload           destination$iv$iv
        //   174: aload           element$iv$iv
        //   176: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   181: pop            
        //   182: goto            129
        //   185: aload           destination$iv$iv
        //   187: checkcast       Ljava/util/List;
        //   190: checkcast       Ljava/util/Collection;
        //   193: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 04 FF 00 32 00 09 00 07 00 6F 00 00 00 00 07 00 5A 00 07 00 71 00 00 F9 00 27 FD 00 26 00 07 00 71 FF 00 37 00 07 00 00 00 00 00 00 07 00 5A 00 00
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
        //    13: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.getAllDescriptors:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$filterIsInstance$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$filterIsInstance
        //    23: aload_3         /* $this$filterIsInstance$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$filterIsInstanceTo
        //    41: aload           $this$filterIsInstanceTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            90
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    74: ifeq            50
        //    77: aload           destination$iv$iv
        //    79: aload           element$iv$iv
        //    81: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    86: pop            
        //    87: goto            50
        //    90: aload           destination$iv$iv
        //    92: checkcast       Ljava/util/List;
        //    95: checkcast       Ljava/lang/Iterable;
        //    98: astore_3        /* $this$filter$iv */
        //    99: iconst_0       
        //   100: istore          $i$f$filter
        //   102: aload_3         /* $this$filter$iv */
        //   103: astore          5
        //   105: new             Ljava/util/ArrayList;
        //   108: dup            
        //   109: invokespecial   java/util/ArrayList.<init>:()V
        //   112: checkcast       Ljava/util/Collection;
        //   115: astore          destination$iv$iv
        //   117: iconst_0       
        //   118: istore          $i$f$filterTo
        //   120: aload           $this$filterTo$iv$iv
        //   122: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   127: astore          8
        //   129: aload           8
        //   131: invokeinterface java/util/Iterator.hasNext:()Z
        //   136: ifeq            185
        //   139: aload           8
        //   141: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   146: astore          element$iv$iv
        //   148: aload           element$iv$iv
        //   150: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   153: astore          it
        //   155: iconst_0       
        //   156: istore          $i$a$-filter-GivenFunctionsMemberScope$getContributedVariables$1
        //   158: aload           it
        //   160: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   165: aload_1         /* name */
        //   166: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   169: ifeq            129
        //   172: aload           destination$iv$iv
        //   174: aload           element$iv$iv
        //   176: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   181: pop            
        //   182: goto            129
        //   185: aload           destination$iv$iv
        //   187: checkcast       Ljava/util/List;
        //   190: checkcast       Ljava/util/Collection;
        //   193: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 FF 00 32 00 09 00 07 00 6F 00 00 00 00 07 00 5A 00 07 00 71 00 00 F9 00 27 FD 00 26 00 07 00 71 FF 00 37 00 07 00 00 00 00 00 00 07 00 5A 00 00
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
    
    private final List<DeclarationDescriptor> createFakeOverrides(final List<? extends FunctionDescriptor> functionsFromCurrent) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: iconst_3       
        //     5: invokespecial   java/util/ArrayList.<init>:(I)V
        //     8: astore_2        /* result */
        //     9: aload_0         /* this */
        //    10: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.containingClass:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    13: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    18: dup            
        //    19: ldc             "containingClass.typeConstructor"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    29: dup            
        //    30: ldc             "containingClass.typeConstructor.supertypes"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore          $this$flatMap$iv
        //    40: iconst_0       
        //    41: istore          $i$f$flatMap
        //    43: aload           $this$flatMap$iv
        //    45: astore          6
        //    47: new             Ljava/util/ArrayList;
        //    50: dup            
        //    51: invokespecial   java/util/ArrayList.<init>:()V
        //    54: checkcast       Ljava/util/Collection;
        //    57: astore          destination$iv$iv
        //    59: iconst_0       
        //    60: istore          $i$f$flatMapTo
        //    62: aload           $this$flatMapTo$iv$iv
        //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    69: astore          9
        //    71: aload           9
        //    73: invokeinterface java/util/Iterator.hasNext:()Z
        //    78: ifeq            128
        //    81: aload           9
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          element$iv$iv
        //    90: aload           element$iv$iv
        //    92: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    95: astore          it
        //    97: iconst_0       
        //    98: istore          $i$a$-flatMap-GivenFunctionsMemberScope$createFakeOverrides$allSuperDescriptors$1
        //   100: aload           it
        //   102: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   105: aconst_null    
        //   106: aconst_null    
        //   107: iconst_3       
        //   108: aconst_null    
        //   109: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
        //   112: checkcast       Ljava/lang/Iterable;
        //   115: astore          list$iv$iv
        //   117: aload           destination$iv$iv
        //   119: aload           list$iv$iv
        //   121: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   124: pop            
        //   125: goto            71
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: checkcast       Ljava/lang/Iterable;
        //   136: astore          $this$filterIsInstance$iv
        //   138: iconst_0       
        //   139: istore          $i$f$filterIsInstance
        //   141: aload           $this$filterIsInstance$iv
        //   143: astore          6
        //   145: new             Ljava/util/ArrayList;
        //   148: dup            
        //   149: invokespecial   java/util/ArrayList.<init>:()V
        //   152: checkcast       Ljava/util/Collection;
        //   155: astore          destination$iv$iv
        //   157: iconst_0       
        //   158: istore          $i$f$filterIsInstanceTo
        //   160: aload           $this$filterIsInstanceTo$iv$iv
        //   162: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   167: astore          9
        //   169: aload           9
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            209
        //   179: aload           9
        //   181: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   186: astore          element$iv$iv
        //   188: aload           element$iv$iv
        //   190: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   193: ifeq            169
        //   196: aload           destination$iv$iv
        //   198: aload           element$iv$iv
        //   200: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   205: pop            
        //   206: goto            169
        //   209: aload           destination$iv$iv
        //   211: checkcast       Ljava/util/List;
        //   214: astore_3        /* allSuperDescriptors */
        //   215: aload_3         /* allSuperDescriptors */
        //   216: checkcast       Ljava/lang/Iterable;
        //   219: astore          $this$groupBy$iv
        //   221: iconst_0       
        //   222: istore          $i$f$groupBy
        //   224: aload           $this$groupBy$iv
        //   226: astore          8
        //   228: new             Ljava/util/LinkedHashMap;
        //   231: dup            
        //   232: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   235: checkcast       Ljava/util/Map;
        //   238: astore          destination$iv$iv
        //   240: iconst_0       
        //   241: istore          $i$f$groupByTo
        //   243: aload           $this$groupByTo$iv$iv
        //   245: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   250: astore          11
        //   252: aload           11
        //   254: invokeinterface java/util/Iterator.hasNext:()Z
        //   259: ifeq            363
        //   262: aload           11
        //   264: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   269: astore          element$iv$iv
        //   271: aload           element$iv$iv
        //   273: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   276: astore          it
        //   278: iconst_0       
        //   279: istore          $i$a$-groupBy-GivenFunctionsMemberScope$createFakeOverrides$1
        //   281: aload           it
        //   283: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   288: astore          key$iv$iv
        //   290: aload           destination$iv$iv
        //   292: astore          $this$getOrPut$iv$iv$iv
        //   294: iconst_0       
        //   295: istore          $i$f$getOrPut
        //   297: aload           $this$getOrPut$iv$iv$iv
        //   299: aload           key$iv$iv
        //   301: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   306: astore          value$iv$iv$iv
        //   308: aload           value$iv$iv$iv
        //   310: ifnonnull       342
        //   313: iconst_0       
        //   314: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   316: new             Ljava/util/ArrayList;
        //   319: dup            
        //   320: invokespecial   java/util/ArrayList.<init>:()V
        //   323: astore          answer$iv$iv$iv
        //   325: aload           $this$getOrPut$iv$iv$iv
        //   327: aload           key$iv$iv
        //   329: aload           answer$iv$iv$iv
        //   331: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   336: pop            
        //   337: aload           answer$iv$iv$iv
        //   339: goto            344
        //   342: aload           value$iv$iv$iv
        //   344: nop            
        //   345: checkcast       Ljava/util/List;
        //   348: astore          list$iv$iv
        //   350: aload           list$iv$iv
        //   352: aload           element$iv$iv
        //   354: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   359: pop            
        //   360: goto            252
        //   363: aload           destination$iv$iv
        //   365: nop            
        //   366: astore          null
        //   368: iconst_0       
        //   369: istore          7
        //   371: aload           6
        //   373: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   378: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   383: astore          5
        //   385: aload           5
        //   387: invokeinterface java/util/Iterator.hasNext:()Z
        //   392: ifeq            852
        //   395: aload           5
        //   397: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   402: checkcast       Ljava/util/Map$Entry;
        //   405: astore          4
        //   407: aload           4
        //   409: astore          8
        //   411: iconst_0       
        //   412: istore          9
        //   414: aload           8
        //   416: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   421: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   424: astore          name
        //   426: aload           4
        //   428: astore          8
        //   430: iconst_0       
        //   431: istore          9
        //   433: aload           8
        //   435: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   440: checkcast       Ljava/util/List;
        //   443: astore          group
        //   445: aload           group
        //   447: checkcast       Ljava/lang/Iterable;
        //   450: astore          $this$groupBy$iv
        //   452: iconst_0       
        //   453: istore          $i$f$groupBy
        //   455: aload           $this$groupBy$iv
        //   457: astore          12
        //   459: new             Ljava/util/LinkedHashMap;
        //   462: dup            
        //   463: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   466: checkcast       Ljava/util/Map;
        //   469: astore          destination$iv$iv
        //   471: iconst_0       
        //   472: istore          $i$f$groupByTo
        //   474: aload           $this$groupByTo$iv$iv
        //   476: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   481: astore          15
        //   483: aload           15
        //   485: invokeinterface java/util/Iterator.hasNext:()Z
        //   490: ifeq            595
        //   493: aload           15
        //   495: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   500: astore          element$iv$iv
        //   502: aload           element$iv$iv
        //   504: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   507: astore          it
        //   509: iconst_0       
        //   510: istore          $i$a$-groupBy-GivenFunctionsMemberScope$createFakeOverrides$2
        //   512: aload           it
        //   514: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   517: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   520: astore          key$iv$iv
        //   522: aload           destination$iv$iv
        //   524: astore          $this$getOrPut$iv$iv$iv
        //   526: iconst_0       
        //   527: istore          $i$f$getOrPut
        //   529: aload           $this$getOrPut$iv$iv$iv
        //   531: aload           key$iv$iv
        //   533: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   538: astore          value$iv$iv$iv
        //   540: aload           value$iv$iv$iv
        //   542: ifnonnull       574
        //   545: iconst_0       
        //   546: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   548: new             Ljava/util/ArrayList;
        //   551: dup            
        //   552: invokespecial   java/util/ArrayList.<init>:()V
        //   555: astore          answer$iv$iv$iv
        //   557: aload           $this$getOrPut$iv$iv$iv
        //   559: aload           key$iv$iv
        //   561: aload           answer$iv$iv$iv
        //   563: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   568: pop            
        //   569: aload           answer$iv$iv$iv
        //   571: goto            576
        //   574: aload           value$iv$iv$iv
        //   576: nop            
        //   577: checkcast       Ljava/util/List;
        //   580: astore          list$iv$iv
        //   582: aload           list$iv$iv
        //   584: aload           element$iv$iv
        //   586: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   591: pop            
        //   592: goto            483
        //   595: aload           destination$iv$iv
        //   597: nop            
        //   598: astore          null
        //   600: iconst_0       
        //   601: istore          11
        //   603: aload           10
        //   605: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   610: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   615: astore          9
        //   617: aload           9
        //   619: invokeinterface java/util/Iterator.hasNext:()Z
        //   624: ifeq            849
        //   627: aload           9
        //   629: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   634: checkcast       Ljava/util/Map$Entry;
        //   637: astore          8
        //   639: aload           8
        //   641: astore          12
        //   643: iconst_0       
        //   644: istore          13
        //   646: aload           12
        //   648: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   653: checkcast       Ljava/lang/Boolean;
        //   656: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   659: istore          isFunction
        //   661: aload           8
        //   663: astore          12
        //   665: iconst_0       
        //   666: istore          13
        //   668: aload           12
        //   670: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   675: checkcast       Ljava/util/List;
        //   678: astore          descriptors
        //   680: aload           name
        //   682: aload           descriptors
        //   684: checkcast       Ljava/util/Collection;
        //   687: iload           isFunction
        //   689: ifeq            806
        //   692: aload_1         /* functionsFromCurrent */
        //   693: checkcast       Ljava/lang/Iterable;
        //   696: astore          12
        //   698: astore          25
        //   700: astore          24
        //   702: iconst_0       
        //   703: istore          $i$f$filter
        //   705: aload           $this$filter$iv
        //   707: astore          14
        //   709: new             Ljava/util/ArrayList;
        //   712: dup            
        //   713: invokespecial   java/util/ArrayList.<init>:()V
        //   716: checkcast       Ljava/util/Collection;
        //   719: astore          destination$iv$iv
        //   721: iconst_0       
        //   722: istore          $i$f$filterTo
        //   724: aload           $this$filterTo$iv$iv
        //   726: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   731: astore          17
        //   733: aload           17
        //   735: invokeinterface java/util/Iterator.hasNext:()Z
        //   740: ifeq            790
        //   743: aload           17
        //   745: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   750: astore          element$iv$iv
        //   752: aload           element$iv$iv
        //   754: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   757: astore          it
        //   759: iconst_0       
        //   760: istore          $i$a$-filter-GivenFunctionsMemberScope$createFakeOverrides$3
        //   762: aload           it
        //   764: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   769: aload           name
        //   771: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   774: ifeq            733
        //   777: aload           destination$iv$iv
        //   779: aload           element$iv$iv
        //   781: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   786: pop            
        //   787: goto            733
        //   790: aload           destination$iv$iv
        //   792: checkcast       Ljava/util/List;
        //   795: astore          26
        //   797: aload           24
        //   799: aload           25
        //   801: aload           26
        //   803: goto            824
        //   806: astore          25
        //   808: astore          24
        //   810: iconst_0       
        //   811: istore          12
        //   813: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   816: astore          26
        //   818: aload           24
        //   820: aload           25
        //   822: aload           26
        //   824: checkcast       Ljava/util/Collection;
        //   827: aload_0         /* this */
        //   828: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.containingClass:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   831: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope$createFakeOverrides$4;
        //   834: dup            
        //   835: aload_0         /* this */
        //   836: aload_2         /* result */
        //   837: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope$createFakeOverrides$4.<init>:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope;Ljava/util/ArrayList;)V
        //   840: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/OverridingStrategy;
        //   843: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil.generateOverridesInFunctionGroup:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/resolve/OverridingStrategy;)V
        //   846: goto            617
        //   849: goto            385
        //   852: aload_2         /* result */
        //   853: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
        //   856: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 14 FF 00 47 00 0A 07 00 02 07 00 36 07 00 67 00 00 00 00 07 00 5A 00 07 00 71 00 00 F9 00 38 FD 00 28 00 07 00 71 F9 00 27 FF 00 2A 00 0C 07 00 02 07 00 36 07 00 67 00 00 00 00 00 00 07 00 D1 00 07 00 71 00 00 FF 00 59 00 13 07 00 02 07 00 36 07 00 67 00 00 00 00 00 00 07 00 D1 00 07 00 71 07 00 DC 00 00 00 00 00 07 00 DC 00 00 FF 00 01 00 0D 07 00 02 07 00 36 07 00 67 00 00 00 00 00 00 07 00 D1 00 07 00 71 07 00 DC 00 01 07 00 DC F8 00 12 FF 00 15 00 06 07 00 02 07 00 36 07 00 67 00 00 07 00 71 00 00 FF 00 61 00 10 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 00 00 00 00 07 00 D1 00 07 00 71 00 00 FF 00 5A 00 17 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 00 00 00 00 07 00 D1 00 07 00 71 07 00 DC 00 00 00 00 00 07 00 DC 00 00 FF 00 01 00 11 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 00 00 00 00 07 00 D1 00 07 00 71 07 00 DC 00 01 07 00 DC F8 00 12 FF 00 15 00 0A 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 07 00 71 00 00 FF 00 73 00 1A 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 07 00 71 00 00 00 00 00 07 00 5A 00 07 00 71 00 00 00 00 00 00 07 00 6F 07 00 5A 00 00 FF 00 38 00 1A 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 07 00 71 00 00 00 00 00 07 00 5A 00 00 00 00 00 00 00 00 07 00 6F 07 00 5A 00 00 FF 00 0F 00 0A 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 07 00 71 00 02 07 00 6F 07 00 5A FF 00 11 00 0A 07 00 02 07 00 36 07 00 67 00 00 07 00 71 07 00 6F 00 00 07 00 71 00 03 07 00 6F 07 00 5A 07 00 36 FF 00 18 00 06 07 00 02 07 00 36 07 00 67 00 00 07 00 71 00 00 FF 00 02 00 03 00 00 07 00 67 00 00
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
    protected final ClassDescriptor getContainingClass() {
        return this.containingClass;
    }
    
    public GivenFunctionsMemberScope(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor containingClass) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.allDescriptors$delegate = storageManager.createLazyValue((Function0<?>)new GivenFunctionsMemberScope$allDescriptors.GivenFunctionsMemberScope$allDescriptors$2(this));
    }
}
