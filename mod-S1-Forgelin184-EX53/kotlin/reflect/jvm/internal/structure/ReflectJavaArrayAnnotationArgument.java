// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.structure;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0016R\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/structure/ReflectJavaArrayAnnotationArgument;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayAnnotationArgument;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "values", "", "(Lorg/jetbrains/kotlin/name/Name;[Ljava/lang/Object;)V", "[Ljava/lang/Object;", "getElements", "", "descriptors.runtime" })
public final class ReflectJavaArrayAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaArrayAnnotationArgument
{
    private final Object[] values;
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotationArgument> getElements() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/structure/ReflectJavaArrayAnnotationArgument.values:[Ljava/lang/Object;
        //     4: astore_1        /* $this$map$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$map */
        //     7: aload_1         /* $this$map$iv */
        //     8: astore_3       
        //     9: new             Ljava/util/ArrayList;
        //    12: dup            
        //    13: aload_1         /* $this$map$iv */
        //    14: arraylength    
        //    15: invokespecial   java/util/ArrayList.<init>:(I)V
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore          destination$iv$iv
        //    23: iconst_0       
        //    24: istore          $i$f$mapTo
        //    26: aload_3         /* $this$mapTo$iv$iv */
        //    27: astore          6
        //    29: aload           6
        //    31: arraylength    
        //    32: istore          7
        //    34: iconst_0       
        //    35: istore          8
        //    37: iload           8
        //    39: iload           7
        //    41: if_icmpge       96
        //    44: aload           6
        //    46: iload           8
        //    48: aaload         
        //    49: astore          item$iv$iv
        //    51: aload           destination$iv$iv
        //    53: aload           item$iv$iv
        //    55: astore          10
        //    57: astore          12
        //    59: iconst_0       
        //    60: istore          $i$a$-map-ReflectJavaArrayAnnotationArgument$getElements$1
        //    62: getstatic       kotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument.Factory:Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument$Factory;
        //    65: aload           it
        //    67: dup            
        //    68: ifnonnull       74
        //    71: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    74: aconst_null    
        //    75: invokevirtual   kotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument$Factory.create:(Ljava/lang/Object;Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument;
        //    78: astore          13
        //    80: aload           12
        //    82: aload           13
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: iinc            8, 1
        //    93: goto            37
        //    96: aload           destination$iv$iv
        //    98: checkcast       Ljava/util/List;
        //   101: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotationArgument;>;
        //    StackMapTable: 00 03 FF 00 25 00 09 00 00 00 00 07 00 29 00 07 00 2A 01 01 00 00 FF 00 24 00 0D 00 00 00 00 07 00 29 00 07 00 2A 01 01 00 00 00 07 00 29 00 02 07 00 36 07 00 38 FF 00 15 00 05 00 00 00 00 07 00 29 00 00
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
    
    public ReflectJavaArrayAnnotationArgument(@Nullable final Name name, @NotNull final Object[] values) {
        Intrinsics.checkParameterIsNotNull(values, "values");
        super(name);
        this.values = values;
    }
}
