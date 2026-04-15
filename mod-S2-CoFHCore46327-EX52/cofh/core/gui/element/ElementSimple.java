// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.gui.GuiContainerCore;

public class ElementSimple extends ElementBase
{
    protected int texU;
    protected int texV;
    boolean tooltipLocalized;
    String tooltip;
    
    public ElementSimple(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
        this.texU = 0;
        this.texV = 0;
        this.tooltipLocalized = false;
    }
    
    public ElementSimple setTextureOffsets(final int u, final int v) {
        this.texU = u;
        this.texV = v;
        return this;
    }
    
    public ElementSimple clearToolTip() {
        this.tooltip = null;
        return this;
    }
    
    public ElementSimple setToolTip(final String tooltip) {
        this.tooltip = tooltip;
        return this;
    }
    
    public ElementSimple setToolTipLocalized(final boolean localized) {
        this.tooltipLocalized = localized;
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        RenderHelper.bindTexture(this.texture);
        this.drawTexturedModalRect(this.posX, this.posY, this.texU, this.texV, this.sizeX, this.sizeY);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (this.tooltip != null) {
            if (this.tooltipLocalized) {
                list.add(this.tooltip);
            }
            else {
                list.add(StringHelper.localize(this.tooltip));
            }
        }
    }
}
