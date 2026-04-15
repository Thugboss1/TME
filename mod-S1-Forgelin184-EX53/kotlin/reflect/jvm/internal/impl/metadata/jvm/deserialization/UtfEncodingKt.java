// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.NotNull;

public final class UtfEncodingKt
{
    @NotNull
    public static final byte[] stringsToBytes(@NotNull final String[] strings) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "strings"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* strings */
        //     7: astore_2        /* $this$sumBy$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$sumBy */
        //    10: iconst_0       
        //    11: istore          sum$iv
        //    13: aload_2         /* $this$sumBy$iv */
        //    14: astore          5
        //    16: aload           5
        //    18: arraylength    
        //    19: istore          6
        //    21: iconst_0       
        //    22: istore          7
        //    24: iload           7
        //    26: iload           6
        //    28: if_icmpge       69
        //    31: aload           5
        //    33: iload           7
        //    35: aaload         
        //    36: astore          element$iv
        //    38: iload           sum$iv
        //    40: aload           element$iv
        //    42: astore          9
        //    44: istore          11
        //    46: iconst_0       
        //    47: istore          $i$a$-sumBy-UtfEncodingKt$stringsToBytes$resultLength$1
        //    49: aload           it
        //    51: invokevirtual   java/lang/String.length:()I
        //    54: istore          12
        //    56: iload           11
        //    58: iload           12
        //    60: iadd           
        //    61: istore          sum$iv
        //    63: iinc            7, 1
        //    66: goto            24
        //    69: iload           sum$iv
        //    71: istore_1        /* resultLength */
        //    72: iload_1         /* resultLength */
        //    73: newarray        B
        //    75: astore_2        /* result */
        //    76: iconst_0       
        //    77: istore_3        /* i */
        //    78: aload_0         /* strings */
        //    79: astore          6
        //    81: aload           6
        //    83: arraylength    
        //    84: istore          7
        //    86: iconst_0       
        //    87: istore          5
        //    89: iload           5
        //    91: iload           7
        //    93: if_icmpge       155
        //    96: aload           6
        //    98: iload           5
        //   100: aaload         
        //   101: astore          s
        //   103: iconst_0       
        //   104: istore          8
        //   106: aload           s
        //   108: invokevirtual   java/lang/String.length:()I
        //   111: iconst_1       
        //   112: isub           
        //   113: istore          9
        //   115: iload           8
        //   117: iload           9
        //   119: if_icmpgt       149
        //   122: aload_2         /* result */
        //   123: iload_3         /* i */
        //   124: iinc            i, 1
        //   127: aload           s
        //   129: iload           si
        //   131: invokevirtual   java/lang/String.charAt:(I)C
        //   134: i2b            
        //   135: bastore        
        //   136: iload           si
        //   138: iload           9
        //   140: if_icmpeq       149
        //   143: iinc            si, 1
        //   146: goto            122
        //   149: iinc            5, 1
        //   152: goto            89
        //   155: iload_3         /* i */
        //   156: aload_2         /* result */
        //   157: arraylength    
        //   158: if_icmpne       165
        //   161: iconst_1       
        //   162: goto            166
        //   165: iconst_0       
        //   166: istore          4
        //   168: iconst_0       
        //   169: istore          5
        //   171: getstatic       kotlin/_Assertions.ENABLED:Z
        //   174: ifeq            202
        //   177: iload           4
        //   179: ifne            202
        //   182: iconst_0       
        //   183: istore          $i$a$-assert-UtfEncodingKt$stringsToBytes$1
        //   185: ldc             "Should have reached the end"
        //   187: astore          null
        //   189: new             Ljava/lang/AssertionError;
        //   192: dup            
        //   193: aload           6
        //   195: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   198: checkcast       Ljava/lang/Throwable;
        //   201: athrow         
        //   202: aload_2         /* result */
        //   203: areturn        
        //    StackMapTable: 00 09 FF 00 18 00 08 07 00 12 00 00 00 01 07 00 12 01 01 00 00 F8 00 2C FF 00 13 00 08 00 00 07 00 1A 01 00 01 07 00 12 01 00 00 FF 00 20 00 0A 00 00 07 00 1A 01 07 00 14 01 07 00 12 01 01 01 00 00 FF 00 1A 00 08 00 00 07 00 1A 01 00 01 07 00 12 01 00 00 FF 00 05 00 04 00 00 07 00 1A 01 00 00 FA 00 09 40 01 23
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
}
