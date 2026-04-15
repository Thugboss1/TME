// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function1;

public final class FilteredAnnotations implements Annotations
{
    private final Annotations delegate;
    private final Function1<FqName, Boolean> fqNameFilter;
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return this.fqNameFilter.invoke(fqName) && this.delegate.hasAnnotation(fqName);
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return this.fqNameFilter.invoke(fqName) ? this.delegate.findAnnotation(fqName) : null;
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.delegate:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: aload_0         /* this */
        //     9: astore_2       
        //    10: iconst_0       
        //    11: istore_3        /* $i$f$filter */
        //    12: aload_1         /* $this$filter$iv */
        //    13: astore          4
        //    15: new             Ljava/util/ArrayList;
        //    18: dup            
        //    19: invokespecial   java/util/ArrayList.<init>:()V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$filterTo
        //    30: aload           $this$filterTo$iv$iv
        //    32: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    37: astore          7
        //    39: aload           7
        //    41: invokeinterface java/util/Iterator.hasNext:()Z
        //    46: ifeq            93
        //    49: aload           7
        //    51: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    56: astore          element$iv$iv
        //    58: aload           element$iv$iv
        //    60: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    63: astore          p1
        //    65: iconst_0       
        //    66: istore          $i$a$-unknown-FilteredAnnotations$iterator$1
        //    68: aload_2        
        //    69: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations;
        //    72: aload           p1
        //    74: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.shouldBeReturned:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Z
        //    77: ifeq            39
        //    80: aload           destination$iv$iv
        //    82: aload           element$iv$iv
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: goto            39
        //    93: aload           destination$iv$iv
        //    95: checkcast       Ljava/util/List;
        //    98: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   103: areturn        
        //    Signature:
        //  ()Ljava/util/Iterator<Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;>;
        //    StackMapTable: 00 02 FF 00 27 00 08 00 00 07 00 02 00 00 07 00 3F 00 07 00 43 00 00 FF 00 35 00 06 00 00 00 00 00 07 00 3F 00 00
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
    
    @Override
    public boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.delegate:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: aload_0         /* this */
        //     9: astore_2       
        //    10: iconst_0       
        //    11: istore_3        /* $i$f$any */
        //    12: aload_1         /* $this$any$iv */
        //    13: instanceof      Ljava/util/Collection;
        //    16: ifeq            35
        //    19: aload_1         /* $this$any$iv */
        //    20: checkcast       Ljava/util/Collection;
        //    23: invokeinterface java/util/Collection.isEmpty:()Z
        //    28: ifeq            35
        //    31: iconst_0       
        //    32: goto            89
        //    35: aload_1         /* $this$any$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          4
        //    43: aload           4
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            88
        //    53: aload           4
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv
        //    62: aload           element$iv
        //    64: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    67: astore          p1
        //    69: iconst_0       
        //    70: istore          $i$a$-unknown-FilteredAnnotations$isEmpty$1
        //    72: aload_2        
        //    73: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations;
        //    76: aload           p1
        //    78: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/annotations/FilteredAnnotations.shouldBeReturned:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Z
        //    81: ifeq            43
        //    84: iconst_1       
        //    85: goto            89
        //    88: iconst_0       
        //    89: ireturn        
        //    StackMapTable: 00 04 FF 00 23 00 03 00 07 00 37 07 00 02 00 00 FF 00 07 00 05 00 00 07 00 02 00 07 00 43 00 00 FF 00 2C 00 00 00 00 40 01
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
    
    private final boolean shouldBeReturned(final AnnotationDescriptor annotation) {
        final FqName fqName = annotation.getFqName();
        final int n = 0;
        return fqName != null && this.fqNameFilter.invoke(fqName);
    }
    
    public FilteredAnnotations(@NotNull final Annotations delegate, @NotNull final Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Intrinsics.checkParameterIsNotNull(fqNameFilter, "fqNameFilter");
        this.delegate = delegate;
        this.fqNameFilter = (Function1<FqName, Boolean>)fqNameFilter;
    }
}
