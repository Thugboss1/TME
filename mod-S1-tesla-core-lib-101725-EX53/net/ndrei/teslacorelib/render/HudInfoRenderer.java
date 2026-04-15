// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Collection;
import net.ndrei.teslacorelib.UtilsKt;
import net.minecraft.util.EnumFacing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J@\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u001e\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¨\u0006\u001e" }, d2 = { "Lnet/ndrei/teslacorelib/render/HudInfoRenderer;", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "Lnet/minecraft/tileentity/TileEntity;", "()V", "drawRectangle", "", "color", "Ljava/awt/Color;", "filled", "", "x", "", "y", "width", "height", "zTranslate", "render", "te", "z", "partialTicks", "", "destroyStage", "", "alpha", "renderText", "messages", "", "Lnet/ndrei/teslacorelib/render/HudInfoLine;", "scale", "shouldRender", "tesla-core-lib" })
public final class HudInfoRenderer extends TileEntitySpecialRenderer<TileEntity>
{
    public static final HudInfoRenderer INSTANCE;
    
    public void func_192841_a(@NotNull final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Object o = te;
        if (!(te instanceof IHudInfoProvider)) {
            o = null;
        }
        final IHudInfoProvider hudInfoProvider = (IHudInfoProvider)o;
        if (hudInfoProvider == null) {
            return;
        }
        final IHudInfoProvider provider = hudInfoProvider;
        if (!this.shouldRender(te)) {
            return;
        }
        EnumFacing side = this.field_147501_a.field_190057_j.field_178784_b;
        if (side == EnumFacing.DOWN || side == EnumFacing.UP) {
            final BlockPos func_174877_v = te.func_174877_v();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_174877_v, "te.pos");
            side = UtilsKt.getFacingFromEntity(func_174877_v, this.field_147501_a.field_147560_j, this.field_147501_a.field_147558_l);
        }
        final List lines = provider.getHudLines(side);
        if (!lines.isEmpty()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.0f, (float)z + 0.5f);
            final EnumFacing enumFacing = side;
            if (enumFacing != null) {
                switch (HudInfoRenderer$WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                    case 1: {
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        break;
                    }
                    case 2: {
                        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                        break;
                    }
                    case 3: {
                        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                        break;
                    }
                }
            }
            GlStateManager.func_179137_b(0.0, 0.0, 0.5);
            super.func_190053_a(true);
            this.renderText(lines, 1.0f);
            super.func_190053_a(false);
            GlStateManager.func_179121_F();
        }
    }
    
    private final boolean shouldRender(final TileEntity te) {
        if (this.field_147501_a.field_190057_j != null) {
            final BlockPos func_174877_v = te.func_174877_v();
            final RayTraceResult field_190057_j = this.field_147501_a.field_190057_j;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_190057_j, "this.rendererDispatcher.cameraHitResult");
            if (Intrinsics.areEqual((Object)func_174877_v, (Object)field_190057_j.func_178782_a())) {
                return true;
            }
        }
        return false;
    }
    
    private final void renderText(final List<HudInfoLine> messages, final float scale) {
        final FontRenderer font = FontRendererUtil.INSTANCE.getFontRenderer();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(-0.5f, 0.0f, 0.01f);
        final float magicNumber = 0.0075f;
        GlStateManager.func_179152_a(magicNumber * scale, -magicNumber * scale, magicNumber);
        GlStateManager.func_187432_a(0.0f, 0.0f, 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int blockSize = Math.round(scale * 0.9f / magicNumber);
        final int padding = Math.round(scale * 0.05f / magicNumber);
        final int height = 11;
        final int logSize = messages.size();
        int y = -height * logSize - height / 2;
        for (final HudInfoLine ctl : messages) {
            if (ctl.getBackground() != null) {
                this.drawRectangle(ctl.getBackground(), true, padding, y, blockSize, height, -0.03);
            }
            if (ctl.getPercent() > 0 && ctl.getPercentColor() != null) {
                final double percent = Math.max(0.0, Math.min(1.0, ctl.getPercent()));
                final Color percentColor = ctl.getPercentColor();
                if (percentColor == null) {
                    Intrinsics.throwNpe();
                }
                this.drawRectangle(percentColor, true, padding, y, blockSize * percent, height, -0.02);
            }
            if (ctl.getBorder() != null) {
                this.drawRectangle(ctl.getBorder(), false, padding, y, blockSize, height, -0.01);
            }
            final String line = font.func_78269_a(ctl.getText(), blockSize - 2);
            if (ctl.getAlignment() == HudInfoLine.TextAlignment.LEFT) {
                font.func_78276_b(line, padding + 1, y + 2, (ctl.getColor() == null) ? 16777215 : ctl.getColor().getRGB());
            }
            else {
                final int textWidth = Math.min(font.func_78256_a(ctl.getText()), blockSize - 2);
                if (ctl.getAlignment() == HudInfoLine.TextAlignment.RIGHT) {
                    font.func_78276_b(line, padding + 1 + blockSize - 2 - textWidth, y + 2, (ctl.getColor() == null) ? 16777215 : ctl.getColor().getRGB());
                }
                else if (ctl.getAlignment() == HudInfoLine.TextAlignment.CENTER) {
                    font.func_78276_b(line, padding + 1 + (blockSize - 2 - textWidth) / 2, y + 2, (ctl.getColor() == null) ? 16777215 : ctl.getColor().getRGB());
                }
            }
            y += height;
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private final void drawRectangle(final Color color, final boolean filled, final double x, final double y, final double width, final double height, final double zTranslate) {
        final float red = color.getRed() / 255.0f;
        final float green = color.getGreen() / 255.0f;
        final float blue = color.getBlue() / 255.0f;
        final float alpha = color.getAlpha() / 255.0f;
        GlStateManager.func_179123_a();
        GlStateManager.func_179094_E();
        final Tessellator func_178181_a;
        final Tessellator tessellator = func_178181_a = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_178181_a, "tessellator");
        final BufferBuilder buffer = func_178181_a.func_178180_c();
        if (!filled) {
            buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
            buffer.func_181662_b(x, y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x, y, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        }
        else {
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            buffer.func_181662_b(x, y + 0, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y + height, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + width, y + 0, 0.0).func_181666_a(red, green, blue, alpha).func_181675_d();
        }
        GlStateManager.func_179137_b(0.0, 0.0, zTranslate);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179140_f();
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        tessellator.func_78381_a();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
        GlStateManager.func_179099_b();
    }
    
    private HudInfoRenderer() {
    }
    
    static {
        INSTANCE = new HudInfoRenderer();
    }
}
