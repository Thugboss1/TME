// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import appeng.util.ReadableNumberConverter;
import net.minecraft.client.renderer.GlStateManager;
import appeng.core.localization.GuiText;
import appeng.core.AEConfig;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.client.gui.FontRenderer;
import appeng.util.IWideReadableNumberConverter;
import appeng.util.ISlimReadableNumberConverter;

public class StackSizeRenderer
{
    private static final ISlimReadableNumberConverter SLIM_CONVERTER;
    private static final IWideReadableNumberConverter WIDE_CONVERTER;
    
    public void renderStackSize(final FontRenderer fontRenderer, final IAEItemStack aeStack, final int xPos, final int yPos) {
        if (aeStack != null) {
            final float scaleFactor = AEConfig.instance().useTerminalUseLargeFont() ? 0.85f : 0.5f;
            final float inverseScaleFactor = 1.0f / scaleFactor;
            final int offset = AEConfig.instance().useTerminalUseLargeFont() ? 0 : -1;
            final boolean unicodeFlag = fontRenderer.func_82883_a();
            fontRenderer.func_78264_a(false);
            if (aeStack.getStackSize() == 0L && aeStack.isCraftable()) {
                final String craftLabelText = AEConfig.instance().useTerminalUseLargeFont() ? GuiText.LargeFontCraft.getLocal() : GuiText.SmallFontCraft.getLocal();
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                GlStateManager.func_179084_k();
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(scaleFactor, scaleFactor, scaleFactor);
                final int X = (int)((xPos + (float)offset + 16.0f - fontRenderer.func_78256_a(craftLabelText) * scaleFactor) * inverseScaleFactor);
                final int Y = (int)((yPos + (float)offset + 16.0f - 7.0f * scaleFactor) * inverseScaleFactor);
                fontRenderer.func_175063_a(craftLabelText, (float)X, (float)Y, 16777215);
                GlStateManager.func_179121_F();
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
                GlStateManager.func_179147_l();
            }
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
        if (AEConfig.instance().useTerminalUseLargeFont()) {
            return StackSizeRenderer.SLIM_CONVERTER.toSlimReadableForm(originalSize);
        }
        return StackSizeRenderer.WIDE_CONVERTER.toWideReadableForm(originalSize);
    }
    
    static {
        SLIM_CONVERTER = ReadableNumberConverter.INSTANCE;
        WIDE_CONVERTER = ReadableNumberConverter.INSTANCE;
    }
}
