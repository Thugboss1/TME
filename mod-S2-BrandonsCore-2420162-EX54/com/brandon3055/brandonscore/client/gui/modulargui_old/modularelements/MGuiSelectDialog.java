// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;

public class MGuiSelectDialog extends MGuiList
{
    public IMGuiListener listener;
    public MGuiLabel label;
    public MGuiElementBase selected;
    private List<MGuiElementBase> options;
    
    public MGuiSelectDialog(final IModularGui modularGui) {
        super(modularGui);
        this.selected = null;
        this.options = new ArrayList<MGuiElementBase>();
    }
    
    public MGuiSelectDialog(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.selected = null;
        this.options = new ArrayList<MGuiElementBase>();
    }
    
    public MGuiSelectDialog(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.selected = null;
        this.options = new ArrayList<MGuiElementBase>();
    }
    
    @Override
    public void initElement() {
        super.initElement();
        if (this.scrollBar != null) {
            this.scrollBar.parentScrollable = this;
        }
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, -9408400, -16777216);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            for (final MGuiElementBase option : this.options) {
                if (option.isMouseOver(mouseX, mouseY)) {
                    if (this.listener != null) {
                        this.listener.onMGuiEvent("SELECTOR_PICK", option);
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public MGuiSelectDialog setListener(final IMGuiListener listener) {
        this.listener = listener;
        return this;
    }
    
    public MGuiSelectDialog setOptions(final List<MGuiElementBase> options) {
        return this.setOptions(options, false);
    }
    
    public MGuiSelectDialog setOptions(final List<MGuiElementBase> options, final boolean lockXPos) {
        this.options = options;
        this.childElements.clear();
        this.xSize = 10;
        for (final MGuiElementBase option : options) {
            if (lockXPos) {
                final int offset = option.xPos - this.xPos;
                if (option.xSize + offset > this.xSize - 11) {
                    this.xSize = option.xSize + 11 + offset;
                }
            }
            else if (option.xSize > this.xSize - 12) {
                this.xSize = option.xSize + 12;
            }
            final MGuiListEntryWrapper wrapper = new MGuiListEntryWrapper(this.modularGui, option);
            wrapper.setLockXPos(lockXPos);
            this.addEntry(wrapper);
        }
        this.initScrollBar();
        this.scrollBar.parentScrollable = this;
        final MGuiScrollBar scrollBar = this.scrollBar;
        --scrollBar.xPos;
        return this;
    }
    
    public void setLabel(final MGuiLabel label) {
        this.label = label;
    }
}
