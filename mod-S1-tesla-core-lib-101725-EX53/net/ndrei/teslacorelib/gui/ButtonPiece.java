// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH$J4\u0010\r\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J,\u0010\u0014\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J$\u0010\u0016\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019H$R\u0014\u0010\b\u001a\u00020\tX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\n¨\u0006\u001b" }, d2 = { "Lnet/ndrei/teslacorelib/gui/ButtonPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "width", "height", "(IIII)V", "isEnabled", "", "()Z", "clicked", "", "drawForegroundLayer", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "mouseX", "mouseY", "mouseClicked", "mouseButton", "renderState", "over", "box", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "Companion", "tesla-core-lib" })
public abstract class ButtonPiece extends BasicContainerGuiPiece
{
    private final boolean isEnabled = true;
    public static final Companion Companion;
    
    protected abstract void renderState(@NotNull final BasicTeslaGuiContainer<?> p0, final boolean p1, @NotNull final BoundingRectangle p2);
    
    protected abstract void clicked();
    
    protected boolean isEnabled() {
        return this.isEnabled;
    }
    
    @Override
    public void drawForegroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        this.renderState(container, super.isInside(container, mouseX, mouseY), new BoundingRectangle(this.getLeft(), this.getTop(), this.getWidth(), this.getHeight()));
    }
    
    @Override
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (this.isInside(container, mouseX, mouseY) && this.isEnabled()) {
            this.clicked();
        }
    }
    
    public ButtonPiece(final int left, final int top, final int width, final int height) {
        super(left, top, width, height);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/gui/ButtonPiece$Companion;", "", "()V", "drawHoverArea", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "piece", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "offset", "", "tesla-core-lib" })
    public static final class Companion
    {
        public final void drawHoverArea(@NotNull final BasicTeslaGuiContainer<?> container, @NotNull final IGuiContainerPiece piece, final int offset) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            Intrinsics.checkParameterIsNotNull((Object)piece, "piece");
            container.drawFilledRect(container.getGuiLeft() + piece.getLeft() + offset, container.getGuiTop() + piece.getTop() + offset, piece.getWidth() - offset * 2, piece.getHeight() - offset * 2, 1124073471);
        }
        
        private Companion() {
        }
    }
}
