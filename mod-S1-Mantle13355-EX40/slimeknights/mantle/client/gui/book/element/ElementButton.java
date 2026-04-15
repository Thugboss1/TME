// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

public abstract class ElementButton extends SizedBookElement
{
    protected final IButtonClickHandler callback;
    public final int buttonId;
    
    public ElementButton(final int buttonId, final int x, final int y, final int width, final int height, final IButtonClickHandler callback) {
        super(x, y, width, height);
        this.callback = callback;
        this.buttonId = buttonId;
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.callback != null && this.isHovered(mouseX, mouseY)) {
            this.callback.onButtonClick(this.buttonId, this);
        }
    }
}
