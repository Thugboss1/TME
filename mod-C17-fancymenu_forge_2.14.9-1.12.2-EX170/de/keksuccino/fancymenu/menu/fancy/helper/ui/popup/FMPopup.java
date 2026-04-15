// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.popup;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.gui.screens.popup.Popup;

public class FMPopup extends Popup
{
    public FMPopup(final int backgroundAlpha) {
        super(backgroundAlpha);
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        UIBase.colorizeButton(b);
    }
}
