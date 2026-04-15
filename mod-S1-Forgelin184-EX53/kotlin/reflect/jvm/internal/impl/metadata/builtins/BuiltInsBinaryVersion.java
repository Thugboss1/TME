// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.InputStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class BuiltInsBinaryVersion extends BinaryVersion
{
    @JvmField
    @NotNull
    public static final BuiltInsBinaryVersion INSTANCE;
    @JvmField
    @NotNull
    public static final BuiltInsBinaryVersion INVALID_VERSION;
    public static final Companion Companion;
    
    public boolean isCompatible() {
        return this.isCompatibleTo(BuiltInsBinaryVersion.INSTANCE);
    }
    
    public BuiltInsBinaryVersion(@NotNull final int... numbers) {
        Intrinsics.checkParameterIsNotNull(numbers, "numbers");
        super(Arrays.copyOf(numbers, numbers.length));
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE = new BuiltInsBinaryVersion(new int[] { 1, 0, 7 });
        INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);
    }
    
    public static final class Companion
    {
        @NotNull
        public final BuiltInsBinaryVersion readFrom(@NotNull final InputStream stream) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "stream"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: new             Ljava/io/DataInputStream;
            //     9: dup            
            //    10: aload_1         /* stream */
            //    11: invokespecial   java/io/DataInputStream.<init>:(Ljava/io/InputStream;)V
            //    14: astore_2        /* dataInput */
            //    15: iconst_1       
            //    16: istore_3       
            //    17: new             Lkotlin/ranges/IntRange;
            //    20: dup            
            //    21: iload_3        
            //    22: aload_2         /* dataInput */
            //    23: invokevirtual   java/io/DataInputStream.readInt:()I
            //    26: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
            //    29: checkcast       Ljava/lang/Iterable;
            //    32: astore_3        /* $this$map$iv */
            //    33: iconst_0       
            //    34: istore          $i$f$map
            //    36: aload_3         /* $this$map$iv */
            //    37: astore          5
            //    39: new             Ljava/util/ArrayList;
            //    42: dup            
            //    43: aload_3         /* $this$map$iv */
            //    44: bipush          10
            //    46: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    49: invokespecial   java/util/ArrayList.<init>:(I)V
            //    52: checkcast       Ljava/util/Collection;
            //    55: astore          destination$iv$iv
            //    57: iconst_0       
            //    58: istore          $i$f$mapTo
            //    60: aload           $this$mapTo$iv$iv
            //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    67: astore          8
            //    69: aload           8
            //    71: invokeinterface java/util/Iterator.hasNext:()Z
            //    76: ifeq            122
            //    79: aload           8
            //    81: checkcast       Lkotlin/collections/IntIterator;
            //    84: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
            //    87: istore          item$iv$iv
            //    89: aload           destination$iv$iv
            //    91: iload           item$iv$iv
            //    93: istore          10
            //    95: astore          14
            //    97: iconst_0       
            //    98: istore          $i$a$-map-BuiltInsBinaryVersion$Companion$readFrom$1
            //   100: aload_2         /* dataInput */
            //   101: invokevirtual   java/io/DataInputStream.readInt:()I
            //   104: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   107: astore          15
            //   109: aload           14
            //   111: aload           15
            //   113: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   118: pop            
            //   119: goto            69
            //   122: aload           destination$iv$iv
            //   124: checkcast       Ljava/util/List;
            //   127: astore          14
            //   129: aload           14
            //   131: checkcast       Ljava/util/Collection;
            //   134: invokestatic    kotlin/collections/CollectionsKt.toIntArray:(Ljava/util/Collection;)[I
            //   137: dup            
            //   138: arraylength    
            //   139: invokestatic    java/util/Arrays.copyOf:([II)[I
            //   142: astore          16
            //   144: new             Lkotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;
            //   147: dup            
            //   148: aload           16
            //   150: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.<init>:([I)V
            //   153: areturn        
            //    StackMapTable: 00 02 FF 00 45 00 09 00 00 07 00 15 00 00 00 07 00 31 00 07 00 37 00 00 FF 00 34 00 07 00 00 00 00 00 00 07 00 31 00 00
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
