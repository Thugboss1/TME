// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import java.util.Iterator;
import forestry.api.gui.IGuiElement;

public class PaneLayout extends ElementGroup
{
    public PaneLayout(final int width, final int height) {
        super(0, 0, width, height);
    }
    
    public PaneLayout(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
    }
    
    @Override
    public int getWidth() {
        if (this.width > 0) {
            return this.width;
        }
        int width = 0;
        for (final IGuiElement element : this.elements) {
            final int elementWidth = element.getWidth();
            if (elementWidth > width) {
                width = elementWidth;
            }
        }
        return width;
    }
    
    @Override
    public int getHeight() {
        if (this.height > 0) {
            return this.height;
        }
        int height = 0;
        for (final IGuiElement element : this.elements) {
            final int elementHeight = element.getHeight();
            if (elementHeight > height) {
                height = elementHeight;
            }
        }
        return height;
    }
}
