// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Collection;

public final class PackageFragmentProviderImpl implements PackageFragmentProvider
{
    private final Collection<PackageFragmentDescriptor> packageFragments;
    
    @NotNull
    @Override
    public List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName fqName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "fqName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl.packageFragments:Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_2        /* $this$filter$iv */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$filter */
        //    16: aload_2         /* $this$filter$iv */
        //    17: astore          4
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: invokespecial   java/util/ArrayList.<init>:()V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$filterTo
        //    34: aload           $this$filterTo$iv$iv
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          7
        //    43: aload           7
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            99
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filter-PackageFragmentProviderImpl$getPackageFragments$1
        //    72: aload           it
        //    74: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    79: aload_1         /* fqName */
        //    80: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    83: ifeq            43
        //    86: aload           destination$iv$iv
        //    88: aload           element$iv$iv
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            43
        //    99: aload           destination$iv$iv
        //   101: checkcast       Ljava/util/List;
        //   104: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;>;
        //    StackMapTable: 00 02 FF 00 2B 00 08 00 07 00 2B 00 00 00 07 00 25 00 07 00 2D 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 25 00 00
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
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return (Collection)SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.packageFragments), (Function1<? super Object, ?>)PackageFragmentProviderImpl$getSubPackagesOf.PackageFragmentProviderImpl$getSubPackagesOf$1.INSTANCE), (Function1<?, Boolean>)new PackageFragmentProviderImpl$getSubPackagesOf.PackageFragmentProviderImpl$getSubPackagesOf$2(fqName)));
    }
    
    public PackageFragmentProviderImpl(@NotNull final Collection<? extends PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkParameterIsNotNull(packageFragments, "packageFragments");
        this.packageFragments = (Collection<PackageFragmentDescriptor>)packageFragments;
    }
}
