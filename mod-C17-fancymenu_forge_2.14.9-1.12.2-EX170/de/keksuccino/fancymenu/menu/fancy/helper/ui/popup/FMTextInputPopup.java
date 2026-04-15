// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.popup;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import de.keksuccino.konkrete.gui.screens.popup.TextInputPopup;

public class FMTextInputPopup extends TextInputPopup
{
    public FMTextInputPopup(final Color color, final String title, final CharacterFilter filter, final int backgroundAlpha, final Consumer<String> callback) {
        super(color, title, filter, backgroundAlpha, (Consumer)callback);
    }
    
    public FMTextInputPopup(final Color color, final String title, final CharacterFilter filter, final int backgroundAlpha) {
        super(color, title, filter, backgroundAlpha);
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        UIBase.colorizeButton(b);
    }
}
