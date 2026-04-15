// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.element;

import cofh.core.init.CoreProps;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TEProps;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementBase;

public class ElementSlotOverlayCrafter extends ElementBase
{
    public ElementSlotOverlayCrafter(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
        this.texture = TEProps.textureGuiSlotsCrafter;
    }
    
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        if (!this.isVisible()) {
            return;
        }
        RenderHelper.bindTexture(this.texture);
        if (CoreProps.enableGUISlotBorders) {
            this.drawSlotWithBorder(this.posX, this.posY);
        }
        else {
            this.drawSlotNoBorder(this.posX, this.posY);
        }
    }
    
    public void drawForeground(final int mouseX, final int mouseY) {
    }
    
    public boolean intersectsWith(final int mouseX, final int mouseY) {
        return false;
    }
    
    protected void drawSlotNoBorder(final int x, final int y) {
        this.sizeX = 160;
        this.sizeY = 34;
        final int offsetX = 8;
        final int offsetY = 198;
        this.gui.func_73729_b(x, y, offsetX, offsetY, this.sizeX, this.sizeY);
    }
    
    protected void drawSlotWithBorder(int x, int y) {
        final int sizeX = 164;
        final int sizeY = 38;
        final int offsetX = 6;
        final int offsetY = 196;
        x -= 2;
        y -= 2;
        this.gui.func_73729_b(x, y, offsetX, offsetY, sizeX, sizeY);
    }
}
