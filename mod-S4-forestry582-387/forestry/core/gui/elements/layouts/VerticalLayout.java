// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import java.util.Iterator;
import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class VerticalLayout extends AbstractElementLayout
{
    public VerticalLayout(final int width) {
        this(0, 0, width);
    }
    
    public VerticalLayout(final int xPos, final int yPos, final int width) {
        super(xPos, yPos, width, 0);
    }
    
    @Override
    public <E extends IGuiElement> E add(final E element) {
        this.elements.add(element);
        element.setParent(this);
        element.setYPosition(this.height);
        this.setHeight(this.height + (element.getHeight() + this.distance));
        element.onCreation();
        return element;
    }
    
    @Override
    public <E extends IGuiElement> E remove(final E element) {
        this.elements.remove(element);
        this.setHeight(this.height - (element.getHeight() + this.distance));
        element.setYPosition(0);
        element.onDeletion();
        return element;
    }
    
    public void layout() {
        this.height = 0;
        for (final IGuiElement element : this.elements) {
            element.setYPosition(this.height);
            this.setHeight(this.height + (element.getHeight() + this.distance));
        }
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
}
