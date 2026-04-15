// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiButton;

public abstract class GuiActionButton extends GuiButton
{
    public GuiActionButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText) {
        super(0, x, y, widthIn, heightIn, buttonText);
    }
    
    public void press() {
        if (this.field_146124_l) {
            this.onPress();
        }
    }
    
    protected abstract void onPress();
}
