// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.buttonactions.variables;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;

public class ClearVariablesButtonAction extends ButtonActionContainer
{
    public ClearVariablesButtonAction() {
        super("fancymenu_buttonaction_clear_all_variables");
    }
    
    @Override
    public String getAction() {
        return "clear_variables";
    }
    
    @Override
    public boolean hasValue() {
        return false;
    }
    
    @Override
    public void execute(final String value) {
        VariableHandler.clearVariables();
    }
    
    @Override
    public String getActionDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.variables.clearall.desc", new String[0]);
    }
    
    @Override
    public String getValueDescription() {
        return null;
    }
    
    @Override
    public String getValueExample() {
        return null;
    }
}
