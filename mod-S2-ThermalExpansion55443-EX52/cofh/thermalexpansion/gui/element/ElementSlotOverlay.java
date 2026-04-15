// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.element;

import cofh.core.init.CoreProps;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TEProps;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementBase;

public class ElementSlotOverlay extends ElementBase
{
    protected SlotColor slotColor;
    protected SlotType slotType;
    protected SlotRender slotRender;
    
    public ElementSlotOverlay(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
        this.texture = TEProps.textureGuiCommon;
    }
    
    public ElementSlotOverlay setSlotInfo(final SlotColor color, final SlotType type, final SlotRender render) {
        this.slotColor = color;
        this.slotType = type;
        this.slotRender = render;
        return this;
    }
    
    public ElementSlotOverlay setSlotColor(final SlotColor color) {
        this.slotColor = color;
        return this;
    }
    
    public ElementSlotOverlay setSlotRender(final SlotRender render) {
        this.slotRender = render;
        return this;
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
    
    protected void drawSlotNoBorder(final int x, int y) {
        this.sizeX = 0;
        this.sizeY = 0;
        int offsetX = this.slotColor.ordinal() / 3 * 128;
        int offsetY = this.slotColor.ordinal() % 3 * 32;
        switch (this.slotType) {
            case STANDARD: {
                this.sizeX = 16;
                this.sizeY = 16;
                offsetX += 8;
                offsetY += 8;
                break;
            }
            case OUTPUT: {
                this.sizeX = 24;
                this.sizeY = 24;
                offsetX += 36;
                offsetY += 4;
                break;
            }
            case OUTPUT_DOUBLE: {
                this.sizeX = 42;
                this.sizeY = 24;
                offsetX += 75;
                offsetY += 4;
                break;
            }
            case TANK: {
                this.sizeX = 16;
                this.sizeY = 60;
                offsetX = this.slotColor.ordinal() * 32 + 8;
                offsetY = 98;
                break;
            }
            case TANK_SHORT: {
                this.sizeX = 16;
                this.sizeY = 30;
                offsetX = this.slotColor.ordinal() * 32 + 8;
                offsetY = 162;
                break;
            }
        }
        switch (this.slotRender) {
            case TOP: {
                this.sizeY /= 2;
                break;
            }
            case BOTTOM: {
                this.sizeY /= 2;
                y += this.sizeY;
                offsetY += this.sizeY;
                break;
            }
        }
        this.gui.func_73729_b(x, y, offsetX, offsetY, this.sizeX, this.sizeY);
    }
    
    protected void drawSlotWithBorder(int x, int y) {
        int sizeX = 32;
        int sizeY = 32;
        int offsetX = this.slotColor.ordinal() / 3 * 128;
        int offsetY = this.slotColor.ordinal() % 3 * 32;
        offsetX += this.slotType.ordinal() * 32;
        switch (this.slotType) {
            case STANDARD: {
                x -= 8;
                y -= 8;
                break;
            }
            case OUTPUT: {
                x -= 4;
                y -= 4;
                break;
            }
            case OUTPUT_DOUBLE: {
                sizeX = 64;
                x -= 11;
                y -= 4;
                break;
            }
            case TANK: {
                sizeY = 64;
                offsetX = this.slotColor.ordinal() * 32;
                offsetY = 96;
                x -= 8;
                y -= 2;
                break;
            }
            case TANK_SHORT: {
                sizeY = 34;
                offsetX = this.slotColor.ordinal() * 32;
                offsetY = 160;
                x -= 8;
                y -= 2;
                break;
            }
        }
        switch (this.slotRender) {
            case TOP: {
                sizeY /= 2;
                break;
            }
            case BOTTOM: {
                sizeY /= 2;
                y += sizeY;
                offsetY += sizeY;
                break;
            }
        }
        this.gui.func_73729_b(x, y, offsetX, offsetY, sizeX, sizeY);
    }
    
    public enum SlotColor
    {
        BLUE, 
        RED, 
        YELLOW, 
        ORANGE, 
        GREEN, 
        PURPLE;
    }
    
    public enum SlotType
    {
        STANDARD, 
        OUTPUT, 
        OUTPUT_DOUBLE, 
        TANK, 
        TANK_SHORT;
    }
    
    public enum SlotRender
    {
        TOP, 
        BOTTOM, 
        FULL;
    }
}
