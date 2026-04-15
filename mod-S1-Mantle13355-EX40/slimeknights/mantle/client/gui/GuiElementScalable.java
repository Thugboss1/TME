// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiElementScalable extends GuiElement
{
    public GuiElementScalable(final int x, final int y, final int w, final int h, final int texW, final int texH) {
        super(x, y, w, h, texW, texH);
    }
    
    public GuiElementScalable(final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
    }
    
    public int drawScaledX(final int xPos, final int yPos, final int width) {
        for (int i = 0; i < width / this.w; ++i) {
            this.draw(xPos + i * this.w, yPos);
        }
        final int remainder = width % this.w;
        if (remainder > 0) {
            GuiScreen.func_146110_a(xPos + width - remainder, yPos, (float)this.x, (float)this.y, remainder, this.h, (float)this.texW, (float)this.texH);
        }
        return width;
    }
    
    public int drawScaledY(final int xPos, final int yPos, final int height) {
        for (int i = 0; i < height / this.h; ++i) {
            this.draw(xPos, yPos + i * this.h);
        }
        final int remainder = height % this.h;
        if (remainder > 0) {
            GuiScreen.func_146110_a(xPos, yPos + height - remainder, (float)this.x, (float)this.y, this.w, remainder, (float)this.texW, (float)this.texH);
        }
        return this.w;
    }
    
    public int drawScaled(final int xPos, int yPos, final int width, final int height) {
        final int full = height / this.h;
        for (int i = 0; i < full; ++i) {
            this.drawScaledX(xPos, yPos + i * this.h, width);
        }
        yPos += full * this.h;
        final int yRest = height % this.h;
        for (int j = 0; j < width / this.w; ++j) {
            this.drawScaledY(xPos + j * this.w, yPos, yRest);
        }
        final int remainder = width % this.w;
        if (remainder > 0) {
            GuiScreen.func_146110_a(xPos + width - remainder, yPos, (float)this.x, (float)this.y, remainder, yRest, (float)this.texW, (float)this.texH);
        }
        return width;
    }
    
    @Override
    public GuiElementScalable shift(final int xd, final int yd) {
        final GuiElementScalable element = new GuiElementScalable(this.x + xd, this.y + yd, this.w, this.h);
        element.setTextureSize(this.texW, this.texH);
        return element;
    }
}
