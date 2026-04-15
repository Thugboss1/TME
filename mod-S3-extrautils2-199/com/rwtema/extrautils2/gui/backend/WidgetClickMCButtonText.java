// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;

public abstract class WidgetClickMCButtonText extends WidgetClickMCButtonBase
{
    protected int packedFGColour;
    protected String text;
    
    public WidgetClickMCButtonText(final String text, final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
        this.text = text;
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        int col = 14737632;
        if (this.packedFGColour != 0) {
            col = this.packedFGColour;
        }
        else if (!this.enabled) {
            col = 10526880;
        }
        else if (this.hover) {
            col = 16777120;
        }
        this.renderButtonText(gui, Minecraft.func_71410_x().field_71466_p, guiLeft + this.x, guiTop + this.y, col);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderButtonText(final DynamicGui gui, final FontRenderer fontrenderer, final int xPosition, final int yPosition, final int color) {
        gui.func_73732_a(fontrenderer, this.text, xPosition + this.getW() / 2, yPosition + (this.getH() - 8) / 2, color);
    }
}
