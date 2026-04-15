// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.client.style;

import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;

public abstract class DisplayStyle
{
    public static DisplayStyle emptyDisplay;
    
    public void renderStyle(final int x, final int y, final GuiRenderHelper helper, final int width, final int height) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, 0.0f);
        this.renderStyle(helper, width, height);
        GlStateManager.func_179121_F();
    }
    
    public abstract void renderStyle(final GuiRenderHelper p0, final int p1, final int p2);
    
    static {
        DisplayStyle.emptyDisplay = new DisplayStyle() {
            @Override
            public void renderStyle(final GuiRenderHelper helper, final int width, final int height) {
            }
        };
    }
}
