// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J<\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;", "Lnet/ndrei/teslacorelib/gui/ToggleButtonPiece;", "topIndex", "", "(I)V", "getTopIndex", "()I", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "updateTop", "top", "Companion", "tesla-core-lib" })
public abstract class SideDrawerPiece extends ToggleButtonPiece
{
    private final int topIndex;
    public static final Companion Companion;
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        container.bindDefaultTexture();
        container.func_73729_b(guiX + this.getLeft(), guiY + this.getTop(), 200, this.isInside(container, mouseX, mouseY) ? 211 : 197, this.getWidth(), this.getHeight());
    }
    
    public final void updateTop(final int top) {
        this.setTop(top);
    }
    
    public final int getTopIndex() {
        return this.topIndex;
    }
    
    public SideDrawerPiece(final int topIndex) {
        super(-12, 5 + topIndex * 14, 14, 14, 0, 16, null);
        this.topIndex = topIndex;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/gui/SideDrawerPiece$Companion;", "", "()V", "findFreeSpot", "", "pieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "tesla-core-lib" })
    public static final class Companion
    {
        public final int findFreeSpot(@NotNull final List<? extends IGuiContainerPiece> pieces) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "pieces"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_1         /* pieces */
            //     7: checkcast       Ljava/lang/Iterable;
            //    10: astore_2        /* $receiver$iv */
            //    11: aload_2         /* $receiver$iv */
            //    12: astore_3       
            //    13: new             Ljava/util/ArrayList;
            //    16: dup            
            //    17: aload_2         /* $receiver$iv */
            //    18: bipush          10
            //    20: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    23: invokespecial   java/util/ArrayList.<init>:(I)V
            //    26: checkcast       Ljava/util/Collection;
            //    29: astore          destination$iv$iv
            //    31: aload_3         /* $receiver$iv$iv */
            //    32: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    37: astore          5
            //    39: aload           5
            //    41: invokeinterface java/util/Iterator.hasNext:()Z
            //    46: ifeq            113
            //    49: aload           5
            //    51: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    56: astore          item$iv$iv
            //    58: aload           destination$iv$iv
            //    60: aload           item$iv$iv
            //    62: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;
            //    65: astore          7
            //    67: astore          11
            //    69: aload           it
            //    71: dup            
            //    72: instanceof      Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
            //    75: ifne            80
            //    78: pop            
            //    79: aconst_null    
            //    80: checkcast       Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
            //    83: dup            
            //    84: ifnull          93
            //    87: invokevirtual   net/ndrei/teslacorelib/gui/SideDrawerPiece.getTopIndex:()I
            //    90: goto            95
            //    93: pop            
            //    94: iconst_m1      
            //    95: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //    98: astore          12
            //   100: aload           11
            //   102: aload           12
            //   104: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   109: pop            
            //   110: goto            39
            //   113: aload           destination$iv$iv
            //   115: checkcast       Ljava/util/List;
            //   118: checkcast       Ljava/lang/Iterable;
            //   121: invokestatic    kotlin/collections/CollectionsKt.max:(Ljava/lang/Iterable;)Ljava/lang/Comparable;
            //   124: checkcast       Ljava/lang/Integer;
            //   127: dup            
            //   128: ifnull          137
            //   131: invokevirtual   java/lang/Integer.intValue:()I
            //   134: goto            139
            //   137: pop            
            //   138: iconst_m1      
            //   139: iconst_1       
            //   140: iadd           
            //   141: ireturn        
            //    Signature:
            //  (Ljava/util/List<+Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;>;)I
            //    StackMapTable: 00 07 FF 00 27 00 06 07 00 02 07 00 39 07 00 25 07 00 25 07 00 33 07 00 3B 00 00 FF 00 28 00 0C 07 00 02 07 00 39 07 00 25 07 00 25 07 00 33 07 00 3B 07 00 04 07 00 45 00 00 00 07 00 33 00 01 07 00 45 4C 07 00 19 41 01 FF 00 11 00 06 07 00 02 07 00 39 07 00 25 07 00 25 07 00 33 07 00 3B 00 00 57 07 00 4B 41 01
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
