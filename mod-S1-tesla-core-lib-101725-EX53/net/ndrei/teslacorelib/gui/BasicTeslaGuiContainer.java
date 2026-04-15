// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import kotlin.jvm.internal.Intrinsics;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.Nullable;
import net.minecraft.inventory.Container;
import kotlin.TypeCastException;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000 A*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003:\u0001AB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\tJ\u0006\u0010\"\u001a\u00020#J.\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005J6\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005J\b\u0010+\u001a\u00020#H\u0016J \u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0014J\u0018\u00101\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0014J\u001c\u00102\u001a\u00020#2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020#04H\u0002J \u00105\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0016J6\u00106\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J$\u00109\u001a\u00020#2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u001c2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005J \u0010<\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005H\u0014J\b\u0010>\u001a\u00020#H\u0002J\u000e\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020.R\u0014\u0010\n\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\b\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006B" }, d2 = { "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "T", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "Lnet/minecraft/client/gui/inventory/GuiContainer;", "guiId", "", "container", "Lnet/minecraft/inventory/Container;", "entity", "(ILnet/minecraft/inventory/Container;Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;)V", "containerHeight", "getContainerHeight", "()I", "containerWidth", "getContainerWidth", "getEntity", "()Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "fontRenderer", "Lnet/minecraft/client/gui/FontRenderer;", "getFontRenderer", "()Lnet/minecraft/client/gui/FontRenderer;", "getGuiId", "itemRenderer", "Lnet/minecraft/client/renderer/RenderItem;", "getItemRenderer", "()Lnet/minecraft/client/renderer/RenderItem;", "pieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "teslaContainer", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "getTeslaContainer", "()Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "bindDefaultTexture", "", "drawFilledRect", "x", "y", "width", "height", "color", "strokeColor", "drawGuiContainerBackground", "drawGuiContainerBackgroundLayer", "partialTicks", "", "mouseX", "mouseY", "drawGuiContainerForegroundLayer", "drawPieces", "callback", "Lkotlin/Function1;", "drawScreen", "drawTexturedRect", "textureX", "textureY", "drawTooltip", "textLines", "", "mouseClicked", "mouseButton", "refreshParts", "setZIndex", "zLevel", "Companion", "tesla-core-lib" })
public class BasicTeslaGuiContainer<T extends SidedTileEntity> extends GuiContainer
{
    private List<? extends IGuiContainerPiece> pieces;
    private final int guiId;
    @NotNull
    private final T entity;
    @NotNull
    private static final ResourceLocation MACHINE_BACKGROUND;
    public static final Companion Companion;
    
    protected int getContainerWidth() {
        return 198;
    }
    
    protected int getContainerHeight() {
        return 184;
    }
    
    @Nullable
    public final BasicTeslaContainer<?> getTeslaContainer() {
        if (!(this.field_147002_h instanceof BasicTeslaContainer)) {
            return null;
        }
        final Container field_147002_h = this.field_147002_h;
        if (field_147002_h == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ndrei.teslacorelib.containers.BasicTeslaContainer<*>");
        }
        return (BasicTeslaContainer<?>)field_147002_h;
    }
    
    public final void bindDefaultTexture() {
        BasicTeslaGuiContainer.Companion.bindDefaultTexture(this);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        super.func_191948_b(mouseX, mouseY);
    }
    
