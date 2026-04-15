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
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class StringifyPlaceholder extends Placeholder
{
    public StringifyPlaceholder() {
        super("stringify");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        String text = dps.values.get("text");
        if (text != null) {
            text = PlaceholderParser.replacePlaceholders(text);
            return text.replace("\"", "\\\"").replace("{", "\\{").replace("}", "\\}");
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("text");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.stringify", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.stringify.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.advanced", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final Map<String, String> m = new HashMap<String, String>();
        m.put("text", "text to stringify");
        return DeserializedPlaceholderString.build(this.getIdentifier(), m);
    }
}
