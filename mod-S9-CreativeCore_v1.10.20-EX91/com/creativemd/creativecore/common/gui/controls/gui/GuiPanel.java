// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.GuiControl;
import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.container.GuiParent;

public class GuiPanel extends GuiParent
{
    public static Style panelStyle;
    
    public GuiPanel(final String name, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
    }
    
    @Override
    protected void renderBackground(final GuiRenderHelper helper, final Style style) {
        GlStateManager.func_179094_E();
        final DisplayStyle display = GuiPanel.panelStyle.getBorder(this);
        display.renderStyle(helper, this.width, this.borderWidth);
        display.renderStyle(helper, this.borderWidth, this.height);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, (float)(this.height - this.borderWidth), 0.0f);
        display.renderStyle(helper, this.width, this.borderWidth);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.width - this.borderWidth), 0.0f, 0.0f);
        display.renderStyle(helper, this.borderWidth, this.height);
        GlStateManager.func_179121_F();
        GlStateManager.func_179109_b((float)this.borderWidth, (float)this.borderWidth, 0.0f);
    }
    
    static {
        GuiPanel.panelStyle = new Style("panel", new ColoredDisplayStyle(0, 0, 0, 140), DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay);
    }
}
