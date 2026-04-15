// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.popup;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.function.Consumer;
import java.awt.Color;
import de.keksuccino.konkrete.gui.screens.popup.YesNoPopup;

public class FMYesNoPopup extends YesNoPopup
{
    public FMYesNoPopup(final int width, final Color color, final int backgroundAlpha, final Consumer<Boolean> callback, final String... text) {
        super(width, color, backgroundAlpha, (Consumer)callback, text);
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        UIBase.colorizeButton(b);
    }
}
