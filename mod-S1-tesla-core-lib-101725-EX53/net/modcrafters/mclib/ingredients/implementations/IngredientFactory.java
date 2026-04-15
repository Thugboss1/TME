// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/IngredientFactory;", "", "()V", "getIngredientFromString", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "input", "", "tesla-core-lib" })
public final class IngredientFactory
{
    public static final IngredientFactory INSTANCE;
    
    @NotNull
    public final IMachineIngredient getIngredientFromString(@NotNull final String input) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "input"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* input */
        //     7: checkcast       Ljava/lang/CharSequence;
        //    10: bipush          58
        //    12: iconst_0       
        //    13: iconst_2       
        //    14: aconst_null    
        //    15: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
        //    18: ifeq            64
        //    21: aload_1         /* input */
        //    22: checkcast       Ljava/lang/CharSequence;
        //    25: bipush          58
        //    27: iconst_0       
        //    28: iconst_0       
        //    29: bipush          6
        //    31: aconst_null    
        //    32: invokestatic    kotlin/text/StringsKt.indexOf$default:(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
        //    35: istore          5
        //    37: iload           5
        //    39: istore          it
        //    41: aload_1         /* input */
        //    42: iconst_0       
        //    43: iload           it
        //    45: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    48: invokestatic    kotlin/text/StringsKt.substring:(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;
        //    51: iload           it
        //    53: iconst_1       
        //    54: iadd           
        //    55: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    58: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    61: goto            73
        //    64: ldc             "minecraft"
        //    66: iconst_0       
        //    67: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    70: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    73: astore          4
        //    75: aload           4
        //    77: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    80: checkcast       Ljava/lang/String;
        //    83: astore_2       
        //    84: aload           4
        //    86: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    89: checkcast       Ljava/lang/Number;
        //    92: invokevirtual   java/lang/Number.intValue:()I
        //    95: istore_3        /* start */
        //    96: aload_1         /* input */
        //    97: checkcast       Ljava/lang/CharSequence;
        //   100: bipush          35
        //   102: iconst_0       
        //   103: iconst_2       
        //   104: aconst_null    
        //   105: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
        //   108: ifeq            176
        //   111: aload_1         /* input */
        //   112: checkcast       Ljava/lang/CharSequence;
        //   115: bipush          35
        //   117: iconst_0       
        //   118: iconst_0       
        //   119: bipush          6
        //   121: aconst_null    
        //   122: invokestatic    kotlin/text/StringsKt.lastIndexOf$default:(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
        //   125: istore          7
        //   127: iload           7
        //   129: istore          it
        //   131: aload_1         /* input */
        //   132: astore          9
        //   134: iload           it
        //   136: iconst_1       
        //   137: iadd           
        //   138: istore          10
        //   140: aload           9
        //   142: iload           10
        //   144: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   147: dup            
        //   148: ldc             "(this as java.lang.String).substring(startIndex)"
        //   150: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   153: astore          9
        //   155: aload           9
        //   157: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //   160: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   163: iload           it
        //   165: iconst_1       
        //   166: isub           
        //   167: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   170: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   173: goto            192
        //   176: iconst_1       
        //   177: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   180: aload_1         /* input */
        //   181: invokevirtual   java/lang/String.length:()I
        //   184: iconst_1       
        //   185: isub           
        //   186: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   189: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   192: astore          6
        //   194: aload           6
        //   196: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   199: checkcast       Ljava/lang/Number;
        //   202: invokevirtual   java/lang/Number.intValue:()I
        //   205: istore          4
        //   207: aload           6
        //   209: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   212: checkcast       Ljava/lang/Number;
        //   215: invokevirtual   java/lang/Number.intValue:()I
        //   218: istore          end
        //   220: aload_1         /* input */
        //   221: iload_3         /* start */
        //   222: istore          7
        //   224: new             Lkotlin/ranges/IntRange;
        //   227: dup            
        //   228: iload           7
        //   230: iload           end
        //   232: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   235: invokestatic    kotlin/text/StringsKt.substring:(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;
        //   238: astore          middle
        //   240: aload           middle
        //   242: checkcast       Ljava/lang/CharSequence;
        //   245: bipush          36
        //   247: iconst_0       
        //   248: iconst_2       
        //   249: aconst_null    
        //   250: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
        //   253: ifeq            357
        //   256: aload           middle
        //   258: checkcast       Ljava/lang/CharSequence;
        //   261: bipush          36
        //   263: iconst_0       
        //   264: iconst_0       
        //   265: bipush          6
        //   267: aconst_null    
        //   268: invokestatic    kotlin/text/StringsKt.lastIndexOf$default:(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
        //   271: istore          10
        //   273: iload           10
        //   275: istore          it
        //   277: aload           middle
        //   279: iconst_0       
        //   280: iload           it
        //   282: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //   285: invokestatic    kotlin/text/StringsKt.substring:(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;
        //   288: aload           middle
        //   290: astore          12
        //   292: iload           it
        //   294: iconst_1       
        //   295: iadd           
        //   296: istore          13
        //   298: astore          14
        //   300: aload           12
        //   302: dup            
        //   303: ifnonnull       316
        //   306: new             Lkotlin/TypeCastException;
        //   309: dup            
        //   310: ldc             "null cannot be cast to non-null type java.lang.String"
        //   312: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   315: athrow         
        //   316: iload           13
        //   318: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   321: dup            
        //   322: ldc             "(this as java.lang.String).substring(startIndex)"
        //   324: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   327: astore          15
        //   329: aload           14
        //   331: aload           15
        //   333: astore          12
        //   335: astore          14
        //   337: aload           12
        //   339: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //   342: istore          15
        //   344: aload           14
        //   346: iload           15
        //   348: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   351: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   354: goto            366
        //   357: aload           middle
        //   359: iconst_0       
        //   360: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   363: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   366: astore          9
        //   368: aload           9
        //   370: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   373: checkcast       Ljava/lang/String;
        //   376: astore          7
        //   378: aload           9
        //   380: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   383: checkcast       Ljava/lang/Number;
        //   386: invokevirtual   java/lang/Number.intValue:()I
        //   389: istore          meta
        //   391: aload_2         /* modId */
        //   392: astore          9
        //   394: aload           9
        //   396: invokevirtual   java/lang/String.hashCode:()I
        //   399: lookupswitch {
        //          90674946: 424
        //          1228016024: 437
        //          default: 486
        //        }
        //   424: aload           9
        //   426: ldc             "__ore"
        //   428: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   431: ifeq            486
        //   434: goto            450
        //   437: aload           9
        //   439: ldc             "__class"
        //   441: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   444: ifeq            486
        //   447: goto            467
        //   450: new             Lnet/modcrafters/mclib/ingredients/implementations/OreItemIngredient;
        //   453: dup            
        //   454: aload           path
        //   456: iload           quantity
        //   458: invokespecial   net/modcrafters/mclib/ingredients/implementations/OreItemIngredient.<init>:(Ljava/lang/String;I)V
        //   461: checkcast       Lnet/modcrafters/mclib/ingredients/IMachineIngredient;
        //   464: goto            503
        //   467: new             Lnet/modcrafters/mclib/ingredients/implementations/ClassItemIngredient;
        //   470: dup            
        //   471: aload           path
        //   473: iload           quantity
        //   475: iload           meta
        //   477: invokespecial   net/modcrafters/mclib/ingredients/implementations/ClassItemIngredient.<init>:(Ljava/lang/String;II)V
        //   480: checkcast       Lnet/modcrafters/mclib/ingredients/IMachineIngredient;
        //   483: goto            503
        //   486: new             Lnet/modcrafters/mclib/ingredients/implementations/RegistrationItemIngredient;
        //   489: dup            
        //   490: aload_2         /* modId */
        //   491: aload           path
        //   493: iload           quantity
        //   495: iload           meta
        //   497: invokespecial   net/modcrafters/mclib/ingredients/implementations/RegistrationItemIngredient.<init>:(Ljava/lang/String;Ljava/lang/String;II)V
        //   500: checkcast       Lnet/modcrafters/mclib/ingredients/IMachineIngredient;
        //   503: areturn        
        //    StackMapTable: 00 0D FB 00 40 48 07 00 47 FE 00 66 07 00 4D 01 07 00 47 4F 07 00 47 FF 00 7B 00 0F 07 00 02 07 00 4D 07 00 4D 01 01 01 07 00 4D 01 00 00 01 01 07 00 4D 01 07 00 4D 00 01 07 00 4D FF 00 28 00 08 07 00 02 07 00 4D 07 00 4D 01 01 01 07 00 4D 01 00 00 48 07 00 47 FF 00 39 00 0A 07 00 02 07 00 4D 07 00 4D 01 01 01 07 00 4D 07 00 4D 01 07 00 4D 00 00 0C 0C 10 12 50 07 00 87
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
    
    private IngredientFactory() {
    }
    
    static {
        INSTANCE = new IngredientFactory();
    }
}
