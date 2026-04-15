// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;

public class DrawableBlank implements IDrawableStatic, IDrawableAnimated
{
    private final int width;
    private final int height;
    
    public DrawableBlank(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final int maskTop, final int maskBottom, final int maskLeft, final int maskRight) {
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
    }
}
