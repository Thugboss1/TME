// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.client.avatar.Avatar;

public class GuiAvatarLabel extends GuiAvatarLabelClickable
{
    public GuiAvatarLabel(final String name, final String title, final int x, final int y, final int color, final Avatar avatar, final boolean avatarLeft) {
        super(name, title, x, y, color, avatar, avatarLeft);
    }
    
    public GuiAvatarLabel(final String title, final int x, final int y, final int color, final Avatar avatar) {
        this(title, title, x, y, color, avatar, true);
    }
    
    @Override
    public void onClicked(final int x, final int y, final int button) {
    }
}
