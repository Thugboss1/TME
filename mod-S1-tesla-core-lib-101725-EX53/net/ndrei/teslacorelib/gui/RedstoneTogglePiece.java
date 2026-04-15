// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.localization.LocalizationKt;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.GlStateManager;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.inventory.IRedstoneControlledMachine;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0014J<\u0010\r\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0014J$\u0010\u001a\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0014R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d" }, d2 = { "Lnet/ndrei/teslacorelib/gui/RedstoneTogglePiece;", "Lnet/ndrei/teslacorelib/gui/ToggleButtonPiece;", "machine", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;", "left", "", "top", "(Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;II)V", "currentState", "getCurrentState", "()I", "clicked", "", "drawBackgroundLayer", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "getStateToolTip", "", "", "state", "renderState", "box", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "tesla-core-lib" })
public final class RedstoneTogglePiece extends ToggleButtonPiece
{
    private final IRedstoneControlledMachine machine;
    
    @Override
    protected int getCurrentState() {
        return this.machine.getRedstoneControl().ordinal();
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
        container.func_73729_b(box.getLeft(), box.getTop(), 145 + state % 3 * 18, 226, 14, 14);
        GlStateManager.func_179084_k();
    }
    
    @NotNull
    @Override
    protected List<String> getStateToolTip(final int state) {
        return switch (state % 3) {
            case 0 -> CollectionsKt.listOf((Object)LocalizationKt.localizeModString$default("teslacorelib", "redstone", "Always Active", (Function1)null, 8, (Object)null).func_150254_d());
            case 1 -> CollectionsKt.listOf((Object)LocalizationKt.localizeModString$default("teslacorelib", "redstone", "Active on Redstone Signal", (Function1)null, 8, (Object)null).func_150254_d());
            case 2 -> CollectionsKt.listOf((Object)LocalizationKt.localizeModString$default("teslacorelib", "redstone", "Active without Redstone Signal", (Function1)null, 8, (Object)null).func_150254_d());
            default -> CollectionsKt.emptyList();
        };
    }
    
    @Override
    protected void clicked() {
        this.machine.toggleRedstoneControl();
    }
    
    public RedstoneTogglePiece(@NotNull final IRedstoneControlledMachine machine, final int left, final int top) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        super(left, top, 14, 14, 0, 16, null);
        this.machine = machine;
    }
}
