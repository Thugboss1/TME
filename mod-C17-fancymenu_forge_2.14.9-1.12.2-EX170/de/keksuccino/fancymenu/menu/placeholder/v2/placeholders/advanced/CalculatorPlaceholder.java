// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.advanced;

import javax.annotation.Nonnull;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.konkrete.objecthunter.exp4j.Expression;
import de.keksuccino.konkrete.objecthunter.exp4j.ExpressionBuilder;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class CalculatorPlaceholder extends Placeholder
{
    public CalculatorPlaceholder() {
        super("calc");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final String decimalString = dps.values.get("decimal");
        boolean decimal = true;
        if (decimalString != null && decimalString.equalsIgnoreCase("false")) {
            decimal = false;
        }
        final String ex = dps.values.get("expression");
        if (ex != null) {
            try {
                final Expression expression = new ExpressionBuilder(ex).build();
                if (expression.validate().isValid()) {
                    if (decimal) {
                        return "" + expression.evaluate();
                    }
                    return "" + Math.round(expression.evaluate());
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("expression");
        l.add("decimal");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.calc", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.calc.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.advanced", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final Map<String, String> m = new HashMap<String, String>();
        m.put("decimal", "true");
        m.put("expression", "2 + 1 - 10");
        return DeserializedPlaceholderString.build(this.getIdentifier(), m);
    }
}
