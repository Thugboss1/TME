// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import forestry.core.gui.Drawable;

public class DrawableElement extends GuiElement
{
    private final Drawable drawable;
    
    public DrawableElement(final Drawable drawable) {
        this(0, 0, drawable);
    }
    
    public DrawableElement(final int xPos, final int yPos, final Drawable drawable) {
        super(xPos, yPos, drawable.uWidth, drawable.vHeight);
        this.drawable = drawable;
    }
    
    public DrawableElement(final int xPos, final int yPos, final int width, final int height, final Drawable drawable) {
        super(xPos, yPos, width, height);
        this.drawable = drawable;
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        this.drawable.draw(0, 0, this.width, this.height);
    }
}
