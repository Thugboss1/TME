// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.renderer.RenderItem;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import org.jetbrains.annotations.NotNull;
import kotlin.collections.CollectionsKt;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H$J<\u0010\u0011\u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J4\u0010\u001a\u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J4\u0010\u001b\u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u0003H\u0014J,\u0010 \u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H\u0016J&\u0010\"\u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&H\u0004J$\u0010'\u001a\u00020\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H$R\u0014\u0010\t\u001a\u00020\u0003X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000e¨\u0006(" }, d2 = { "Lnet/ndrei/teslacorelib/gui/ToggleButtonPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "width", "height", "hoverOffset", "(IIIII)V", "currentState", "getCurrentState", "()I", "isEnabled", "", "()Z", "clicked", "", "drawBackgroundLayer", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundLayer", "drawForegroundTopLayer", "getStateToolTip", "", "", "state", "mouseClicked", "mouseButton", "renderItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "box", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "renderState", "tesla-core-lib" })
public abstract class ToggleButtonPiece extends BasicContainerGuiPiece
{
    private final int currentState = 0;
    private final boolean isEnabled = true;
    private final int hoverOffset;
    
    protected int getCurrentState() {
        return this.currentState;
    }
    
    @NotNull
    protected List<String> getStateToolTip(final int state) {
        return CollectionsKt.emptyList();
    }
    
    protected abstract void renderState(@NotNull final BasicTeslaGuiContainer<?> p0, final int p1, @NotNull final BoundingRectangle p2);
    
    protected abstract void clicked();
    
    protected boolean isEnabled() {
        return this.isEnabled;
    }
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (super.isInside(container, mouseX, mouseY) && this.isEnabled()) {
            ButtonPiece.Companion.drawHoverArea(container, this, this.hoverOffset);
        }
    }
    
    @Override
    public void drawForegroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final int state = this.getCurrentState();
        final int x = this.getLeft() + (this.getWidth() - 16) / 2;
        final int y = this.getTop() + (this.getHeight() - 16) / 2;
        this.renderState(container, state, new BoundingRectangle(x, y, 16, 16));
    }
    
    @Override
    public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (super.isInside(container, mouseX, mouseY)) {
            final List tt = this.getStateToolTip(this.getCurrentState());
            if (!tt.isEmpty()) {
                container.drawTooltip(tt, this.getLeft() + this.getWidth() / 2, this.getTop() + this.getHeight() / 2);
            }
        }
    }
    
    protected final void renderItemStack(@NotNull final BasicTeslaGuiContainer<?> container, @Nullable final ItemStack stack, @NotNull final BoundingRectangle box) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)box, "box");
        if (stack != null) {
            final RenderItem item = container.getItemRenderer();
            RenderHelper.func_74520_c();
            GlStateManager.func_179094_E();
            GlStateManager.func_179126_j();
            container.getItemRenderer().func_180450_b(stack, box.getLeft(), box.getTop());
            container.getItemRenderer().func_180453_a(FontRendererUtil.INSTANCE.getFontRenderer(), stack, box.getLeft(), box.getTop(), (String)null);
            GlStateManager.func_179121_F();
            RenderHelper.func_74518_a();
            item.func_180453_a(container.getFontRenderer(), stack, box.getLeft(), box.getTop(), (String)null);
        }
    }
    
    @Override
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (super.isInside(container, mouseX, mouseY) && this.isEnabled()) {
            this.clicked();
        }
    }
    
    public ToggleButtonPiece(final int left, final int top, final int width, final int height, final int hoverOffset) {
        super(left, top, width, height);
        this.hoverOffset = hoverOffset;
    }
}
