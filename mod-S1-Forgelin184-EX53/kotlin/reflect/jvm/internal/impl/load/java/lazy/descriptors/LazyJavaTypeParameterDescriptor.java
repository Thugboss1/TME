// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;

public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor
{
    @NotNull
    private final LazyJavaAnnotations annotations;
    private final LazyJavaResolverContext c;
    @NotNull
    private final JavaTypeParameter javaTypeParameter;
    
    @NotNull
    @Override
    public LazyJavaAnnotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    protected List<KotlinType> resolveUpperBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor.javaTypeParameter:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter.getUpperBounds:()Ljava/util/Collection;
        //     9: astore_1        /* bounds */
        //    10: aload_1         /* bounds */
        //    11: invokeinterface java/util/Collection.isEmpty:()Z
        //    16: ifeq            68
        //    19: aload_0         /* this */
        //    20: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    26: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    34: dup            
        //    35: ldc             "c.module.builtIns.anyType"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: aload_0         /* this */
        //    41: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    44: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    47: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    52: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    55: dup            
        //    56: ldc             "c.module.builtIns.nullableAnyType"
        //    58: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    61: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    64: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    67: areturn        
        //    68: aload_1         /* bounds */
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: astore_2        /* $this$map$iv */
        //    73: iconst_0       
        //    74: istore_3        /* $i$f$map */
        //    75: aload_2         /* $this$map$iv */
        //    76: astore          4
        //    78: new             Ljava/util/ArrayList;
        //    81: dup            
        //    82: aload_2         /* $this$map$iv */
        //    83: bipush          10
        //    85: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    88: invokespecial   java/util/ArrayList.<init>:(I)V
        //    91: checkcast       Ljava/util/Collection;
        //    94: astore          destination$iv$iv
        //    96: iconst_0       
        //    97: istore          $i$f$mapTo
        //    99: aload           $this$mapTo$iv$iv
        //   101: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   106: astore          7
        //   108: aload           7
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            184
        //   118: aload           7
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: astore          item$iv$iv
        //   127: aload           destination$iv$iv
        //   129: aload           item$iv$iv
        //   131: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
        //   134: astore          9
        //   136: astore          11
        //   138: iconst_0       
        //   139: istore          $i$a$-map-LazyJavaTypeParameterDescriptor$resolveUpperBounds$1
        //   141: aload_0         /* this */
        //   142: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   145: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   148: aload           it
        //   150: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   153: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage.COMMON:Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;
        //   156: iconst_0       
        //   157: aload_0         /* this */
        //   158: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   161: iconst_1       
        //   162: aconst_null    
        //   163: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.toAttributes$default:(Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;ZLkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   166: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   169: astore          12
        //   171: aload           11
        //   173: aload           12
        //   175: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   180: pop            
        //   181: goto            108
        //   184: aload           destination$iv$iv
        //   186: checkcast       Ljava/util/List;
        //   189: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 03 FC 00 44 07 00 23 FF 00 27 00 08 07 00 02 00 00 00 00 07 00 23 00 07 00 66 00 00 FF 00 4B 00 06 00 00 00 00 00 07 00 23 00 00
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
    protected void reportSupertypeLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
    }
    
    public LazyJavaTypeParameterDescriptor(@NotNull final LazyJavaResolverContext c, @NotNull final JavaTypeParameter javaTypeParameter, final int index, @NotNull final DeclarationDescriptor containingDeclaration) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(javaTypeParameter, "javaTypeParameter");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        super(c.getStorageManager(), containingDeclaration, javaTypeParameter.getName(), Variance.INVARIANT, false, index, SourceElement.NO_SOURCE, c.getComponents().getSupertypeLoopChecker());
        this.c = c;
        this.javaTypeParameter = javaTypeParameter;
        this.annotations = new LazyJavaAnnotations(this.c, this.javaTypeParameter);
    }
}
