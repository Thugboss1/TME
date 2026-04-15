// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v1.placeholders;

import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.util.Iterator;
import java.util.List;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextContainer;

public class GetVariablePlaceholder extends PlaceholderTextContainer
{
    public GetVariablePlaceholder() {
        super("fancymenu_placeholder_get_variable");
    }
    
    @Override
    public String replacePlaceholders(final String rawIn) {
        String s = rawIn;
        final List<String> l = PlaceholderTextContainer.getPlaceholdersWithValue(s, "%get_variable:");
        for (final String s2 : l) {
            if (s2.contains(":")) {
                final String blank = PlaceholderTextContainer.getPlaceholderWithoutPercentPrefixSuffix(s2);
                final String name = blank.split("[:]", 2)[1];
                final String val = VariableHandler.getVariable(name);
                if (val == null) {
                    continue;
                }
                s = s.replace(s2, val);
            }
        }
        return s;
    }
    
    @Override
    public String getPlaceholder() {
        return "%get_variable:<variable_name>%";
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.get_variable", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.get_variable.desc", new String[0]), "%n%");
    }
}
