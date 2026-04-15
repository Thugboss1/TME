// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.buttonactions.variables;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;

public class SetVariableButtonAction extends ButtonActionContainer
{
    public SetVariableButtonAction() {
        super("fancymenu_buttonaction_setvariable");
    }
    
    @Override
    public String getAction() {
        return "set_variable";
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public void execute(final String value) {
        if (value != null && value.contains(":")) {
            final String name = value.split("[:]", 2)[0];
            final String val = value.split("[:]", 2)[1];
            VariableHandler.setVariable(name, val);
        }
    }
    
    @Override
    public String getActionDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.variables.set.desc", new String[0]);
    }
    
    @Override
    public String getValueDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.variables.set.value.desc", new String[0]);
    }
    
    @Override
    public String getValueExample() {
        return "cool_variable_name:some_value";
    }
}
