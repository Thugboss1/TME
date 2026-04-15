// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J<\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/gui/PlayerInventoryBackground;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "width", "height", "(IIII)V", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "tesla-core-lib" })
public final class PlayerInventoryBackground extends BasicContainerGuiPiece
{
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* container */
        //     7: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.getTeslaContainer:()Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;
        //    10: astore          slots
        //    12: aload           slots
        //    14: ifnull          25
        //    17: aload           slots
        //    19: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.hasPlayerInventory:()Z
        //    22: ifne            26
        //    25: return         
        //    26: aload_1         /* container */
        //    27: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.bindDefaultTexture:()V
        //    30: iconst_0       
        //    31: istore          topOffset
        //    33: iconst_0       
        //    34: istore          9
        //    36: iconst_2       
        //    37: istore          10
        //    39: iload           9
        //    41: iload           10
        //    43: if_icmpgt       117
        //    46: aload_1         /* container */
        //    47: iload_2         /* guiX */
        //    48: aload_0         /* this */
        //    49: invokevirtual   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.getLeft:()I
        //    52: iadd           
        //    53: iload_3         /* guiY */
        //    54: aload_0         /* this */
        //    55: invokevirtual   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.getTop:()I
        //    58: iadd           
        //    59: iload           topOffset
        //    61: iadd           
        //    62: bipush          7
        //    64: sipush          159
        //    67: aload_0         /* this */
        //    68: invokevirtual   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.getWidth:()I
        //    71: sipush          162
        //    74: invokestatic    java/lang/Math.min:(II)I
        //    77: aload_0         /* this */
        //    78: invokevirtual   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.getHeight:()I
        //    81: iload           topOffset
        //    83: isub           
        //    84: bipush          18
        //    86: invokestatic    java/lang/Math.min:(II)I
        //    89: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.func_73729_b:(IIIIII)V
        //    92: iload           topOffset
        //    94: bipush          18
        //    96: iadd           
        //    97: istore          topOffset
        //    99: iload           topOffset
        //   101: aload_0         /* this */
        //   102: invokevirtual   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.getHeight:()I
        //   105: if_icmple       111
        //   108: goto            117
        //   111: iinc            i, 1
        //   114: goto            39
        //   117: return         
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;IIFII)V
        //    StackMapTable: 00 05 FC 00 19 07 00 32 00 FE 00 0C 01 01 01 FB 00 47 05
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
    
    public PlayerInventoryBackground(final int left, final int top, final int width, final int height) {
        super(left, top, width, height);
    }
}
