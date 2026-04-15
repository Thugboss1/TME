// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.popup;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.awt.Color;
import de.keksuccino.konkrete.gui.screens.popup.NotificationPopup;

public class FMNotificationPopup extends NotificationPopup
{
    public FMNotificationPopup(final int width, final Color color, final int backgroundAlpha, final Runnable callback, final String... text) {
        super(width, color, backgroundAlpha, callback, text);
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        UIBase.colorizeButton(b);
    }
}
