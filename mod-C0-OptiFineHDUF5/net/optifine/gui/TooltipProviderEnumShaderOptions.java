// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import net.optifine.shaders.config.EnumShaderOption;
import net.optifine.shaders.gui.GuiButtonEnumShaderOption;
import net.optifine.shaders.gui.GuiButtonDownloadShaders;
import java.awt.Rectangle;

public class TooltipProviderEnumShaderOptions implements TooltipProvider
{
    @Override
    public Rectangle getTooltipBounds(final blk guiScreen, final int x, final int y) {
        int x2 = guiScreen.l - 450;
        int y2 = 35;
        if (x2 < 10) {
            x2 = 10;
        }
        if (y <= y2 + 94) {
            y2 += 100;
        }
        final int x3 = x2 + 150 + 150;
        final int y3 = y2 + 84 + 10;
        return new Rectangle(x2, y2, x3 - x2, y3 - y2);
    }
    
    @Override
    public boolean isRenderBorder() {
        return true;
    }
    
    @Override
    public String[] getTooltipLines(final bja btn, final int width) {
        if (btn instanceof GuiButtonDownloadShaders) {
            return TooltipProviderOptions.getTooltipLines("of.options.shaders.DOWNLOAD");
        }
        if (!(btn instanceof GuiButtonEnumShaderOption)) {
            return null;
        }
        final GuiButtonEnumShaderOption gbeso = (GuiButtonEnumShaderOption)btn;
        final EnumShaderOption option = gbeso.getEnumShaderOption();
        final String[] lines = this.getTooltipLines(option);
        return lines;
    }
    
    private String[] getTooltipLines(final EnumShaderOption option) {
        return TooltipProviderOptions.getTooltipLines(option.getResourceKey());
    }
}
