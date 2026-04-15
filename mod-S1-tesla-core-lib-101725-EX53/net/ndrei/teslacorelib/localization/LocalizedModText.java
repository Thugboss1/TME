// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.localization;

import java.util.ArrayList;
import net.minecraft.util.text.TextComponentString;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\"\u00020\u0001¢\u0006\u0002\u0010\u0006J\r\u0010\u0010\u001a\u00020\u0011*\u00020\u0003H\u0086\u0002J\r\u0010\u0010\u001a\u00020\u0011*\u00020\tH\u0086\u0002J\r\u0010\u0010\u001a\u00020\u0011*\u00020\u000bH\u0086\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/localization/LocalizedModText;", "", "key", "", "params", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "args", "", "Lnet/minecraft/util/text/ITextComponent;", "cachedFormat", "Lnet/minecraft/util/text/TextFormatting;", "[Ljava/lang/Object;", "textComponent", "getTextComponent", "()Lnet/minecraft/util/text/ITextComponent;", "unaryPlus", "", "tesla-core-lib" })
public final class LocalizedModText
{
    private final List<ITextComponent> args;
    private TextFormatting cachedFormat;
    private final String key;
    private final Object[] params;
    
    public final void unaryPlus(@NotNull final ITextComponent $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        this.args.add($receiver);
    }
    
    public final void unaryPlus(@NotNull final TextFormatting $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        this.cachedFormat = $receiver;
    }
    
    public final void unaryPlus(@NotNull final String $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        this.args.add((ITextComponent)new TextComponentString($receiver));
    }
    
    @NotNull
    public final ITextComponent getTextComponent() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this */
        //     5: getfield        net/ndrei/teslacorelib/localization/LocalizedModText.key:Ljava/lang/String;
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/localization/LocalizedModText.params:[Ljava/lang/Object;
        //    12: invokestatic    kotlin/collections/ArraysKt.toMutableList:([Ljava/lang/Object;)Ljava/util/List;
        //    15: astore_1       
        //    16: astore          6
        //    18: astore          5
        //    20: astore          4
        //    22: aload_1        
        //    23: astore_2        /* it */
        //    24: aload_2         /* it */
        //    25: aload_0         /* this */
        //    26: getfield        net/ndrei/teslacorelib/localization/LocalizedModText.args:Ljava/util/List;
        //    29: checkcast       Ljava/util/Collection;
        //    32: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //    37: pop            
        //    38: aload_1        
        //    39: astore          7
        //    41: aload           4
        //    43: aload           5
        //    45: aload           6
        //    47: aload           7
        //    49: checkcast       Ljava/util/Collection;
        //    52: astore_1       
        //    53: astore          6
        //    55: astore          5
        //    57: astore          4
        //    59: aload_1         /* $receiver$iv */
        //    60: dup            
        //    61: ifnonnull       74
        //    64: new             Lkotlin/TypeCastException;
        //    67: dup            
        //    68: ldc             "null cannot be cast to non-null type java.util.Collection<T>"
        //    70: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    73: athrow         
        //    74: astore_2        /* thisCollection$iv */
        //    75: aload_2         /* thisCollection$iv */
        //    76: iconst_0       
        //    77: anewarray       Ljava/lang/Object;
        //    80: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    85: dup            
        //    86: ifnonnull       99
        //    89: new             Lkotlin/TypeCastException;
        //    92: dup            
        //    93: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //    95: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    98: athrow         
        //    99: astore          7
        //   101: aload           4
        //   103: aload           5
        //   105: aload           6
        //   107: aload           7
        //   109: dup            
        //   110: arraylength    
        //   111: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   114: invokespecial   net/minecraft/util/text/TextComponentTranslation.<init>:(Ljava/lang/String;[Ljava/lang/Object;)V
        //   117: astore_1       
        //   118: aload_1        
        //   119: astore_2        /* it */
        //   120: aload_0         /* this */
        //   121: getfield        net/ndrei/teslacorelib/localization/LocalizedModText.cachedFormat:Lnet/minecraft/util/text/TextFormatting;
        //   124: ifnull          145
        //   127: aload_2         /* it */
        //   128: invokevirtual   net/minecraft/util/text/TextComponentTranslation.func_150256_b:()Lnet/minecraft/util/text/Style;
        //   131: dup            
        //   132: ldc             "it.style"
        //   134: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   137: aload_0         /* this */
        //   138: getfield        net/ndrei/teslacorelib/localization/LocalizedModText.cachedFormat:Lnet/minecraft/util/text/TextFormatting;
        //   141: invokevirtual   net/minecraft/util/text/Style.func_150238_a:(Lnet/minecraft/util/text/TextFormatting;)Lnet/minecraft/util/text/Style;
        //   144: pop            
        //   145: nop            
        //   146: aload_1        
        //   147: checkcast       Lnet/minecraft/util/text/ITextComponent;
        //   150: areturn        
        //    StackMapTable: 00 03 FF 00 4A 00 08 07 00 02 07 00 4C 07 00 30 00 08 00 00 08 00 00 07 00 57 07 00 30 00 01 07 00 4C FF 00 18 00 08 07 00 02 07 00 4C 07 00 4C 00 08 00 00 08 00 00 07 00 57 07 00 30 00 01 07 00 5E FF 00 2D 00 08 07 00 02 07 00 40 07 00 40 00 07 00 40 07 00 40 07 00 57 07 00 5E 00 00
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
    
    public LocalizedModText(@NotNull final String key, @NotNull final Object... params) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)params, "params");
        this.key = key;
        this.params = params;
        this.args = new ArrayList<ITextComponent>();
    }
}
