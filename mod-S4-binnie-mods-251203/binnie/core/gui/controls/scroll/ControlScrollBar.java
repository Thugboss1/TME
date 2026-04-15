// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.scroll;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.Control;

public class ControlScrollBar extends Control
{
    protected final IControlScrollable scrollable;
    
    public ControlScrollBar(final ControlScroll parent) {
        this(parent, 0, 0, parent.getSize().xPos(), parent.getSize().yPos(), parent.getScrollableWidget());
    }
    
    public ControlScrollBar(final IWidget parent, final int x, final int y, final int w, final int h, final IControlScrollable scrollable2) {
        super(parent, x, y, w, h);
        this.scrollable = scrollable2;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler(EventMouse.Drag.class, event -> this.scrollable.movePercentage(event.getDy() / (this.getHeight() - this.getBarHeight())));
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            final float shownPercentage = this.scrollable.getPercentageShown();
            final float percentageIndex = this.scrollable.getPercentageIndex();
            final float minPercent = (1.0f - shownPercentage) * percentageIndex;
            final float maxPercent = minPercent + shownPercentage;
            final float clickedPercentage = this.getRelativeMousePosition().yPos() / (this.getHeight() - 2.0f);
            final float clickedPercentage2 = Math.max(Math.min(clickedPercentage, 1.0f), 0.0f);
            if (clickedPercentage2 > maxPercent) {
                this.scrollable.setPercentageIndex((clickedPercentage2 - shownPercentage) / (1.0f - shownPercentage));
            }
            if (clickedPercentage2 < minPercent) {
                this.scrollable.setPercentageIndex(clickedPercentage2 / (1.0f - shownPercentage));
            }
        });
    }
    
    @Override
    public boolean isEnabled() {
        return this.scrollable.getPercentageShown() < 0.99f;
    }
    
    public int getBarHeight() {
        return Math.round(this.getHeight() * this.scrollable.getPercentageShown());
    }
    
    protected Area getRenderArea() {
        int height = this.getBarHeight();
        if (height < 6) {
            height = 6;
        }
        final int yOffset = Math.round((this.getHeight() - this.getBarHeight()) * this.scrollable.getPercentageIndex());
        return new Area(0, yOffset, this.getSize().xPos(), height);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        final Area renderArea = this.getRenderArea();
        Object texture = CraftGUITexture.SCROLL_DISABLED;
        if (this.isMouseOver()) {
            texture = CraftGUITexture.SCROLL_HIGHLIGHTED;
        }
        else if (this.isEnabled()) {
            texture = CraftGUITexture.SCROLL;
        }
        CraftGUI.RENDER.texture(texture, renderArea);
    }
}
