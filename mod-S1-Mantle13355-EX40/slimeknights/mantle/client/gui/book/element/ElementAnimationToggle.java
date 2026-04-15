// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import slimeknights.mantle.client.gui.book.GuiArrow;

public class ElementAnimationToggle extends ElementArrow
{
    private final int arrowColorActive;
    private final int arrowColorInactive;
    private boolean toggled;
    
    public ElementAnimationToggle(final int id, final IButtonClickHandler handler, final int x, final int y, final GuiArrow.ArrowType arrowType, final int arrowColor, final int arrowColorHover, final int arrowColorActive) {
        super(id, handler, x, y, arrowType, arrowColor, arrowColorHover);
        this.toggled = false;
        this.arrowColorInactive = arrowColor;
        this.arrowColorActive = arrowColorActive;
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.callback != null && this.isHovered(mouseX, mouseY) && this.callback.onButtonClick(this.buttonId, this)) {
            this.toggled = !this.toggled;
            this.updateColor();
        }
    }
    
    protected void updateColor() {
        this.button.color = (this.toggled ? this.arrowColorActive : this.arrowColorInactive);
    }
}
