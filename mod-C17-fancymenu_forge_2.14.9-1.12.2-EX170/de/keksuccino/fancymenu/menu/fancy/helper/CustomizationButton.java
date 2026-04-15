// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;

public class CustomizationButton extends AdvancedButton
{
    public CustomizationButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final AdvancedButton.IPressable onPress) {
        super(x, y, widthIn, heightIn, buttonText, onPress);
        this.ignoreBlockedInput = true;
        this.ignoreLeftMouseDownClickBlock = true;
        this.enableRightclick = true;
        this.setLabelShadow(false);
        UIBase.colorizeButton(this);
    }
    
    public CustomizationButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final boolean b, final AdvancedButton.IPressable onPress) {
        super(x, y, widthIn, heightIn, buttonText, b, onPress);
        this.ignoreBlockedInput = true;
        this.ignoreLeftMouseDownClickBlock = true;
        this.enableRightclick = true;
        this.setLabelShadow(false);
        UIBase.colorizeButton(this);
    }
    
    public static boolean isCustomizationButton(final GuiButton w) {
        return w instanceof CustomizationButton;
    }
}
