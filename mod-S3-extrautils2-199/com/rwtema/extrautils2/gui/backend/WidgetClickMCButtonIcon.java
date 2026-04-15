// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureManager;

public abstract class WidgetClickMCButtonIcon extends WidgetClickMCButtonBase
{
    public WidgetClickMCButtonIcon(final int x, final int y) {
        super(x, y, 18, 18);
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        gui.renderStack(this.getStack(), guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
    }
    
    protected abstract ItemStack getStack();
}
