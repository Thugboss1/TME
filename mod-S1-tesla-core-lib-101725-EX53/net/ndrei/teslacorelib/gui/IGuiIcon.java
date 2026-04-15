// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.GlStateManager;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J4\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J$\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J0\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0003H\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006 " }, d2 = { "Lnet/ndrei/teslacorelib/gui/IGuiIcon;", "", "height", "", "getHeight", "()I", "left", "getLeft", "texture", "Lnet/ndrei/teslacorelib/gui/IGuiTexture;", "getTexture", "()Lnet/ndrei/teslacorelib/gui/IGuiTexture;", "top", "getTop", "width", "getWidth", "addStaticPiece", "", "list", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "drawCentered", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "piece", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "offset", "offsetX", "offsetY", "getStaticPiece", "Lnet/ndrei/teslacorelib/gui/BasicRenderedGuiPiece;", "tesla-core-lib" })
public interface IGuiIcon
{
    @NotNull
    IGuiTexture getTexture();
    
    int getLeft();
    
    int getTop();
    
    int getWidth();
    
    int getHeight();
    
    void drawCentered(@NotNull final BasicTeslaGuiContainer<?> p0, @NotNull final BasicContainerGuiPiece p1, final boolean p2);
    
    void drawCentered(@NotNull final BasicTeslaGuiContainer<?> p0, @NotNull final BasicContainerGuiPiece p1, final int p2, final int p3);
    
    void drawCentered(@NotNull final BasicTeslaGuiContainer<?> p0, final int p1, final int p2, final int p3, final int p4);
    
    @NotNull
    BasicRenderedGuiPiece getStaticPiece(final int p0, final int p1);
    
    boolean addStaticPiece(@NotNull final List<IGuiContainerPiece> p0, final int p1, final int p2);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static void drawCentered(final IGuiIcon $this, @NotNull final BasicTeslaGuiContainer<?> container, @NotNull final BasicContainerGuiPiece piece, final boolean offset) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            Intrinsics.checkParameterIsNotNull((Object)piece, "piece");
            $this.drawCentered(container, piece, offset ? (-container.getGuiLeft()) : 0, offset ? (-container.getGuiTop()) : 0);
        }
        
        public static void drawCentered(final IGuiIcon $this, @NotNull final BasicTeslaGuiContainer<?> container, @NotNull final BasicContainerGuiPiece piece, final int offsetX, final int offsetY) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            Intrinsics.checkParameterIsNotNull((Object)piece, "piece");
            $this.drawCentered(container, piece.getLeft() + offsetX, piece.getTop() + offsetY, piece.getWidth(), piece.getHeight());
        }
        
        public static void drawCentered(final IGuiIcon $this, @NotNull final BasicTeslaGuiContainer<?> container, final int left, final int top, final int width, final int height) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            $this.getTexture().bind(container);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            container.drawTexturedRect(left + (width - $this.getWidth()) / 2, top + (height - $this.getHeight()) / 2, $this.getLeft(), $this.getTop(), $this.getWidth(), $this.getHeight());
            GlStateManager.func_179084_k();
        }
        
        @NotNull
        public static BasicRenderedGuiPiece getStaticPiece(final IGuiIcon $this, final int left, final int top) {
            return new BasicRenderedGuiPiece(left, top, $this.getWidth(), $this.getHeight(), $this.getTexture().getResource(), $this.getLeft(), $this.getTop());
        }
        
        public static boolean addStaticPiece(final IGuiIcon $this, @NotNull final List<IGuiContainerPiece> list, final int left, final int top) {
            Intrinsics.checkParameterIsNotNull((Object)list, "list");
            return list.add($this.getStaticPiece(left, top));
        }
    }
}
