// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import java.util.Collection;
import java.util.Iterator;
import forestry.api.gui.GuiElementAlignment;
import forestry.api.gui.IGuiElement;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.api.gui.IElementGroup;
import forestry.api.gui.IElementLayout;
import java.util.List;
import forestry.api.gui.IElementLayoutHelper;

public class ElementLayoutHelper implements IElementLayoutHelper
{
    private final List<IElementLayout> layouts;
    private final LayoutFactory layoutFactory;
    private final int width;
    private final int height;
    private final IElementGroup parent;
    private int xOffset;
    private int yOffset;
    @Nullable
    private IElementLayout currentLayout;
    private boolean horizontal;
    
    public ElementLayoutHelper(final LayoutFactory layoutFactory, final int width, final int height, final IElementGroup parent) {
        this.layouts = new ArrayList<IElementLayout>();
        this.layoutFactory = layoutFactory;
        this.width = width;
        this.height = height;
        this.parent = parent;
    }
    
    @Override
    public boolean add(final IGuiElement element) {
        if (this.currentLayout == null) {
            this.layouts.add(this.currentLayout = this.layoutFactory.createLayout(0, 0));
            this.horizontal = (this.currentLayout instanceof VerticalLayout);
        }
        int groupWidth = this.currentLayout.getWidth();
        int groupHeight = this.currentLayout.getHeight();
        final int eleWidth = element.getX() + element.getWidth();
        final int eleHeight = element.getY() + element.getHeight();
        if (this.horizontal) {
            if (this.yOffset >= this.height) {
                if (this.width != 0 && this.xOffset > this.width) {
                    return false;
                }
                this.xOffset += this.currentLayout.getWidth();
                this.layouts.add(this.currentLayout = this.layoutFactory.createLayout(0, 0));
                groupHeight = this.currentLayout.getHeight();
            }
            groupHeight += eleHeight;
            this.yOffset = groupHeight;
        }
        else {
            if (this.xOffset >= this.width) {
                if (this.height != 0 && this.yOffset > this.height) {
                    return false;
                }
                this.yOffset += this.currentLayout.getHeight();
                this.layouts.add(this.currentLayout = this.layoutFactory.createLayout(0, 0));
                groupWidth = this.currentLayout.getWidth();
            }
            groupWidth += eleWidth;
            this.xOffset = groupWidth;
        }
        this.currentLayout.add(element);
        return true;
    }
    
    @Override
    public void finish(final boolean center) {
        for (final IGuiElement element : this.layouts) {
            if (center) {
                element.setAlign(GuiElementAlignment.TOP_CENTER);
            }
            this.parent.add(element);
        }
        this.clear();
    }
    
    @Override
    public void clear() {
        this.layouts.clear();
        this.currentLayout = null;
        this.xOffset = 0;
        this.yOffset = 0;
    }
    
    @Override
    public Collection<IElementLayout> layouts() {
        return this.layouts;
    }
}
