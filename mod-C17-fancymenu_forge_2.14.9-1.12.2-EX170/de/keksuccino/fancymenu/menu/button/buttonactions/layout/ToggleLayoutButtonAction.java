// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.buttonactions.layout;

import de.keksuccino.konkrete.localization.Locals;
import java.util.Iterator;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import com.google.common.io.Files;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomizationProperties;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;

public class ToggleLayoutButtonAction extends ButtonActionContainer
{
    public ToggleLayoutButtonAction() {
        super("fancymenu_buttonaction_toggle_layout");
    }
    
    @Override
    public String getAction() {
        return "toggle_layout";
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public void execute(final String value) {
        if (value != null) {
            final List<MenuCustomizationProperties.LayoutProperties> enabled = MenuCustomizationProperties.getAsLayoutProperties(MenuCustomizationProperties.getProperties());
            final List<MenuCustomizationProperties.LayoutProperties> disabled = MenuCustomizationProperties.getAsLayoutProperties(MenuCustomizationProperties.getDisabledProperties());
            for (final MenuCustomizationProperties.LayoutProperties l : enabled) {
                if (l.path != null) {
                    final String name = Files.getNameWithoutExtension(l.path);
                    if (name.equals(value)) {
                        MenuCustomization.disableLayout(l);
                        return;
                    }
                    continue;
                }
            }
            for (final MenuCustomizationProperties.LayoutProperties l : disabled) {
                if (l.path != null) {
                    final String name = Files.getNameWithoutExtension(l.path);
                    if (name.equals(value)) {
                        MenuCustomization.enableLayout(l);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @Override
    public String getActionDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.toggle_layout.desc", new String[0]);
    }
    
    @Override
    public String getValueDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.toggle_layout.value.desc", new String[0]);
    }
    
    @Override
    public String getValueExample() {
        return "my_cool_main_menu_layout";
    }
}
