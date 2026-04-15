// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.config.TeslaCoreLibConfig;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J<\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J4\u0010\u0016\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "provider", "Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;", "left", "", "top", "(Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;II)V", "displayType", "Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "getDisplayType", "()Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundTopLayer", "tesla-core-lib" })
public final class WorkEnergyIndicatorPiece extends BasicContainerGuiPiece
{
    private final IWorkEnergyProvider provider;
    
    private final EnergyDisplayType getDisplayType() {
        return TeslaCoreLibConfig.INSTANCE.getEnergyDisplay();
    }
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        container.bindDefaultTexture();
        container.func_73729_b(guiX + this.getLeft(), guiY + this.getTop(), 1, 245, this.getWidth(), this.getHeight());
        if (this.provider != null) {
            final float percent = this.provider.getWorkEnergyStored() / (float)this.provider.getWorkEnergyCapacity();
            final int width = Math.max(0, Math.min(this.getWidth() - 2, Math.round((this.getWidth() - 2) * percent)));
            if (width > 0) {
                container.func_73729_b(guiX + this.getLeft() + 1, guiY + this.getTop() + 1, this.getDisplayType().getWorkIcon().getLeft(), this.getDisplayType().getWorkIcon().getTop(), width, this.getHeight() - 2);
            }
        }
    }
    
    @Override
    public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* container */
        //     8: iload           mouseX
        //    10: iload           mouseY
        //    12: invokespecial   net/ndrei/teslacorelib/gui/BasicContainerGuiPiece.isInside:(Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;II)Z
        //    15: ifeq            280
        //    18: aload_0         /* this */
        //    19: getfield        net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece.provider:Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;
        //    22: ifnull          280
        //    25: aload_0         /* this */
        //    26: invokespecial   net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece.getDisplayType:()Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;
        //    29: astore          energySystem
        //    31: aload_0         /* this */
        //    32: getfield        net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece.provider:Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;
        //    35: invokeinterface net/ndrei/teslacorelib/gui/IWorkEnergyProvider.getHasWorkBuffer:()Z
        //    40: ifeq            144
        //    43: iconst_4       
        //    44: anewarray       Lnet/minecraft/util/text/ITextComponent;
        //    47: dup            
        //    48: iconst_0       
        //    49: ldc             "teslacorelib"
        //    51: ldc             "work energy"
        //    53: ldc             "work energy buffer"
        //    55: getstatic       net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$1.INSTANCE:Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$1;
        //    58: checkcast       Lkotlin/jvm/functions/Function1;
        //    61: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //    64: aastore        
        //    65: dup            
        //    66: iconst_1       
        //    67: ldc             "teslacorelib"
        //    69: ldc             "work energy"
        //    71: ldc             "work energy line 1"
        //    73: new             Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$2;
        //    76: dup            
        //    77: aload_0         /* this */
        //    78: aload           energySystem
        //    80: invokespecial   net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$2.<init>:(Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece;Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;)V
        //    83: checkcast       Lkotlin/jvm/functions/Function1;
        //    86: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //    89: aastore        
        //    90: dup            
        //    91: iconst_2       
        //    92: ldc             "teslacorelib"
        //    94: ldc             "work energy"
        //    96: ldc             "work energy line 2"
        //    98: new             Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$3;
        //   101: dup            
        //   102: aload_0         /* this */
        //   103: aload           energySystem
        //   105: invokespecial   net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$3.<init>:(Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece;Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;)V
        //   108: checkcast       Lkotlin/jvm/functions/Function1;
        //   111: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   114: aastore        
        //   115: dup            
        //   116: iconst_3       
        //   117: ldc             "teslacorelib"
        //   119: ldc             "work energy"
        //   121: ldc             "work energy line 3"
        //   123: new             Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$4;
        //   126: dup            
        //   127: aload_0         /* this */
        //   128: invokespecial   net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$4.<init>:(Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece;)V
        //   131: checkcast       Lkotlin/jvm/functions/Function1;
        //   134: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   137: aastore        
        //   138: invokestatic    kotlin/collections/CollectionsKt.mutableListOf:([Ljava/lang/Object;)Ljava/util/List;
        //   141: goto            169
        //   144: iconst_1       
        //   145: anewarray       Lnet/minecraft/util/text/ITextComponent;
        //   148: dup            
        //   149: iconst_0       
        //   150: ldc             "teslacorelib"
        //   152: ldc             "work energy"
        //   154: ldc             "waiting for work"
        //   156: getstatic       net/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$5.INSTANCE:Lnet/ndrei/teslacorelib/gui/WorkEnergyIndicatorPiece$drawForegroundTopLayer$lines$5;
        //   159: checkcast       Lkotlin/jvm/functions/Function1;
        //   162: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   165: aastore        
        //   166: invokestatic    kotlin/collections/CollectionsKt.mutableListOf:([Ljava/lang/Object;)Ljava/util/List;
        //   169: checkcast       Ljava/lang/Iterable;
        //   172: astore          8
        //   174: nop            
        //   175: aload           $receiver$iv
        //   177: astore          9
        //   179: new             Ljava/util/ArrayList;
        //   182: dup            
        //   183: aload           $receiver$iv
        //   185: bipush          10
        //   187: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   190: invokespecial   java/util/ArrayList.<init>:(I)V
        //   193: checkcast       Ljava/util/Collection;
        //   196: astore          destination$iv$iv
        //   198: aload           $receiver$iv$iv
        //   200: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   205: astore          11
        //   207: aload           11
        //   209: invokeinterface java/util/Iterator.hasNext:()Z
        //   214: ifeq            259
        //   217: aload           11
        //   219: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   224: astore          item$iv$iv
        //   226: aload           destination$iv$iv
        //   228: aload           item$iv$iv
        //   230: checkcast       Lnet/minecraft/util/text/ITextComponent;
        //   233: astore          13
        //   235: astore          17
        //   237: aload           it
        //   239: invokeinterface net/minecraft/util/text/ITextComponent.func_150254_d:()Ljava/lang/String;
        //   244: astore          18
        //   246: aload           17
        //   248: aload           18
        //   250: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   255: pop            
        //   256: goto            207
        //   259: aload           destination$iv$iv
        //   261: checkcast       Ljava/util/List;
        //   264: astore          lines
        //   266: aload_1         /* container */
        //   267: aload           lines
        //   269: iload           mouseX
        //   271: iload_2         /* guiX */
        //   272: isub           
        //   273: iload           mouseY
        //   275: iload_3         /* guiY */
        //   276: isub           
        //   277: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.drawTooltip:(Ljava/util/List;II)V
        //   280: return         
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;IIII)V
        //    StackMapTable: 00 05 FC 00 90 07 00 76 58 07 00 B9 FF 00 25 00 0C 07 00 02 07 00 45 01 01 01 01 07 00 76 00 07 00 BB 07 00 BB 07 00 C6 07 00 CC 00 00 33 FF 00 14 00 06 07 00 02 07 00 45 01 01 01 01 00 00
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
    
    public WorkEnergyIndicatorPiece(@Nullable final IWorkEnergyProvider provider, final int left, final int top) {
        super(left, top, 36, 4);
        this.provider = provider;
    }
}
