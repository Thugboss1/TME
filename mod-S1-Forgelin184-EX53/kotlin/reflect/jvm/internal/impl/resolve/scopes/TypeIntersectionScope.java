// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.JvmStatic;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class TypeIntersectionScope extends AbstractScopeAdapter
{
    @NotNull
    private final ChainedMemberScope workerScope;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection<? extends SimpleFunctionDescriptor>)super.getContributedFunctions(name, location), (Function1<? super SimpleFunctionDescriptor, ? extends CallableDescriptor>)TypeIntersectionScope$getContributedFunctions.TypeIntersectionScope$getContributedFunctions$1.INSTANCE);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection<? extends PropertyDescriptor>)super.getContributedVariables(name, location), (Function1<? super PropertyDescriptor, ? extends CallableDescriptor>)TypeIntersectionScope$getContributedVariables.TypeIntersectionScope$getContributedVariables$1.INSTANCE);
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
        //    13: aload_1         /* kindFilter */
        //    14: aload_2         /* nameFilter */
        //    15: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/AbstractScopeAdapter.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore          $this$partition$iv
        //    23: iconst_0       
        //    24: istore          $i$f$partition
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: astore          first$iv
        //    35: new             Ljava/util/ArrayList;
        //    38: dup            
        //    39: invokespecial   java/util/ArrayList.<init>:()V
        //    42: astore          second$iv
        //    44: aload           $this$partition$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          10
        //    53: aload           10
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            112
        //    63: aload           10
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          element$iv
        //    72: aload           element$iv
        //    74: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    77: astore          it
        //    79: iconst_0       
        //    80: istore          $i$a$-partition-TypeIntersectionScope$getContributedDescriptors$1
        //    82: aload           it
        //    84: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    87: ifeq            101
        //    90: aload           first$iv
        //    92: aload           element$iv
        //    94: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    97: pop            
        //    98: goto            109
        //   101: aload           second$iv
        //   103: aload           element$iv
        //   105: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            53
        //   112: new             Lkotlin/Pair;
        //   115: dup            
        //   116: aload           first$iv
        //   118: aload           second$iv
        //   120: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   123: astore          5
        //   125: aload           5
        //   127: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   130: checkcast       Ljava/util/List;
        //   133: astore_3       
        //   134: aload           5
        //   136: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   139: checkcast       Ljava/util/List;
        //   142: astore          other
        //   144: aload_3         /* callables */
        //   145: dup            
        //   146: ifnonnull       159
        //   149: new             Lkotlin/TypeCastException;
        //   152: dup            
        //   153: ldc             "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>"
        //   155: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   158: athrow         
        //   159: checkcast       Ljava/util/Collection;
        //   162: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope$getContributedDescriptors$2.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope$getContributedDescriptors$2;
        //   165: checkcast       Lkotlin/jvm/functions/Function1;
        //   168: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/OverridingUtilsKt.selectMostSpecificInEachOverridableGroup:(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   171: aload           other
        //   173: checkcast       Ljava/lang/Iterable;
        //   176: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   179: checkcast       Ljava/util/Collection;
        //   182: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 05 FF 00 35 00 0B 00 00 00 00 00 00 00 00 07 00 42 07 00 42 07 00 4C 00 00 FC 00 2F 07 00 5E FA 00 07 FA 00 02 FF 00 2E 00 05 00 00 00 00 07 00 68 00 01 07 00 68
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
    protected ChainedMemberScope getWorkerScope() {
        return this.workerScope;
    }
    
    private TypeIntersectionScope(final ChainedMemberScope workerScope) {
        this.workerScope = workerScope;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @JvmStatic
    @NotNull
    public static final MemberScope create(@NotNull final String message, @NotNull final Collection<? extends KotlinType> types) {
        return TypeIntersectionScope.Companion.create(message, types);
    }
    
    public static final class Companion
    {
        @JvmStatic
        @NotNull
        public final MemberScope create(@NotNull final String message, @NotNull final Collection<? extends KotlinType> types) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "message"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* types */
            //     7: ldc             "types"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_1         /* message */
            //    13: aload_2         /* types */
            //    14: checkcast       Ljava/lang/Iterable;
            //    17: astore          4
            //    19: astore          15
            //    21: iconst_0       
            //    22: istore          $i$f$map
            //    24: aload           $this$map$iv
            //    26: astore          6
            //    28: new             Ljava/util/ArrayList;
            //    31: dup            
            //    32: aload           $this$map$iv
            //    34: bipush          10
            //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    39: invokespecial   java/util/ArrayList.<init>:(I)V
            //    42: checkcast       Ljava/util/Collection;
            //    45: astore          destination$iv$iv
            //    47: iconst_0       
            //    48: istore          $i$f$mapTo
            //    50: aload           $this$mapTo$iv$iv
            //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    57: astore          9
            //    59: aload           9
            //    61: invokeinterface java/util/Iterator.hasNext:()Z
            //    66: ifeq            112
            //    69: aload           9
            //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    76: astore          item$iv$iv
            //    78: aload           destination$iv$iv
            //    80: aload           item$iv$iv
            //    82: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    85: astore          11
            //    87: astore          16
            //    89: iconst_0       
            //    90: istore          $i$a$-map-TypeIntersectionScope$Companion$create$chainedScope$1
            //    92: aload           it
            //    94: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    97: astore          17
            //    99: aload           16
            //   101: aload           17
            //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   108: pop            
            //   109: goto            59
            //   112: aload           destination$iv$iv
            //   114: checkcast       Ljava/util/List;
            //   117: astore          16
            //   119: aload           15
            //   121: aload           16
            //   123: astore          18
            //   125: astore          19
            //   127: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope;
            //   130: dup            
            //   131: aload           19
            //   133: aload           18
            //   135: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.<init>:(Ljava/lang/String;Ljava/util/List;)V
            //   138: astore_3        /* chainedScope */
            //   139: aload_2         /* types */
            //   140: invokeinterface java/util/Collection.size:()I
            //   145: iconst_1       
            //   146: if_icmpgt       154
            //   149: aload_3         /* chainedScope */
            //   150: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //   153: areturn        
            //   154: new             Lkotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope;
            //   157: dup            
            //   158: aload_3         /* chainedScope */
            //   159: aconst_null    
            //   160: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/TypeIntersectionScope.<init>:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   163: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //   166: areturn        
            //    Signature:
            //  (Ljava/lang/String;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    StackMapTable: 00 03 FF 00 3B 00 10 00 00 07 00 26 00 00 00 00 07 00 26 00 07 00 2C 00 00 00 00 00 07 00 2E 00 00 FF 00 34 00 10 00 00 07 00 26 00 00 00 00 07 00 26 00 00 00 00 00 00 00 07 00 2E 00 00 FF 00 29 00 04 00 00 00 07 00 44 00 00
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
        
        private Companion() {
        }
    }
}
