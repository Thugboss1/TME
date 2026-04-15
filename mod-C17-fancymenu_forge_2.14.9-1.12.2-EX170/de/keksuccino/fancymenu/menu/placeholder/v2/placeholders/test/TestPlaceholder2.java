// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.test;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class TestPlaceholder2 extends Placeholder
{
    public TestPlaceholder2() {
        super("test_placeholder_2");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        return "turtles";
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        return null;
    }
    
    @Nonnull
    @Override
    public String getDisplayName() {
        return "Test Placeholder 2";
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
        return dps;
    }
}
