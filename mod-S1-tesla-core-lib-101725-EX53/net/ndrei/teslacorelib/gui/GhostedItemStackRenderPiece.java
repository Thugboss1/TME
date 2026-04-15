// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ndrei.teslacorelib.render.GhostedItemRenderer;
import net.minecraft.client.renderer.RenderHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ<\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018" }, d2 = { "Lnet/ndrei/teslacorelib/gui/GhostedItemStackRenderPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "left", "", "top", "alpha", "", "stack", "Lnet/minecraft/item/ItemStack;", "(IIFLnet/minecraft/item/ItemStack;)V", "getAlpha", "()F", "getStack", "()Lnet/minecraft/item/ItemStack;", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "mouseX", "mouseY", "getRenderStack", "tesla-core-lib" })
public class GhostedItemStackRenderPiece extends BasicContainerGuiPiece
{
    private final float alpha;
    @Nullable
    private final ItemStack stack;
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
        final int left = this.getLeft() + guiX + 1;
        final int top = this.getTop() + guiY + 1;
        final ItemStack stack = this.getRenderStack();
        if (!stack.func_190926_b()) {
            RenderHelper.func_74520_c();
            GhostedItemRenderer.Companion.renderItemInGUI(container.getItemRenderer(), stack, left, top, this.alpha);
            RenderHelper.func_74518_a();
        }
    }
    
    @NotNull
    public ItemStack getRenderStack() {
        ItemStack itemStack;
        if ((itemStack = this.stack) == null) {
            Intrinsics.checkExpressionValueIsNotNull((Object)(itemStack = ItemStack.field_190927_a), "ItemStack.EMPTY");
        }
        return itemStack;
    }
    
    public final float getAlpha() {
        return this.alpha;
    }
    
    @Nullable
    public final ItemStack getStack() {
        return this.stack;
    }
    
    public GhostedItemStackRenderPiece(final int left, final int top, final float alpha, @Nullable final ItemStack stack) {
        super(left, top, 18, 18);
        this.alpha = alpha;
        this.stack = stack;
    }
}
