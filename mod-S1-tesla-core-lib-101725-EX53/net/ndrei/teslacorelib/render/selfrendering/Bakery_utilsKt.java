// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00020\u0007\u001a\u0010\u0010\b\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00020\u0007\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u0002¨\u0006\f" }, d2 = { "addTo", "", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "list", "", "cache", "Lnet/ndrei/teslacorelib/render/selfrendering/CachedBakery;", "", "combine", "Lnet/ndrei/teslacorelib/render/selfrendering/CombinedBakery;", "static", "Lnet/ndrei/teslacorelib/render/selfrendering/StaticBakery;", "tesla-core-lib" })
public final class Bakery_utilsKt
{
    @NotNull
    public static final CachedBakery cache(@NotNull final Iterable<? extends IBakery> $receiver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $receiver */
        //     7: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    10: astore_1        /* list */
        //    11: aload_1         /* list */
        //    12: invokeinterface java/util/List.isEmpty:()Z
        //    17: ifeq            33
        //    20: new             Ljava/lang/Exception;
        //    23: dup            
        //    24: ldc             "At least one bakery is required."
        //    26: invokespecial   java/lang/Exception.<init>:(Ljava/lang/String;)V
        //    29: checkcast       Ljava/lang/Throwable;
        //    32: athrow         
        //    33: new             Lnet/ndrei/teslacorelib/render/selfrendering/CachedBakery;
        //    36: dup            
        //    37: aload_1         /* list */
        //    38: invokeinterface java/util/List.isEmpty:()Z
        //    43: ifeq            59
        //    46: aload_1         /* list */
        //    47: iconst_0       
        //    48: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    53: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //    56: goto            145
        //    59: new             Lnet/ndrei/teslacorelib/render/selfrendering/CombinedBakery;
        //    62: dup            
        //    63: aload_1         /* list */
        //    64: checkcast       Ljava/util/Collection;
        //    67: astore_2       
        //    68: astore          8
        //    70: astore          7
        //    72: astore          6
        //    74: astore          5
        //    76: aload_2         /* $receiver$iv */
        //    77: dup            
        //    78: ifnonnull       91
        //    81: new             Lkotlin/TypeCastException;
        //    84: dup            
        //    85: ldc             "null cannot be cast to non-null type java.util.Collection<T>"
        //    87: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    90: athrow         
        //    91: astore_3        /* thisCollection$iv */
        //    92: aload_3         /* thisCollection$iv */
        //    93: iconst_0       
        //    94: anewarray       Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //    97: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   102: dup            
        //   103: ifnonnull       116
        //   106: new             Lkotlin/TypeCastException;
        //   109: dup            
        //   110: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   112: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   115: athrow         
        //   116: astore          9
        //   118: aload           5
        //   120: aload           6
        //   122: aload           7
        //   124: aload           8
        //   126: aload           9
        //   128: checkcast       [Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //   131: dup            
        //   132: arraylength    
        //   133: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   136: checkcast       [Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //   139: invokespecial   net/ndrei/teslacorelib/render/selfrendering/CombinedBakery.<init>:([Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;)V
        //   142: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //   145: invokespecial   net/ndrei/teslacorelib/render/selfrendering/CachedBakery.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;)V
        //   148: astore_2       
        //   149: aload_2        
        //   150: astore_3        /* it */
        //   151: aload_3         /* it */
        //   152: getstatic       net/ndrei/teslacorelib/render/selfrendering/Bakery_utilsKt$cache$1$1.INSTANCE:Lnet/ndrei/teslacorelib/render/selfrendering/Bakery_utilsKt$cache$1$1;
        //   155: checkcast       Lkotlin/jvm/functions/Function3;
        //   158: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/CachedBakery.setKeyGetter:(Lkotlin/jvm/functions/Function3;)V
        //   161: nop            
        //   162: aload_2        
        //   163: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;>;)Lnet/ndrei/teslacorelib/render/selfrendering/CachedBakery;
        //    StackMapTable: 00 05 FC 00 21 07 00 2D FF 00 19 00 02 07 00 45 07 00 2D 00 02 08 00 21 08 00 21 FF 00 1F 00 09 07 00 45 07 00 2D 07 00 49 00 00 08 00 21 08 00 21 08 00 3B 08 00 3B 00 01 07 00 49 FF 00 18 00 09 07 00 45 07 00 2D 07 00 49 07 00 49 00 08 00 21 08 00 21 08 00 3B 08 00 3B 00 01 07 00 56 FF 00 1C 00 02 07 00 45 07 00 2D 00 03 08 00 21 08 00 21 07 00 43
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
    public static final CombinedBakery combine(@NotNull final Iterable<? extends IBakery> $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new CombinedBakery($receiver);
    }
    
    public static final void addTo(@NotNull final IBakery $receiver, @NotNull final List<IBakery> list) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)list, "list");
        list.add($receiver);
    }
    
    @NotNull
    public static final StaticBakery static(@NotNull final IBakery $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new StaticBakery($receiver);
    }
}
