// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import java.util.Iterator;
import forestry.api.gui.IGuiElement;

public class HorizontalLayout extends AbstractElementLayout
{
    public HorizontalLayout(final int xPos, final int yPos, final int height) {
        super(xPos, yPos, 0, height);
    }
    
    @Override
    public <E extends IGuiElement> E add(final E element) {
        this.elements.add(element);
        element.setParent(this);
        element.setXPosition(this.width);
        this.setWidth(this.width + (element.getWidth() + this.distance));
        element.onCreation();
        return element;
    }
    
    @Override
    public <E extends IGuiElement> E remove(final E element) {
        this.elements.remove(element);
        this.setWidth(this.width - (element.getWidth() + this.distance));
        element.setXPosition(0);
        element.onDeletion();
        return element;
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
