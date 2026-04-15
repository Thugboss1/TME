// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.Minecraft;
import java.util.Arrays;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiHoverPopup extends MGuiElementBase
{
    public List<String> hoverText;
    public int hoverDelay;
    public int hoverTime;
    public boolean mouseOver;
    
    public MGuiHoverPopup(final IModularGui modularGui) {
        super(modularGui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
    }
    
    public MGuiHoverPopup(final IModularGui modularGui, final MGuiElementBase parent) {
        super(modularGui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
        this.parent = parent;
    }
    
    public MGuiHoverPopup(final IModularGui gui, final String[] toolTip) {
        super(gui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
        this.hoverText = Arrays.asList(toolTip);
    }
    
    public MGuiHoverPopup(final IModularGui gui, final List<String> toolTip) {
        super(gui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
        this.hoverText = toolTip;
    }
    
    public MGuiHoverPopup(final IModularGui gui, final String[] toolTip, final MGuiElementBase parent) {
        super(gui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
        this.hoverText = Arrays.asList(toolTip);
        this.parent = parent;
    }
    
    public MGuiHoverPopup(final IModularGui gui, final List<String> toolTip, final MGuiElementBase parent) {
        super(gui);
        this.hoverText = null;
        this.hoverDelay = 10;
        this.mouseOver = false;
        this.hoverText = toolTip;
        this.parent = parent;
    }
    
    public MGuiHoverPopup setParent(final MGuiElementBase parent) {
        this.parent = parent;
        return this;
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.mouseOver = (this.parent != null && this.parent.isMouseOver(mouseX, mouseY));
        final List<String> hoverText = this.getToolTip();
        if (this.mouseOver && this.hoverTime >= this.hoverDelay && hoverText != null && !hoverText.isEmpty()) {
            this.drawHoveringText(hoverText, mouseX, mouseY, minecraft.field_71466_p, this.modularGui.screenWidth(), this.modularGui.screenHeight());
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public MGuiHoverPopup setHoverText(final String[] toolTip) {
        this.hoverText = Arrays.asList(toolTip);
        return this;
    }
    
    public MGuiHoverPopup setHoverText(final List<String> toolTip) {
        this.hoverText = toolTip;
        return this;
    }
    
    public List<String> getToolTip() {
        return this.hoverText;
    }
    
    public MGuiHoverPopup setHoverDelay(final int hoverDelay) {
        this.hoverDelay = hoverDelay;
        return this;
    }
    
    @Override
    public boolean onUpdate() {
        if (this.mouseOver) {
            ++this.hoverTime;
        }
        else {
            this.hoverTime = 0;
        }
        return super.onUpdate();
    }
}