    private final void drawPieces(final Function1<? super IGuiContainerPiece, Unit> callback) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.pieces:Ljava/util/List;
        //     4: dup            
        //     5: ifnonnull       13
        //     8: ldc             "pieces"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_2       
        //    17: nop            
        //    18: aload_2         /* $receiver$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: aload_3         /* $receiver$iv$iv */
        //    33: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    38: astore          5
        //    40: aload           5
        //    42: invokeinterface java/util/Iterator.hasNext:()Z
        //    47: ifeq            105
        //    50: aload           5
        //    52: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    57: astore          element$iv$iv
        //    59: aload           element$iv$iv
        //    61: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;
        //    64: astore          it
        //    66: aload           it
        //    68: invokeinterface net/ndrei/teslacorelib/gui/IGuiContainerPiece.isVisible:()Z
        //    73: ifeq            88
        //    76: aload           it
        //    78: instanceof      Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
        //    81: ifne            88
        //    84: iconst_1       
        //    85: goto            89
        //    88: iconst_0       
        //    89: ifeq            40
        //    92: aload           destination$iv$iv
        //    94: aload           element$iv$iv
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            40
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore_2       
        //   114: nop            
        //   115: aload_2         /* $receiver$iv */
        //   116: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   121: astore_3       
        //   122: aload_3        
        //   123: invokeinterface java/util/Iterator.hasNext:()Z
        //   128: ifeq            159
        //   131: aload_3        
        //   132: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   137: astore          element$iv
        //   139: aload           element$iv
        //   141: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;
        //   144: astore          it
        //   146: aload_1         /* callback */
        //   147: aload           it
        //   149: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   154: pop            
        //   155: nop            
        //   156: goto            122
        //   159: nop            
        //   160: iconst_5       
        //   161: istore_2        /* top */
        //   162: aload_0         /* this */
        //   163: getfield        net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.pieces:Ljava/util/List;
        //   166: dup            
        //   167: ifnonnull       175
        //   170: ldc             "pieces"
        //   172: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   175: checkcast       Ljava/lang/Iterable;
        //   178: astore_3       
        //   179: nop            
        //   180: aload_3         /* $receiver$iv */
        //   181: astore          4
        //   183: new             Ljava/util/ArrayList;
        //   186: dup            
        //   187: invokespecial   java/util/ArrayList.<init>:()V
        //   190: checkcast       Ljava/util/Collection;
        //   193: astore          destination$iv$iv
        //   195: aload           $receiver$iv$iv
        //   197: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   202: astore          6
        //   204: aload           6
        //   206: invokeinterface java/util/Iterator.hasNext:()Z
        //   211: ifeq            244
        //   214: aload           6
        //   216: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   221: astore          element$iv$iv
        //   223: aload           element$iv$iv
        //   225: instanceof      Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
        //   228: ifeq            204
        //   231: aload           destination$iv$iv
        //   233: aload           element$iv$iv
        //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            204
        //   244: aload           destination$iv$iv
        //   246: checkcast       Ljava/util/List;
        //   249: checkcast       Ljava/lang/Iterable;
        //   252: astore_3       
        //   253: nop            
        //   254: aload_3         /* $receiver$iv */
        //   255: astore          4
        //   257: new             Ljava/util/ArrayList;
        //   260: dup            
        //   261: invokespecial   java/util/ArrayList.<init>:()V
        //   264: checkcast       Ljava/util/Collection;
        //   267: astore          destination$iv$iv
        //   269: aload           $receiver$iv$iv
        //   271: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   276: astore          6
        //   278: aload           6
        //   280: invokeinterface java/util/Iterator.hasNext:()Z
        //   285: ifeq            325
        //   288: aload           6
        //   290: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   295: astore          element$iv$iv
        //   297: aload           element$iv$iv
        //   299: checkcast       Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
        //   302: astore          it
        //   304: aload           it
        //   306: invokevirtual   net/ndrei/teslacorelib/gui/SideDrawerPiece.isVisible:()Z
        //   309: ifeq            278
        //   312: aload           destination$iv$iv
        //   314: aload           element$iv$iv
        //   316: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   321: pop            
        //   322: goto            278
        //   325: aload           destination$iv$iv
        //   327: checkcast       Ljava/util/List;
        //   330: checkcast       Ljava/lang/Iterable;
        //   333: astore_3       
        //   334: nop            
        //   335: aload_3         /* $receiver$iv */
        //   336: astore          4
        //   338: new             Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer$drawPieces$$inlined$sortedBy$1;
        //   341: dup            
        //   342: invokespecial   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer$drawPieces$$inlined$sortedBy$1.<init>:()V
        //   345: checkcast       Ljava/util/Comparator;
        //   348: astore          5
        //   350: aload           4
        //   352: aload           5
        //   354: invokestatic    kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   357: checkcast       Ljava/lang/Iterable;
        //   360: astore_3       
        //   361: nop            
        //   362: aload_3         /* $receiver$iv */
        //   363: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   368: astore          4
        //   370: aload           4
        //   372: invokeinterface java/util/Iterator.hasNext:()Z
        //   377: ifeq            420
        //   380: aload           4
        //   382: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   387: astore          element$iv
        //   389: aload           element$iv
        //   391: checkcast       Lnet/ndrei/teslacorelib/gui/SideDrawerPiece;
        //   394: astore          it
        //   396: aload           it
        //   398: iload_2         /* top */
        //   399: invokevirtual   net/ndrei/teslacorelib/gui/SideDrawerPiece.updateTop:(I)V
        //   402: iload_2         /* top */
        //   403: bipush          14
        //   405: iadd           
        //   406: istore_2        /* top */
        //   407: aload_1         /* callback */
        //   408: aload           it
        //   410: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   415: pop            
        //   416: nop            
        //   417: goto            370
        //   420: nop            
        //   421: return         
        //    Signature:
        //  (Lkotlin/jvm/functions/Function1<-Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 0E 4D 07 00 95 FF 00 1A 00 06 07 00 02 07 00 A3 07 00 97 07 00 97 07 00 9D 07 00 A5 00 00 FD 00 2F 07 00 B6 07 00 AF 40 01 F9 00 0F FF 00 10 00 06 07 00 02 07 00 A3 07 00 97 07 00 A5 07 00 B6 07 00 B6 00 00 24 FF 00 0F 00 06 07 00 02 07 00 A3 01 07 00 A5 07 00 B6 07 00 B6 00 01 07 00 95 FF 00 1C 00 07 07 00 02 07 00 A3 01 07 00 97 07 00 97 07 00 9D 07 00 A5 00 00 27 21 2E FF 00 2C 00 07 07 00 02 07 00 A3 01 07 00 97 07 00 A5 07 00 B6 07 00 B6 00 00 31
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
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.drawGuiContainerBackground();
        this.drawPieces((Function1<? super IGuiContainerPiece, Unit>)new BasicTeslaGuiContainer$drawGuiContainerBackgroundLayer.BasicTeslaGuiContainer$drawGuiContainerBackgroundLayer$1(this, partialTicks, mouseX, mouseY));
        this.drawPieces((Function1<? super IGuiContainerPiece, Unit>)new BasicTeslaGuiContainer$drawGuiContainerBackgroundLayer.BasicTeslaGuiContainer$drawGuiContainerBackgroundLayer$2(this, partialTicks, mouseX, mouseY));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawPieces((Function1<? super IGuiContainerPiece, Unit>)new BasicTeslaGuiContainer$drawGuiContainerForegroundLayer.BasicTeslaGuiContainer$drawGuiContainerForegroundLayer$1(this, mouseX, mouseY));
        this.drawPieces((Function1<? super IGuiContainerPiece, Unit>)new BasicTeslaGuiContainer$drawGuiContainerForegroundLayer.BasicTeslaGuiContainer$drawGuiContainerForegroundLayer$2(this, mouseX, mouseY));
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_1         /* mouseX */
        //     2: iload_2         /* mouseY */
        //     3: iload_3         /* mouseButton */
        //     4: invokespecial   net/minecraft/client/gui/inventory/GuiContainer.func_73864_a:(III)V
        //     7: aload_0         /* this */
        //     8: getfield        net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.pieces:Ljava/util/List;
        //    11: dup            
        //    12: ifnonnull       20
        //    15: ldc             "pieces"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore          4
        //    25: nop            
        //    26: aload           $receiver$iv
        //    28: astore          5
        //    30: new             Ljava/util/ArrayList;
        //    33: dup            
        //    34: invokespecial   java/util/ArrayList.<init>:()V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: aload           $receiver$iv$iv
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          7
        //    51: aload           7
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            122
        //    61: aload           7
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv
        //    70: aload           element$iv$iv
        //    72: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;
        //    75: astore          it
        //    77: aload           it
        //    79: invokeinterface net/ndrei/teslacorelib/gui/IGuiContainerPiece.isVisible:()Z
        //    84: ifeq            105
        //    87: getstatic       net/ndrei/teslacorelib/gui/BasicContainerGuiPiece.Companion:Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece$Companion;
        //    90: aload_0         /* this */
        //    91: aload           it
        //    93: iload_1         /* mouseX */
        //    94: iload_2         /* mouseY */
        //    95: invokevirtual   net/ndrei/teslacorelib/gui/BasicContainerGuiPiece$Companion.isInside:(Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;II)Z
        //    98: ifeq            105
        //   101: iconst_1       
        //   102: goto            106
        //   105: iconst_0       
        //   106: ifeq            51
        //   109: aload           destination$iv$iv
        //   111: aload           element$iv$iv
        //   113: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   118: pop            
        //   119: goto            51
        //   122: aload           destination$iv$iv
        //   124: checkcast       Ljava/util/List;
        //   127: checkcast       Ljava/lang/Iterable;
        //   130: astore          4
        //   132: nop            
        //   133: aload           $receiver$iv
        //   135: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   140: astore          5
        //   142: aload           5
        //   144: invokeinterface java/util/Iterator.hasNext:()Z
        //   149: ifeq            183
        //   152: aload           5
        //   154: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   159: astore          element$iv
        //   161: aload           element$iv
        //   163: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;
        //   166: astore          it
        //   168: aload           it
        //   170: aload_0         /* this */
        //   171: iload_1         /* mouseX */
        //   172: iload_2         /* mouseY */
        //   173: iload_3         /* mouseButton */
        //   174: invokeinterface net/ndrei/teslacorelib/gui/IGuiContainerPiece.mouseClicked:(Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;III)V
        //   179: nop            
        //   180: goto            142
        //   183: nop            
        //   184: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 07 54 07 00 95 FF 00 1E 00 08 07 00 02 01 01 01 07 00 97 07 00 97 07 00 9D 07 00 A5 00 00 FD 00 35 07 00 B6 07 00 AF 40 01 F9 00 0F FF 00 13 00 08 07 00 02 01 01 01 07 00 97 07 00 A5 07 00 B6 07 00 B6 00 00 28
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
    
