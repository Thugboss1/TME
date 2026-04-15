// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.localization;

import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.jvm.internal.StringCompanionObject;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a+\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r\u001a@\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0011\u001a;\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r\u001aP\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0015\u001aE\u0010\u0006\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r\u001aZ\u0010\u0006\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0017\u001a=\u0010\u0006\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r\u001a?\u0010\u0006\u001a\u00020\u00012\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r\u001a\u0016\u0010\u001c\u001a\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0016\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0016\u0010\u001c\u001a\u00020\u0001*\u00020\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u001e" }, d2 = { "localizeFluidAmount", "Lnet/minecraft/util/text/ITextComponent;", "amount", "", "format", "Lnet/minecraft/util/text/TextFormatting;", "localizeModString", "translationKey", "", "init", "Lkotlin/Function1;", "Lnet/ndrei/teslacorelib/localization/LocalizedModText;", "", "Lkotlin/ExtensionFunctionType;", "params", "", "", "(Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;", "modId", "guiPieceType", "key", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;", "mainKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;", "resource", "Lnet/minecraft/util/ResourceLocation;", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "makeTextComponent", "", "tesla-core-lib" })
public final class LocalizationKt
{
    @NotNull
    public static final ITextComponent localizeModString(@NotNull final BasicTeslaGuiContainer<?> container, @NotNull final String guiPieceType, @NotNull final String key, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)guiPieceType, "guiPieceType");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        final Block func_145838_q = ((SidedTileEntity)container.getEntity()).func_145838_q();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_145838_q, "container.entity.blockType");
        return localizeModString(func_145838_q.getRegistryName(), guiPieceType, key, init);
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@Nullable final ResourceLocation resource, @NotNull final String guiPieceType, @NotNull final String key, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)guiPieceType, "guiPieceType");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        ITextComponent textComponent;
        if (resource == null) {
            textComponent = localizeModString(key, new Object[0], init);
        }
        else {
            final String func_110624_b = resource.func_110624_b();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_110624_b, "resource.namespace");
            textComponent = localizeModString(func_110624_b, guiPieceType, key, init);
        }
        return textComponent;
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@NotNull final String modId, @NotNull final String guiPieceType, @NotNull final String key, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)guiPieceType, "guiPieceType");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return localizeModString(null, modId, guiPieceType, key, new Object[0], init);
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@NotNull final String modId, @NotNull final String guiPieceType, @NotNull final String key, @NotNull final Object[] params, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)guiPieceType, "guiPieceType");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)params, "params");
        return localizeModString(null, modId, guiPieceType, key, params, init);
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@Nullable final String mainKey, @NotNull final String modId, @NotNull final String guiPieceType, @NotNull final String key, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)guiPieceType, "guiPieceType");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return localizeModString(mainKey, modId, guiPieceType, key, new Object[0], init);
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@Nullable final String mainKey, @NotNull final String modId, @NotNull final String guiPieceType, @NotNull final String key, @NotNull final Object[] params, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "modId"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* guiPieceType */
        //     7: ldc             "guiPieceType"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* key */
        //    13: ldc             "key"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           params
        //    20: ldc             "params"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* mainKey */
        //    26: checkcast       Ljava/lang/CharSequence;
        //    29: astore          7
        //    31: aload           7
        //    33: ifnull          44
        //    36: aload           7
        //    38: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    41: ifeq            48
        //    44: iconst_1       
        //    45: goto            49
        //    48: iconst_0       
        //    49: ifeq            236
        //    52: aload_3         /* key */
        //    53: checkcast       Ljava/lang/CharSequence;
        //    56: bipush          58
        //    58: iconst_0       
        //    59: iconst_2       
        //    60: aconst_null    
        //    61: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
        //    64: ifeq            126
        //    67: aload_3         /* key */
        //    68: checkcast       Ljava/lang/CharSequence;
        //    71: iconst_2       
        //    72: iconst_0       
        //    73: iconst_1       
        //    74: newarray        C
        //    76: dup            
        //    77: iconst_0       
        //    78: bipush          58
        //    80: castore        
        //    81: astore          11
        //    83: istore          12
        //    85: istore          13
        //    87: aload           11
        //    89: iload           12
        //    91: iload           13
        //    93: iconst_2       
        //    94: aconst_null    
        //    95: invokestatic    kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
        //    98: astore          parts
        //   100: new             Lkotlin/Pair;
        //   103: dup            
        //   104: aload           parts
        //   106: iconst_1       
        //   107: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   112: aload           parts
        //   114: iconst_0       
        //   115: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   120: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   123: goto            135
        //   126: new             Lkotlin/Pair;
        //   129: dup            
        //   130: aload_3         /* key */
        //   131: aload_1         /* modId */
        //   132: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   135: astore          9
        //   137: aload           9
        //   139: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   142: checkcast       Ljava/lang/String;
        //   145: astore          7
        //   147: aload           9
        //   149: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   152: checkcast       Ljava/lang/String;
        //   155: astore          finalModId
        //   157: new             Ljava/lang/StringBuilder;
        //   160: dup            
        //   161: invokespecial   java/lang/StringBuilder.<init>:()V
        //   164: ldc             "gui."
        //   166: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   169: aload           finalModId
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: bipush          46
        //   176: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   179: aload_2         /* guiPieceType */
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   183: bipush          46
        //   185: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   188: aload           finalKey
        //   190: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   193: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   196: bipush          32
        //   198: bipush          95
        //   200: iconst_0       
        //   201: iconst_4       
        //   202: aconst_null    
        //   203: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //   206: astore          9
        //   208: aload           9
        //   210: dup            
        //   211: ifnonnull       224
        //   214: new             Lkotlin/TypeCastException;
        //   217: dup            
        //   218: ldc             "null cannot be cast to non-null type java.lang.String"
        //   220: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   223: athrow         
        //   224: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   227: dup            
        //   228: ldc             "(this as java.lang.String).toLowerCase()"
        //   230: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   233: goto            244
        //   236: aload_0         /* mainKey */
        //   237: dup            
        //   238: ifnonnull       244
        //   241: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   244: astore          translationKey
        //   246: aload           translationKey
        //   248: aload           params
        //   250: aload           init
        //   252: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   255: areturn        
        //    Signature:
        //  (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1<-Lnet/ndrei/teslacorelib/localization/LocalizedModText;Lkotlin/Unit;>;)Lnet/minecraft/util/text/ITextComponent;
        //    StackMapTable: 00 08 FD 00 2C 00 07 00 79 03 40 01 FB 00 4C 48 07 00 89 FF 00 58 00 0A 07 00 99 07 00 99 07 00 99 07 00 99 07 00 B9 07 00 58 00 07 00 99 07 00 99 07 00 99 00 01 07 00 99 FF 00 0B 00 08 07 00 99 07 00 99 07 00 99 07 00 99 07 00 B9 07 00 58 00 07 00 79 00 00 FF 00 07 00 08 07 00 99 07 00 99 07 00 99 07 00 99 07 00 B9 07 00 58 00 07 00 04 00 01 07 00 99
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
    public static final ITextComponent localizeModString(@NotNull final String translationKey, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)translationKey, "translationKey");
        return localizeModString(translationKey, new Object[0], init);
    }
    
    @NotNull
    public static final ITextComponent localizeModString(@NotNull final String translationKey, @NotNull final Object[] params, @Nullable final Function1<? super LocalizedModText, Unit> init) {
        Intrinsics.checkParameterIsNotNull((Object)translationKey, "translationKey");
        Intrinsics.checkParameterIsNotNull((Object)params, "params");
        final LocalizedModText result = new LocalizedModText(translationKey, Arrays.copyOf(params, params.length));
        if (init != null) {
            init.invoke((Object)result);
        }
        return result.getTextComponent();
    }
    
    @NotNull
    public static final ITextComponent makeTextComponent(@NotNull final String $receiver, @Nullable final TextFormatting format) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        final TextComponentString result = new TextComponentString($receiver);
        if (format != null) {
            final Style func_150256_b = result.func_150256_b();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_150256_b, "result.style");
            func_150256_b.func_150238_a(format);
        }
        return (ITextComponent)result;
    }
    
    @NotNull
    public static final ITextComponent makeTextComponent(final int $receiver, @Nullable final TextFormatting format) {
        final TextComponentString textComponentString = new(net.minecraft.util.text.TextComponentString.class)();
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String s = "%,d";
        final Object[] array = { $receiver };
        final TextComponentString textComponentString2 = textComponentString;
        final TextComponentString textComponentString3 = textComponentString;
        final String s2 = s;
        final Object[] array2 = array;
        final String format2 = String.format(s2, Arrays.copyOf(array2, array2.length));
        Intrinsics.checkExpressionValueIsNotNull((Object)format2, "java.lang.String.format(format, *args)");
        final String s3 = format2;
        final TextComponentString textComponentString4 = textComponentString3;
        new TextComponentString(s3);
        final TextComponentString result = textComponentString4;
        if (format != null) {
            final Style func_150256_b = result.func_150256_b();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_150256_b, "result.style");
            func_150256_b.func_150238_a(format);
        }
        return (ITextComponent)result;
    }
    
    @NotNull
    public static final ITextComponent makeTextComponent(final long $receiver, @Nullable final TextFormatting format) {
        final TextComponentString textComponentString = new(net.minecraft.util.text.TextComponentString.class)();
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String s = "%,d";
        final Object[] array = { $receiver };
        final TextComponentString textComponentString2 = textComponentString;
        final TextComponentString textComponentString3 = textComponentString;
        final String s2 = s;
        final Object[] array2 = array;
        final String format2 = String.format(s2, Arrays.copyOf(array2, array2.length));
        Intrinsics.checkExpressionValueIsNotNull((Object)format2, "java.lang.String.format(format, *args)");
        final String s3 = format2;
        final TextComponentString textComponentString4 = textComponentString3;
        new TextComponentString(s3);
        final TextComponentString result = textComponentString4;
        if (format != null) {
            final Style func_150256_b = result.func_150256_b();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_150256_b, "result.style");
            func_150256_b.func_150238_a(format);
        }
        return (ITextComponent)result;
    }
    
    @NotNull
    public static final ITextComponent localizeFluidAmount(final int amount, @Nullable final TextFormatting format) {
        return localizeModString("teslacorelib", "fluid tank", "fluid_amount_format", (Function1<? super LocalizedModText, Unit>)new LocalizationKt$localizeFluidAmount.LocalizationKt$localizeFluidAmount$1(format, amount));
    }
}
