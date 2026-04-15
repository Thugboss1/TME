// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawableStatic;

public class DrawableResource implements IDrawableStatic
{
    private final ResourceLocation resourceLocation;
    private final int textureWidth;
    private final int textureHeight;
    private final int u;
    private final int v;
    private final int width;
    private final int height;
    private final int paddingTop;
    private final int paddingBottom;
    private final int paddingLeft;
    private final int paddingRight;
    
    public DrawableResource(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height, final int paddingTop, final int paddingBottom, final int paddingLeft, final int paddingRight, final int textureWidth, final int textureHeight) {
        this.resourceLocation = resourceLocation;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.u = u;
        this.v = v;
        this.width = width;
        this.height = height;
        this.paddingTop = paddingTop;
        this.paddingBottom = paddingBottom;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight;
    }
    
    @Override
    public int getWidth() {
        return this.width + this.paddingLeft + this.paddingRight;
    }
    
    @Override
    public int getHeight() {
        return this.height + this.paddingTop + this.paddingBottom;
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.draw(minecraft, xOffset, yOffset, 0, 0, 0, 0);
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final int maskTop, final int maskBottom, final int maskLeft, final int maskRight) {
        minecraft.func_110434_K().func_110577_a(this.resourceLocation);
        final int x = xOffset + this.paddingLeft + maskLeft;
        final int y = yOffset + this.paddingTop + maskTop;
        final int u = this.u + maskLeft;
        final int v = this.v + maskTop;
        final int width = this.width - maskRight - maskLeft;
        final int height = this.height - maskBottom - maskTop;
        Gui.func_146110_a(x, y, (float)u, (float)v, width, height, (float)this.textureWidth, (float)this.textureHeight);
    }
}