    public void drawGuiContainerBackground() {
        this.bindDefaultTexture();
        this.func_73729_b(super.field_147003_i, super.field_147009_r, 0, 0, super.getXSize(), super.getYSize());
    }
    
    public final void drawTexturedRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        super.func_73729_b(super.field_147003_i + x, super.field_147009_r + y, textureX, textureY, width, height);
    }
    
    public final void drawTooltip(@NotNull final List<String> textLines, final int x, final int y) {
        Intrinsics.checkParameterIsNotNull((Object)textLines, "textLines");
        super.func_146283_a((List)textLines, x, y);
    }
    
    public final void drawFilledRect(final int x, final int y, final int width, final int height, final int color) {
        super.func_73733_a(x, y, x + width, y + height, color, color);
    }
    
    public final void drawFilledRect(final int x, final int y, final int width, final int height, final int color, final int strokeColor) {
        this.drawFilledRect(x, y, width, height, color);
        super.func_73730_a(x, x + width - 1, y, strokeColor);
        super.func_73728_b(x, y, y + height - 1, strokeColor);
        super.func_73728_b(x + width - 1, y, y + height - 1, strokeColor);
        super.func_73730_a(x, x + width - 1, y + height - 1, strokeColor);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @NotNull
    public final RenderItem getItemRenderer() {
        final RenderItem field_146296_j = super.field_146296_j;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_146296_j, "super.itemRender");
        return field_146296_j;
    }
    
    @NotNull
    public final FontRenderer getFontRenderer() {
        return FontRendererUtil.INSTANCE.getFontRenderer();
    }
    
    public final void setZIndex(final float zLevel) {
        this.field_73735_i = zLevel;
    }
    
    private final void refreshParts() {
        this.pieces = this.entity.getGuiContainerPieces(this);
    }
    
    public final int getGuiId() {
        return this.guiId;
    }
    
    @NotNull
    public final T getEntity() {
        return this.entity;
    }
    
    public BasicTeslaGuiContainer(final int guiId, @NotNull final Container container, @NotNull final T entity) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        super(container);
        this.guiId = guiId;
        this.entity = entity;
        super.field_146999_f = this.getContainerWidth();
        super.field_147000_g = this.getContainerHeight();
        this.refreshParts();
    }
    
    static {
        Companion = new Companion(null);
        MACHINE_BACKGROUND = new ResourceLocation("teslacorelib", "textures/gui/basic-machine.png");
    }
    
    @NotNull
    public static final /* synthetic */ ResourceLocation access$getMACHINE_BACKGROUND$cp() {
        return BasicTeslaGuiContainer.MACHINE_BACKGROUND;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer$Companion;", "", "()V", "MACHINE_BACKGROUND", "Lnet/minecraft/util/ResourceLocation;", "getMACHINE_BACKGROUND", "()Lnet/minecraft/util/ResourceLocation;", "bindDefaultTexture", "", "container", "Lnet/minecraft/client/gui/inventory/GuiContainer;", "refreshParts", "world", "Lnet/minecraft/world/World;", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final ResourceLocation getMACHINE_BACKGROUND() {
            return BasicTeslaGuiContainer.access$getMACHINE_BACKGROUND$cp();
        }
        
        public final void bindDefaultTexture(@NotNull final GuiContainer container) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            final Minecraft field_146297_k = container.field_146297_k;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_146297_k, "container.mc");
            field_146297_k.func_110434_K().func_110577_a(this.getMACHINE_BACKGROUND());
        }
        
        public final void refreshParts(@Nullable final World world) {
            if (world != null && world.field_72995_K && Minecraft.func_71410_x().field_71462_r instanceof BasicTeslaGuiContainer) {
                final GuiScreen field_71462_r = Minecraft.func_71410_x().field_71462_r;
                if (field_71462_r == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer<*>");
                }
                ((BasicTeslaGuiContainer<SidedTileEntity>)field_71462_r).refreshParts();
            }
        }
        
        private Companion() {
        }
    }
}
