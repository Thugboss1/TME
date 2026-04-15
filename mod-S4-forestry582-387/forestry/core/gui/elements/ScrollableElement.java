// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import java.util.Collection;
import com.google.common.collect.Lists;
import forestry.api.gui.events.GuiEvent;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElement;
import forestry.core.gui.widgets.IScrollable;
import forestry.core.gui.elements.layouts.ElementGroup;

public class ScrollableElement extends ElementGroup implements IScrollable
{
    @Nullable
    private IGuiElement content;
    private float scrollPercentage;
    private float step;
    
    public ScrollableElement(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
        this.addSelfEventHandler(GuiEvent.WheelEvent.class, event -> {});
    }
    
    public int getInvisibleArea() {
        this.step = 6.0f;
        if (this.content == null) {
            return 0;
        }
        return (int)((this.content.getHeight() - this.height) / this.step);
    }
    
    protected void movePercentage(final float percentage) {
        this.scrollPercentage = percentage * this.step;
    }
    
    @Override
    public void onScroll(final int value) {
        this.scrollPercentage = value * this.step;
        if (this.content != null) {
            this.content.setOffset(0, -(int)this.scrollPercentage);
        }
    }
    
    public void setContent(@Nullable final IGuiElement content) {
        this.content = content;
        if (content != null) {
            content.setCroppedZone(this, 0, 0, this.width, this.height);
        }
    }
    
    @Override
    public void clear() {
        this.remove((Collection<IGuiElement>)Lists.newArrayList((Iterable)this.elements));
    }
    
    @Override
    public boolean isFocused(final int mouseX, final int mouseY) {
        return this.isMouseOver();
    }
}
