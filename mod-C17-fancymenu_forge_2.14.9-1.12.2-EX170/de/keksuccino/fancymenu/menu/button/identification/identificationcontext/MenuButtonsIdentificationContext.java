// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.identification.identificationcontext;

import javax.annotation.Nullable;
import de.keksuccino.fancymenu.menu.button.ButtonData;

public abstract class MenuButtonsIdentificationContext
{
    public abstract Class getMenu();
    
    @Nullable
    protected abstract String getRawCompatibilityIdentifierForButton(final ButtonData p0);
    
    public String getCompatibilityIdentifierForButton(final ButtonData data) {
        final String s = this.getRawCompatibilityIdentifierForButton(data);
        if (s != null) {
            return "button_compatibility_id:" + s;
        }
        return null;
    }
}
