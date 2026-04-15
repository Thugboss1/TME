// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.test;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class TestPlaceholder1 extends Placeholder
{
    public TestPlaceholder1() {
        super("test_placeholder_1");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        return "[This is value_1: " + dps.values.get("value_1") + " | and this is value_2: " + dps.values.get("value_2") + "!]";
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("value_1");
        l.add("value_2");
        return l;
    }
    
    @Nonnull
    @Override
    public String getDisplayName() {
        return "Test Placeholder 1";
    }
    
    @Nullable
    @Override
    public List<String> getDescription() {
        return null;
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("value_1", "val");
        dps.values.put("value_2", "val");
        return dps;
    }
}
