// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.GlStateManager;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.EnumDyeColor;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J<\u0010\u0013\u001a\u00020\u00122\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u001e\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u001d2\u0006\u0010 \u001a\u00020\u0003H\u0014J$\u0010!\u001a\u00020\u00122\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/gui/LockedInventoryTogglePiece;", "Lnet/ndrei/teslacorelib/gui/ToggleButtonPiece;", "left", "", "top", "entity", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "color", "Lnet/minecraft/item/EnumDyeColor;", "(IILnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraft/item/EnumDyeColor;)V", "getColor", "()Lnet/minecraft/item/EnumDyeColor;", "currentState", "getCurrentState", "()I", "getEntity", "()Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "clicked", "", "drawBackgroundLayer", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "getStateToolTip", "", "", "kotlin.jvm.PlatformType", "state", "renderState", "box", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "tesla-core-lib" })
public final class LockedInventoryTogglePiece extends ToggleButtonPiece
{
    @NotNull
    private final SidedTileEntity entity;
    @NotNull
    private final EnumDyeColor color;
    
    @Override
    protected int getCurrentState() {
        return Intrinsics.areEqual((Object)this.entity.getInventoryLockState(this.color), (Object)true) ? 0 : 1;
    }
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        container.bindDefaultTexture();
        container.drawTexturedRect(this.getLeft(), this.getTop(), 110, 210, 14, 14);
        if (super.isInside(container, mouseX, mouseY)) {
            container.drawFilledRect(container.getGuiLeft() + this.getLeft() + 1, container.getGuiTop() + this.getTop() + 1, this.getWidth() - 2, this.getHeight() - 2, 1124073471);
        }
    }
    
    @Override
    protected void renderState(@NotNull final BasicTeslaGuiContainer<?> container, final int state, @NotNull final BoundingRectangle box) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)box, "box");
        container.bindDefaultTexture();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
        container.func_73729_b(box.getLeft(), box.getTop(), 199 + state % 2 * 18, 227, 14, 14);
        GlStateManager.func_179084_k();
    }
    
    @NotNull
    @Override
    protected List<String> getStateToolTip(final int state) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: iconst_2       
        //     5: invokespecial   kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //     8: dup            
        //     9: iload_1         /* state */
        //    10: tableswitch {
        //                0: 32
        //                1: 53
        //          default: 74
        //        }
        //    32: ldc             "teslacorelib"
        //    34: ldc             "lockable inventory"
        //    36: ldc             "Unlock Inventory"
        //    38: aconst_null    
        //    39: bipush          8
        //    41: aconst_null    
        //    42: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lnet/minecraft/util/text/ITextComponent;
        //    45: invokeinterface net/minecraft/util/text/ITextComponent.func_150254_d:()Ljava/lang/String;
        //    50: goto            76
        //    53: ldc             "teslacorelib"
        //    55: ldc             "lockable inventory"
        //    57: ldc             "Lock Inventory"
        //    59: aconst_null    
        //    60: bipush          8
        //    62: aconst_null    
        //    63: invokestatic    net/ndrei/teslacorelib/localization/LocalizationKt.localizeModString$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lnet/minecraft/util/text/ITextComponent;
        //    66: invokeinterface net/minecraft/util/text/ITextComponent.func_150254_d:()Ljava/lang/String;
        //    71: goto            76
        //    74: ldc             "???"
        //    76: invokevirtual   kotlin/jvm/internal/SpreadBuilder.add:(Ljava/lang/Object;)V
        //    79: dup            
        //    80: aload_0         /* this */
        //    81: iload_1         /* state */
        //    82: invokespecial   net/ndrei/teslacorelib/gui/ToggleButtonPiece.getStateToolTip:(I)Ljava/util/List;
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore_2       
        //    89: astore          6
        //    91: astore          5
        //    93: aload_2         /* $receiver$iv */
        //    94: dup            
        //    95: ifnonnull       108
        //    98: new             Lkotlin/TypeCastException;
        //   101: dup            
        //   102: ldc             "null cannot be cast to non-null type java.util.Collection<T>"
        //   104: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   107: athrow         
        //   108: astore_3        /* thisCollection$iv */
        //   109: aload_3         /* thisCollection$iv */
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/String;
        //   114: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   119: dup            
        //   120: ifnonnull       133
        //   123: new             Lkotlin/TypeCastException;
        //   126: dup            
        //   127: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   129: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   132: athrow         
        //   133: astore          7
        //   135: aload           5
        //   137: aload           6
        //   139: aload           7
        //   141: invokevirtual   kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //   144: dup            
        //   145: invokevirtual   kotlin/jvm/internal/SpreadBuilder.size:()I
        //   148: anewarray       Ljava/lang/String;
        //   151: invokevirtual   kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   154: checkcast       [Ljava/lang/String;
        //   157: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   160: areturn        
        //    Signature:
        //  (I)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 06 FF 00 20 00 02 07 00 02 01 00 02 07 00 9A 07 00 9A FF 00 14 00 02 07 00 02 01 00 02 07 00 9A 07 00 9A FF 00 14 00 02 07 00 02 01 00 02 07 00 9A 07 00 9A FF 00 01 00 02 07 00 02 01 00 03 07 00 9A 07 00 9A 07 00 B6 FF 00 1F 00 07 07 00 02 01 07 00 BE 00 00 07 00 9A 07 00 9A 00 01 07 00 BE FF 00 18 00 07 07 00 02 01 07 00 BE 07 00 BE 00 07 00 9A 07 00 9A 00 01 07 00 CD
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
    protected void clicked() {
        this.entity.toggleInventoryLock(this.color);
    }
    
    @NotNull
    public final SidedTileEntity getEntity() {
        return this.entity;
    }
    
    @NotNull
    public final EnumDyeColor getColor() {
        return this.color;
    }
    
    public LockedInventoryTogglePiece(final int left, final int top, @NotNull final SidedTileEntity entity, @NotNull final EnumDyeColor color) {
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        super(left, top, 14, 14, 0, 16, null);
        this.entity = entity;
        this.color = color;
    }
}
