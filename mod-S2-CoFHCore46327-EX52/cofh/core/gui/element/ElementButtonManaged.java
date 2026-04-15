// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import net.minecraft.client.renderer.GlStateManager;
import cofh.core.gui.GuiContainerCore;

public abstract class ElementButtonManaged extends ElementButtonBase
{
    private String _text;
    
    public ElementButtonManaged(final GuiContainerCore containerScreen, final int posX, final int posY, final int sizeX, final int sizeY, final String text) {
        super(containerScreen, posX, posY, sizeX, sizeY);
        this._text = text;
    }
    
    public void setText(final String text) {
        this._text = text;
    }
    
    public String getText() {
        return this._text;
    }
    
    protected void bindTexture(final int mouseX, final int mouseY) {
        if (!this.isEnabled()) {
            this.gui.bindTexture(ElementButtonManaged.DISABLED);
        }
        else if (this.intersectsWith(mouseX, mouseY)) {
            this.gui.bindTexture(ElementButtonManaged.HOVER);
        }
        else {
            this.gui.bindTexture(ElementButtonManaged.ENABLED);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        this.bindTexture(mouseX, mouseY);
        this.drawTexturedModalRect(this.posX, this.posY, 0, 0, this.sizeX / 2, this.sizeY / 2);
        this.drawTexturedModalRect(this.posX, this.posY + this.sizeY / 2, 0, 256 - this.sizeY / 2, this.sizeX / 2, this.sizeY / 2);
        this.drawTexturedModalRect(this.posX + this.sizeX / 2, this.posY, 256 - this.sizeX / 2, 0, this.sizeX / 2, this.sizeY / 2);
        this.drawTexturedModalRect(this.posX + this.sizeX / 2, this.posY + this.sizeY / 2, 256 - this.sizeX / 2, 256 - this.sizeY / 2, this.sizeX / 2, this.sizeY / 2);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
        final String text = this.getFontRenderer().func_78269_a(this._text, this.sizeX - 4);
        this.drawCenteredString(this.getFontRenderer(), text, this.posX + this.sizeX / 2, this.posY + (this.sizeY - 8) / 2, this.getTextColor(mouseX, mouseY));
    }
    
    protected int getTextColor(final int mouseX, final int mouseY) {
        if (!this.isEnabled()) {
            return -6250336;
        }
        if (this.intersectsWith(mouseX, mouseY)) {
            return 16777120;
        }
        return 14737632;
    }
    
    @Override
    public abstract void onClick();
}
