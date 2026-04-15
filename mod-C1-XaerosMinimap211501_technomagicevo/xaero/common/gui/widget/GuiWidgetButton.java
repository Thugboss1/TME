// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiButton;

public abstract class GuiWidgetButton extends GuiButton
{
    public GuiWidgetButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final String buttonText) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
    }
    
    public abstract void onClick(final WidgetScreen p0);
}
