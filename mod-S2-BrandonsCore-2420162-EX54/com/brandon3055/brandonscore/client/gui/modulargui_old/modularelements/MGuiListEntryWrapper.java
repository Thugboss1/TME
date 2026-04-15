// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiListEntryWrapper extends MGuiListEntry
{
    private final MGuiElementBase element;
    private boolean lockXPos;
    
    public MGuiListEntryWrapper(final IModularGui modularGui, final MGuiElementBase element) {
        super(modularGui);
        this.lockXPos = false;
        this.addChild(this.element = element);
        this.xSize = element.xSize;
        this.ySize = element.ySize;
    }
    
    @Override
    public int getEntryHeight() {
        return this.element.ySize;
    }
    
    @Override
    public void moveEntry(int newXPos, final int newYPos) {
        if (this.lockXPos) {
            newXPos = this.element.xPos;
        }
        this.moveBy(newXPos - this.xPos, newYPos - this.yPos);
    }
    
    public MGuiListEntryWrapper setLockXPos(final boolean lockXPos) {
        this.lockXPos = lockXPos;
        return this;
    }
}
