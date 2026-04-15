// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.render;

import appeng.util.ReadableNumberConverter;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import net.minecraft.client.renderer.GlStateManager;
import appeng.core.AEConfig;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraft.client.gui.FontRenderer;
import appeng.util.IWideReadableNumberConverter;
import appeng.util.ISlimReadableNumberConverter;

public class FluidStackSizeRenderer
{
    private static final String[] NUMBER_FORMATS;
    private static final ISlimReadableNumberConverter SLIM_CONVERTER;
    private static final IWideReadableNumberConverter WIDE_CONVERTER;
    
    public void renderStackSize(final FontRenderer fontRenderer, final IAEFluidStack aeStack, final int xPos, final int yPos) {
        if (aeStack != null) {
            final float scaleFactor = AEConfig.instance().useTerminalUseLargeFont() ? 0.85f : 0.5f;
            final float inverseScaleFactor = 1.0f / scaleFactor;
            final int offset = AEConfig.instance().useTerminalUseLargeFont() ? 0 : -1;
            final boolean unicodeFlag = fontRenderer.func_82883_a();
            fontRenderer.func_78264_a(false);
            if (aeStack.getStackSize() > 0L) {
                final String stackSize = this.getToBeRenderedStackSize(aeStack.getStackSize());
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                GlStateManager.func_179084_k();
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(scaleFactor, scaleFactor, scaleFactor);
                final int X = (int)((xPos + (float)offset + 16.0f - fontRenderer.func_78256_a(stackSize) * scaleFactor) * inverseScaleFactor);
                final int Y = (int)((yPos + (float)offset + 16.0f - 7.0f * scaleFactor) * inverseScaleFactor);
                fontRenderer.func_175063_a(stackSize, (float)X, (float)Y, 16777215);
                GlStateManager.func_179121_F();
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
                GlStateManager.func_179147_l();
            }
            fontRenderer.func_78264_a(unicodeFlag);
        }
    }
    
    private String getToBeRenderedStackSize(final long originalSize) {
        if (originalSize < 100000L && AEConfig.instance().useTerminalUseLargeFont()) {
            return this.getSlimRenderedStacksize(originalSize);
        }
        if (originalSize < 1000000L && !AEConfig.instance().useTerminalUseLargeFont()) {
            return this.getWideRenderedStacksize(originalSize);
        }
        if (AEConfig.instance().useTerminalUseLargeFont()) {
            return FluidStackSizeRenderer.SLIM_CONVERTER.toSlimReadableForm(originalSize / 1000L);
        }
        return FluidStackSizeRenderer.WIDE_CONVERTER.toWideReadableForm(originalSize / 1000L);
    }
    
    private String getSlimRenderedStacksize(final long originalSize) {
        final int log = 1 + (int)Math.floor(Math.log10((double)originalSize)) / 2;
        return this.getRenderedFluidStackSize(originalSize, log);
    }
    
    private String getWideRenderedStacksize(final long originalSize) {
        final int log = (int)Math.floor(Math.log10((double)originalSize)) / 2;
        return this.getRenderedFluidStackSize(originalSize, log);
    }
    
    private String getRenderedFluidStackSize(final long originalSize, final int log) {
        final int index = Math.max(0, Math.min(3, log));
        final DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        final DecimalFormat format = new DecimalFormat(FluidStackSizeRenderer.NUMBER_FORMATS[index]);
        format.setDecimalFormatSymbols(symbols);
        format.setRoundingMode(RoundingMode.DOWN);
        return format.format(originalSize / 1000.0);
    }
    
    static {
        NUMBER_FORMATS = new String[] { "#.000", "#.00", "#.0", "#" };
        SLIM_CONVERTER = ReadableNumberConverter.INSTANCE;
        WIDE_CONVERTER = ReadableNumberConverter.INSTANCE;
    }
}
