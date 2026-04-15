// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.gui.GuiContainerCore;

public class ElementButton extends ElementButtonBase
{
    private int sheetX;
    private int sheetY;
    private int hoverX;
    private int hoverY;
    private int disabledX;
    private int disabledY;
    private boolean tooltipLocalized;
    private boolean managedClicks;
    private String tooltip;
    
    public ElementButton(final GuiContainerCore gui, final int posX, final int posY, final int sizeX, final int sizeY, final int sheetX, final int sheetY, final int hoverX, final int hoverY, final String texture) {
        super(gui, posX, posY, sizeX, sizeY);
        this.disabledX = 0;
        this.disabledY = 0;
        this.setGuiManagedClicks(this.tooltipLocalized = false);
        this.setTexture(texture, this.texW, this.texH);
        this.sheetX = sheetX;
        this.sheetY = sheetY;
        this.hoverX = hoverX;
        this.hoverY = hoverY;
    }
    
    public ElementButton(final GuiContainerCore gui, final int posX, final int posY, final int sizeX, final int sizeY, final int sheetX, final int sheetY, final int hoverX, final int hoverY, final int disabledX, final int disabledY, final String texture) {
        this(gui, posX, posY, sizeX, sizeY, sheetX, sheetY, hoverX, hoverY, texture);
        this.disabledX = disabledX;
        this.disabledY = disabledY;
    }
    
    public ElementButton(final GuiContainerCore gui, final int posX, final int posY, final String name, final int sheetX, final int sheetY, final int hoverX, final int hoverY, final int sizeX, final int sizeY, final String texture) {
        super(gui, posX, posY, sizeX, sizeY);
        this.disabledX = 0;
        this.disabledY = 0;
        this.tooltipLocalized = false;
        this.setGuiManagedClicks(true);
        this.setName(name);
        this.setTexture(texture, this.texW, this.texH);
        this.sheetX = sheetX;
        this.sheetY = sheetY;
        this.hoverX = hoverX;
        this.hoverY = hoverY;
    }
    
    public ElementButton(final GuiContainerCore gui, final int posX, final int posY, final String name, final int sheetX, final int sheetY, final int hoverX, final int hoverY, final int disabledX, final int disabledY, final int sizeX, final int sizeY, final String texture) {
        this(gui, posX, posY, name, sheetX, sheetY, hoverX, hoverY, sizeX, sizeY, texture);
        this.disabledX = disabledX;
        this.disabledY = disabledY;
    }
    
    public ElementButton setGuiManagedClicks(final boolean managed) {
        this.managedClicks = managed;
        return this;
    }
    
    public ElementButton clearToolTip() {
        this.tooltip = null;
        return this;
    }
    
    public ElementButton setToolTip(final String tooltip) {
        this.tooltip = tooltip;
        return this;
    }
    
    public ElementButton setToolTipLocalized(final boolean localized) {
        this.tooltipLocalized = localized;
        return this;
    }
    
    public ElementButton setToolTipLocalized(final String tooltip) {
        return this.setToolTip(tooltip).setToolTipLocalized(true);
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.bindTexture(this.texture);
        if (this.isEnabled()) {
            if (this.intersectsWith(mouseX, mouseY)) {
                this.drawTexturedModalRect(this.posX, this.posY, this.hoverX, this.hoverY, this.sizeX, this.sizeY);
            }
            else {
                this.drawTexturedModalRect(this.posX, this.posY, this.sheetX, this.sheetY, this.sizeX, this.sizeY);
            }
        }
        else {
            this.drawTexturedModalRect(this.posX, this.posY, this.disabledX, this.disabledY, this.sizeX, this.sizeY);
        }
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
    
    @Override
    public void onClick() {
    }
    
    @Override
    public boolean onMousePressed(final int x, final int y, final int mouseButton) {
        if (!this.managedClicks) {
            return super.onMousePressed(x, y, mouseButton);
        }
        if (this.isEnabled()) {
            this.gui.handleElementButtonClick(this.getName(), mouseButton);
            return true;
        }
        return false;
    }
    
    public void setSheetX(final int pos) {
        this.sheetX = pos;
    }
    
    public void setSheetY(final int pos) {
        this.sheetY = pos;
    }
    
    public void setHoverX(final int pos) {
        this.hoverX = pos;
    }
    
    public void setHoverY(final int pos) {
        this.hoverY = pos;
    }
    
    public ElementButton setDisabledX(final int pos) {
        this.disabledX = pos;
        return this;
    }
    
    public ElementButton setDisabledY(final int pos) {
        this.disabledY = pos;
        return this;
    }
    
    public void setActive() {
        this.setEnabled(true);
    }
    
    public void setDisabled() {
        this.setEnabled(false);
    }
}
