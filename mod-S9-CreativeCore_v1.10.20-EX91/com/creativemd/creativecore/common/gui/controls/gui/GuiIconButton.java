// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.ColoredTextureDisplayStyle;

public abstract class GuiIconButton extends GuiButton
{
    private int iconIndex;
    private ColoredTextureDisplayStyle icon;
    private ColoredTextureDisplayStyle iconBackground;
    
    public GuiIconButton(final int x, final int y, final int iconIndex) {
        super("icon" + iconIndex, "", x, y, 12, 12);
        this.setIcon(iconIndex);
    }
    
    public GuiIconButton(final int x, final int y, final int width, final int iconIndex) {
        super("icon" + iconIndex, "", x, y, width, 12);
        this.setIcon(iconIndex);
    }
    
    public GuiIconButton(final String name, final int x, final int y, final int width, final int iconIndex) {
        super(name, "", x, y, width, 12);
        this.setIcon(iconIndex);
    }
    
    public GuiIconButton(final String name, final int x, final int y, final int iconIndex) {
        super(name, "", x, y, 12, 12);
        this.setIcon(iconIndex);
    }
    
    public int getIconIndex() {
        return this.iconIndex;
    }
    
    public DisplayStyle getIcon() {
        return this.icon;
    }
    
    public void setIcon(final int iconIndex) {
        this.iconIndex = iconIndex;
        this.iconBackground = new ColoredTextureDisplayStyle(ColorUtils.RGBAToInt(0, 0, 0, 100), GuiIconButton.guiUtilsImage, 240, iconIndex * 16);
        this.icon = new ColoredTextureDisplayStyle(-1, GuiIconButton.guiUtilsImage, 240, iconIndex * 16);
    }
    
    @Override
    public boolean shouldDrawTitle() {
        return false;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        GlStateManager.func_179109_b(-2.0f, -2.0f, 0.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(1.0f, 1.0f, 0.0f);
        this.iconBackground.renderStyle(helper, 16, 16);
        GlStateManager.func_179121_F();
        this.icon.renderStyle(helper, 16, 16);
    }
}
