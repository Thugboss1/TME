// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.RenderHelper;
import cofh.core.gui.GuiContainerCore;

public class ElementDualScaled extends ElementBase
{
    public int quantity;
    public int mode;
    public boolean background;
    
    public ElementDualScaled(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
        this.background = true;
    }
    
    public ElementDualScaled setBackground(final boolean background) {
        this.background = background;
        return this;
    }
    
    public ElementDualScaled setMode(final int mode) {
        this.mode = mode;
        return this;
    }
    
    public ElementDualScaled setQuantity(final int quantity) {
        this.quantity = quantity;
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        RenderHelper.bindTexture(this.texture);
        if (this.background) {
            this.drawTexturedModalRect(this.posX, this.posY, 0, 0, this.sizeX, this.sizeY);
        }
        switch (this.mode) {
            case 0: {
                this.drawTexturedModalRect(this.posX, this.posY + this.sizeY - this.quantity, this.sizeX, this.sizeY - this.quantity, this.sizeX, this.quantity);
                return;
            }
            case 1: {
                this.drawTexturedModalRect(this.posX, this.posY, this.sizeX, 0, this.quantity, this.sizeY);
                return;
            }
            case 2: {
                this.drawTexturedModalRect(this.posX + this.sizeX - this.quantity, this.posY, this.sizeX + this.sizeX - this.quantity, 0, this.quantity, this.sizeY);
                break;
            }
        }
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
}
