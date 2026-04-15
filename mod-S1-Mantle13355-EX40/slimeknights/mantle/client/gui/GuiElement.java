// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiElement
{
    public static int defaultTexW;
    public static int defaultTexH;
    public final int x;
    public final int y;
    public final int w;
    public final int h;
    public int texW;
    public int texH;
    
    public GuiElement(final int x, final int y, final int w, final int h, final int texW, final int texH) {
        this(x, y, w, h);
        this.setTextureSize(texW, texH);
        GuiElement.defaultTexW = texW;
        GuiElement.defaultTexH = texH;
    }
    
    public GuiElement(final int x, final int y, final int w, final int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.setTextureSize(GuiElement.defaultTexW, GuiElement.defaultTexH);
    }
    
    public GuiElement setTextureSize(final int w, final int h) {
        this.texW = w;
        this.texH = h;
        return this;
    }
    
    public GuiElement shift(final int xd, final int yd) {
        return new GuiElement(this.x + xd, this.y + yd, this.w, this.h, this.texW, this.texH);
    }
    
    public int draw(final int xPos, final int yPos) {
        GuiScreen.func_146110_a(xPos, yPos, (float)this.x, (float)this.y, this.w, this.h, (float)this.texW, (float)this.texH);
        return this.w;
    }
    
    static {
        GuiElement.defaultTexW = 256;
        GuiElement.defaultTexH = 256;
    }
    
    public static class Builder
    {
        public int w;
        public int h;
        
        public Builder(final int w, final int h) {
            this.w = w;
            this.h = h;
        }
        
        public GuiElement get(final int x, final int y, final int w, final int h) {
            return new GuiElement(x, y, w, h, this.w, this.h);
        }
    }
}
