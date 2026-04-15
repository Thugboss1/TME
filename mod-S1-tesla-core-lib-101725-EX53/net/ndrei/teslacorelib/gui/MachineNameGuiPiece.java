// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.minecraft.client.resources.I18n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ<\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/gui/MachineNameGuiPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "unlocalizedName", "", "left", "", "top", "width", "height", "(Ljava/lang/String;IIII)V", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "tesla-core-lib" })
public final class MachineNameGuiPiece extends BasicContainerGuiPiece
{
    private final String unlocalizedName;
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (this.unlocalizedName != null && this.unlocalizedName.length() > 0) {
            final String title = I18n.func_135052_a(this.unlocalizedName, new Object[0]);
            FontRendererUtil.INSTANCE.getFontRenderer().func_78276_b(title, guiX + this.getLeft(), guiY + this.getTop(), 4210751);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public MachineNameGuiPiece(@Nullable final String unlocalizedName, final int left, final int top, final int width, final int height) {
        super(left, top, width, height);
        this.unlocalizedName = unlocalizedName;
    }
}
