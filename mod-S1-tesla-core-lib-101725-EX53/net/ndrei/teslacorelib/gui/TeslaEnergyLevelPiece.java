// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.minecraft.client.gui.inventory.GuiContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.config.TeslaCoreLibConfig;
import net.ndrei.teslacorelib.inventory.EnergyStorage;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J<\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J4\u0010\u0016\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J,\u0010\u0017\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "energyStorage", "Lnet/ndrei/teslacorelib/inventory/EnergyStorage;", "(IILnet/ndrei/teslacorelib/inventory/EnergyStorage;)V", "displayType", "Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "getDisplayType", "()Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundTopLayer", "mouseClicked", "mouseButton", "tesla-core-lib" })
public final class TeslaEnergyLevelPiece extends BasicContainerGuiPiece
{
    private final EnergyStorage energyStorage;
    
    private final EnergyDisplayType getDisplayType() {
        return TeslaCoreLibConfig.INSTANCE.getEnergyDisplay();
    }
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        BasicTeslaGuiContainer.Companion.bindDefaultTexture(container);
        container.drawTexturedRect(this.getLeft(), this.getTop(), 1, 189, this.getWidth(), this.getHeight());
        container.drawTexturedRect(this.getLeft() + 2, this.getTop() + 2, 20, 191, this.getWidth() - 4, this.getHeight() - 4);
        if (this.energyStorage != null) {
            final long stored = this.getDisplayType().fromTesla(this.energyStorage.getStored());
            final long capacity = this.getDisplayType().fromTesla(this.energyStorage.getCapacity());
            final int power = (int)(stored * this.getDisplayType().getFullIcon().getHeight() / capacity);
            container.drawTexturedRect(this.getLeft() + 3, this.getTop() + 3, this.getDisplayType().getEmptyIcon().getLeft(), this.getDisplayType().getEmptyIcon().getTop(), this.getDisplayType().getEmptyIcon().getWidth(), this.getDisplayType().getEmptyIcon().getHeight());
            container.drawTexturedRect(this.getLeft() + 3, this.getTop() + 3 + this.getDisplayType().getFullIcon().getHeight() - power, this.getDisplayType().getFullIcon().getLeft(), this.getDisplayType().getFullIcon().getTop() + this.getDisplayType().getFullIcon().getHeight() - power, this.getDisplayType().getFullIcon().getWidth(), power);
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
        //    15: ifeq            252
        //    18: aload_0         /* this */
        //    19: getfield        net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece.energyStorage:Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //    22: ifnull          252
        //    25: aload_0         /* this */
        //    26: getfield        net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece.energyStorage:Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //    29: invokevirtual   net/ndrei/teslacorelib/inventory/EnergyStorage.getLastTickEnergy:()J
        //    32: lstore          tick
        //    34: aload_0         /* this */
        //    35: getfield        net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece.energyStorage:Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //    38: invokevirtual   net/ndrei/teslacorelib/inventory/EnergyStorage.getAverageEnergyPerTick:()J
        //    41: lstore          average
        //    43: iconst_4       
        //    44: anewarray       Lnet/minecraft/util/text/ITextComponent;
        //    47: dup            
        //    48: iconst_0       
        //    49: ldc             "teslacorelib"
        //    51: ldc             "energy"
        //    53: ldc             "stored energy"
        //    55: getstatic       net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$1.INSTANCE:Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$1;
        //    58: checkcast       Lkotlin/jvm/functions/Function1;
        //    61: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //    64: aastore        
        //    65: dup            
        //    66: iconst_1       
        //    67: ldc             "teslacorelib"
        //    69: ldc             "energy"
        //    71: ldc             "stored line 1"
        //    73: new             Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$2;
        //    76: dup            
        //    77: aload_0         /* this */
        //    78: invokespecial   net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$2.<init>:(Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece;)V
        //    81: checkcast       Lkotlin/jvm/functions/Function1;
        //    84: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //    87: aastore        
        //    88: dup            
        //    89: iconst_2       
        //    90: ldc             "teslacorelib"
        //    92: ldc             "energy"
        //    94: ldc             "stored line 2"
        //    96: new             Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$3;
        //    99: dup            
        //   100: aload_0         /* this */
        //   101: invokespecial   net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$3.<init>:(Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece;)V
        //   104: checkcast       Lkotlin/jvm/functions/Function1;
        //   107: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   110: aastore        
        //   111: dup            
        //   112: iconst_3       
        //   113: ldc             "teslacorelib"
        //   115: ldc             "energy"
        //   117: ldc             "statistic"
        //   119: new             Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$4;
        //   122: dup            
        //   123: aload_0         /* this */
        //   124: lload           average
        //   126: lload           tick
        //   128: invokespecial   net/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece$drawForegroundTopLayer$lines$4.<init>:(Lnet/ndrei/teslacorelib/gui/TeslaEnergyLevelPiece;JJ)V
        //   131: checkcast       Lkotlin/jvm/functions/Function1;
        //   134: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lnet/minecraft/util/text/ITextComponent;
        //   137: aastore        
        //   138: invokestatic    kotlin/collections/CollectionsKt.mutableListOf:([Ljava/lang/Object;)Ljava/util/List;
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: astore          11
        //   146: nop            
        //   147: aload           $receiver$iv
        //   149: astore          12
        //   151: new             Ljava/util/ArrayList;
        //   154: dup            
        //   155: aload           $receiver$iv
        //   157: bipush          10
        //   159: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   162: invokespecial   java/util/ArrayList.<init>:(I)V
        //   165: checkcast       Ljava/util/Collection;
        //   168: astore          destination$iv$iv
        //   170: aload           $receiver$iv$iv
        //   172: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   177: astore          14
        //   179: aload           14
        //   181: invokeinterface java/util/Iterator.hasNext:()Z
        //   186: ifeq            231
        //   189: aload           14
        //   191: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   196: astore          item$iv$iv
        //   198: aload           destination$iv$iv
        //   200: aload           item$iv$iv
        //   202: checkcast       Lnet/minecraft/util/text/ITextComponent;
        //   205: astore          16
        //   207: astore          20
        //   209: aload           it
        //   211: invokeinterface net/minecraft/util/text/ITextComponent.func_150254_d:()Ljava/lang/String;
        //   216: astore          21
        //   218: aload           20
        //   220: aload           21
        //   222: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   227: pop            
        //   228: goto            179
        //   231: aload           destination$iv$iv
        //   233: checkcast       Ljava/util/List;
        //   236: astore          lines
        //   238: aload_1         /* container */
        //   239: aload           lines
        //   241: iload           mouseX
        //   243: iload_2         /* guiX */
        //   244: isub           
        //   245: iload           mouseY
        //   247: iload_3         /* guiY */
        //   248: isub           
        //   249: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.drawTooltip:(Ljava/util/List;II)V
        //   252: return         
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;IIII)V
        //    StackMapTable: 00 03 FF 00 B3 00 0D 07 00 02 07 00 45 01 01 01 01 04 04 00 07 00 BC 07 00 BC 07 00 C7 07 00 CD 00 00 33 FF 00 14 00 06 07 00 02 07 00 45 01 01 01 01 00 00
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
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        super.mouseClicked(container, mouseX, mouseY, mouseButton);
        if (this.isInside(container, mouseX, mouseY) && TeslaCoreLibConfig.INSTANCE.getFlag("allowChangeEnergyDisplay")) {
            TeslaCoreLibConfig.INSTANCE.setEnergyDisplay(EnergyDisplayType.values()[(TeslaCoreLibConfig.INSTANCE.getEnergyDisplay().ordinal() + 1) % EnergyDisplayType.values().length]);
        }
    }
    
    public TeslaEnergyLevelPiece(final int left, final int top, @Nullable final EnergyStorage energyStorage) {
        super(left, top, 18, 54);
        this.energyStorage = energyStorage;
    }
}
