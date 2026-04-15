// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b*\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "findAnnotation", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;", "", "", "fqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "([Ljava/lang/annotation/Annotation;Lorg/jetbrains/kotlin/name/FqName;)Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;", "getAnnotations", "", "([Ljava/lang/annotation/Annotation;)Ljava/util/List;", "descriptors.runtime" })
public final class ReflectJavaAnnotationOwnerKt
{
    @NotNull
    public static final List<ReflectJavaAnnotation> getAnnotations(@NotNull final Annotation[] $this$getAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$getAnnotations"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$getAnnotations */
        //     7: astore_1        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$map */
        //    10: aload_1         /* $this$map$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: aload_1         /* $this$map$iv */
        //    17: arraylength    
        //    18: invokespecial   java/util/ArrayList.<init>:(I)V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$mapTo
        //    29: aload_3         /* $this$mapTo$iv$iv */
        //    30: astore          6
        //    32: aload           6
        //    34: arraylength    
        //    35: istore          7
        //    37: iconst_0       
        //    38: istore          8
        //    40: iload           8
        //    42: iload           7
        //    44: if_icmpge       92
        //    47: aload           6
        //    49: iload           8
        //    51: aaload         
        //    52: astore          item$iv$iv
        //    54: aload           destination$iv$iv
        //    56: aload           item$iv$iv
        //    58: astore          10
        //    60: astore          12
        //    62: iconst_0       
        //    63: istore          $i$a$-unknown-ReflectJavaAnnotationOwnerKt$getAnnotations$1
        //    65: new             Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;
        //    68: dup            
        //    69: aload           p1
        //    71: invokespecial   kotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation.<init>:(Ljava/lang/annotation/Annotation;)V
        //    74: astore          13
        //    76: aload           12
        //    78: aload           13
        //    80: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    85: pop            
        //    86: iinc            8, 1
        //    89: goto            40
        //    92: aload           destination$iv$iv
        //    94: checkcast       Ljava/util/List;
        //    97: areturn        
        //    Signature:
        //  ([Ljava/lang/annotation/Annotation;)Ljava/util/List<Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;>;
        //    StackMapTable: 00 02 FF 00 28 00 09 00 00 00 00 07 00 2B 00 07 00 2D 01 01 00 00 FF 00 33 00 05 00 00 00 00 07 00 2B 00 00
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
    public static final ReflectJavaAnnotation findAnnotation(@NotNull final Annotation[] $this$findAnnotation, @NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull($this$findAnnotation, "$this$findAnnotation");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final Object[] $this$firstOrNull$iv = $this$findAnnotation;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Annotation it : $this$firstOrNull$iv) {
                final Object element$iv = it;
                final int n = 0;
                if (Intrinsics.areEqual(ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it))).asSingleFqName(), fqName)) {
                    final Object o2;
                    final Object o = o2 = element$iv;
                    ReflectJavaAnnotation reflectJavaAnnotation;
                    if (o2 != null) {
                        final Annotation p1 = (Annotation)o;
                        final int n2 = 0;
                        reflectJavaAnnotation = new ReflectJavaAnnotation(p1);
                    }
                    else {
                        reflectJavaAnnotation = null;
                    }
                    return reflectJavaAnnotation;
                }
            }
            Object o2;
            final Object o = o2 = null;
            continue;
        }
    }
}
