// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.element;

import cofh.thermalexpansion.init.TEProps;
import cofh.core.gui.GuiContainerCore;

public class ElementSlotOverlayQuad extends ElementSlotOverlay
{
    public ElementSlotOverlayQuad(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
        this.texture = TEProps.textureGuiSlots4;
    }
    
    public ElementSlotOverlayQuad setSlotInfo(final SlotColor color, final SlotRender render) {
        this.slotColor = color;
        this.slotRender = render;
        return this;
    }
    
    @Override
    protected void drawSlotNoBorder(final int x, final int y) {
        this.sizeX = 34;
        this.sizeY = 34;
        int offsetX = 6;
        final int offsetY = 6 + this.slotColor.ordinal() * 42;
        switch (this.slotRender) {
            case TOP: {
                offsetX += 42;
                break;
            }
            case BOTTOM: {
                offsetX += 84;
                break;
            }
        }
        this.gui.func_73729_b(x, y, offsetX, offsetY, this.sizeX, this.sizeY);
    }
    
    @Override
    protected void drawSlotWithBorder(int x, int y) {
        final int sizeX = 38;
        final int sizeY = 38;
        int offsetX = 4;
        final int offsetY = 4 + this.slotColor.ordinal() * 42;
        x -= 2;
        y -= 2;
        switch (this.slotRender) {
            case TOP: {
                offsetX += 42;
                break;
            }
            case BOTTOM: {
                offsetX += 84;
                break;
            }
        }
        this.gui.func_73729_b(x, y, offsetX, offsetY, sizeX, sizeY);
    }
}
