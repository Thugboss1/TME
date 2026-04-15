// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ<\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0017R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lnet/ndrei/teslacorelib/gui/TiledRenderedGuiPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "tileWidth", "tileHeight", "horizontalTiles", "verticalTiles", "texture", "Lnet/minecraft/util/ResourceLocation;", "textureX", "textureY", "tint", "Lnet/minecraft/item/EnumDyeColor;", "(IIIIIILnet/minecraft/util/ResourceLocation;IILnet/minecraft/item/EnumDyeColor;)V", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "tesla-core-lib" })
public final class TiledRenderedGuiPiece extends BasicContainerGuiPiece
{
    private final int tileWidth;
    private final int tileHeight;
    private final int horizontalTiles;
    private final int verticalTiles;
    private final ResourceLocation texture;
    private final int textureX;
    private final int textureY;
    private final EnumDyeColor tint;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.texture:Lnet/minecraft/util/ResourceLocation;
        //    10: ifnull          143
        //    13: aload_1         /* container */
        //    14: getfield        net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.field_146297_k:Lnet/minecraft/client/Minecraft;
        //    17: dup            
        //    18: ldc             "container.mc"
        //    20: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    23: invokevirtual   net/minecraft/client/Minecraft.func_110434_K:()Lnet/minecraft/client/renderer/texture/TextureManager;
        //    26: aload_0         /* this */
        //    27: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.texture:Lnet/minecraft/util/ResourceLocation;
        //    30: invokevirtual   net/minecraft/client/renderer/texture/TextureManager.func_110577_a:(Lnet/minecraft/util/ResourceLocation;)V
        //    33: iconst_0       
        //    34: istore          7
        //    36: aload_0         /* this */
        //    37: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.horizontalTiles:I
        //    40: iconst_1       
        //    41: isub           
        //    42: istore          8
        //    44: iload           7
        //    46: iload           8
        //    48: if_icmpgt       143
        //    51: iconst_0       
        //    52: istore          9
        //    54: aload_0         /* this */
        //    55: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.verticalTiles:I
        //    58: iconst_1       
        //    59: isub           
        //    60: istore          10
        //    62: iload           9
        //    64: iload           10
        //    66: if_icmpgt       130
        //    69: aload_1         /* container */
        //    70: iload_2         /* guiX */
        //    71: aload_0         /* this */
        //    72: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getLeft:()I
        //    75: iadd           
        //    76: iload           x
        //    78: aload_0         /* this */
        //    79: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tileWidth:I
        //    82: imul           
        //    83: iadd           
        //    84: iload_3         /* guiY */
        //    85: aload_0         /* this */
        //    86: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getTop:()I
        //    89: iadd           
        //    90: iload           y
        //    92: aload_0         /* this */
        //    93: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tileHeight:I
        //    96: imul           
        //    97: iadd           
        //    98: aload_0         /* this */
        //    99: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.textureX:I
        //   102: aload_0         /* this */
        //   103: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.textureY:I
        //   106: aload_0         /* this */
        //   107: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tileWidth:I
        //   110: aload_0         /* this */
        //   111: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tileHeight:I
        //   114: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.func_73729_b:(IIIIII)V
        //   117: iload           y
        //   119: iload           10
        //   121: if_icmpeq       130
        //   124: iinc            y, 1
        //   127: goto            69
        //   130: iload           x
        //   132: iload           8
        //   134: if_icmpeq       143
        //   137: iinc            x, 1
        //   140: goto            51
        //   143: aload_0         /* this */
        //   144: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tint:Lnet/minecraft/item/EnumDyeColor;
        //   147: ifnull          184
        //   150: aload_1         /* container */
        //   151: iload_2         /* guiX */
        //   152: aload_0         /* this */
        //   153: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getLeft:()I
        //   156: iadd           
        //   157: iload_3         /* guiY */
        //   158: aload_0         /* this */
        //   159: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getTop:()I
        //   162: iadd           
        //   163: aload_0         /* this */
        //   164: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getWidth:()I
        //   167: aload_0         /* this */
        //   168: invokevirtual   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.getHeight:()I
        //   171: ldc             603979776
        //   173: aload_0         /* this */
        //   174: getfield        net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.tint:Lnet/minecraft/item/EnumDyeColor;
        //   177: invokevirtual   net/minecraft/item/EnumDyeColor.func_193350_e:()I
        //   180: iadd           
        //   181: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.drawFilledRect:(IIIII)V
        //   184: return         
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;IIFII)V
        //    StackMapTable: 00 05 FD 00 33 01 01 FD 00 11 01 01 3C FF 00 0C 00 07 07 00 02 07 00 3B 01 01 02 01 01 00 00 28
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
    
    public TiledRenderedGuiPiece(final int left, final int top, final int tileWidth, final int tileHeight, final int horizontalTiles, final int verticalTiles, @Nullable final ResourceLocation texture, final int textureX, final int textureY, @Nullable final EnumDyeColor tint) {
        super(left, top, tileWidth * horizontalTiles, tileHeight * verticalTiles);
        this.tileWidth = tileWidth;
        this.tileHeight = tileHeight;
        this.horizontalTiles = horizontalTiles;
        this.verticalTiles = verticalTiles;
        this.texture = texture;
        this.textureX = textureX;
        this.textureY = textureY;
        this.tint = tint;
    }
}
