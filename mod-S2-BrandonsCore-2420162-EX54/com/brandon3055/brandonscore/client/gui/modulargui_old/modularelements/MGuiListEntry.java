// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public abstract class MGuiListEntry extends MGuiElementBase
{
    protected MGuiList list;
    
    public MGuiListEntry(final IModularGui modularGui) {
        super(modularGui);
    }
    
    public MGuiListEntry(final IModularGui modularGui, final int ySize) {
        super(modularGui, 0, 0, 0, ySize);
    }
    
    public abstract int getEntryHeight();
    
    @Override
    public MGuiElementBase setEnabled(final boolean enabled) {
        super.setEnabled(enabled);
        this.list.schedualUpdate();
        return this;
    }
    
    public abstract void moveEntry(final int p0, final int p1);
    
    public void setList(final MGuiList list) {
        this.list = list;
    }
}
