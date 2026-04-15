// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.List;
import java.util.ArrayList;
import com.creativemd.creativecore.client.avatar.Avatar;

public abstract class GuiAvatarButton extends GuiAvatarLabelClickable
{
    public GuiAvatarButton(final String caption, final int x, final int y, final Avatar avatar) {
        super(caption, x, y, -1, avatar);
    }
    
    public GuiAvatarButton(final String name, final String caption, final int x, final int y, final int width, final int height, final Avatar avatar) {
        super(name, caption, x, y, -1, avatar, true);
        this.width = width + this.getContentOffset() * 2;
        this.height = height + this.getContentOffset() * 2;
    }
    
    public GuiAvatarButton(final String caption, final int x, final int y, final int width, final int height, final Avatar avatar) {
        this(caption, caption, x, y, width, height, avatar);
    }
    
    @Override
    public boolean hasBorder() {
        return true;
    }
    
    @Override
    public boolean hasBackground() {
        return true;
    }
    
    @Override
    public ArrayList<String> getTooltip() {
        final ArrayList<String> tooltip = new ArrayList<String>();
        tooltip.add(this.caption);
        return tooltip;
    }
}
