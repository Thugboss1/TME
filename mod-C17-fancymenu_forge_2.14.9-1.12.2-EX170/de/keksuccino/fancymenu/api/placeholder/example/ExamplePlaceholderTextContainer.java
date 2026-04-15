// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.placeholder.example;

import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextContainer;

public class ExamplePlaceholderTextContainer extends PlaceholderTextContainer
{
    public ExamplePlaceholderTextContainer() {
        super("example_placeholder_identifier");
    }
    
    @Override
    public String replacePlaceholders(final String rawIn) {
        final String placeholder = this.getPlaceholder();
        final String realValue = "" + System.currentTimeMillis();
        return rawIn.replace(placeholder, realValue);
    }
    
    @Override
    public String getPlaceholder() {
        return "%example_placeholder%";
    }
    
    @Override
    public String getCategory() {
        return "Example Category";
    }
    
    @Override
    public String getDisplayName() {
        return "Example Placeholder";
    }
    
    @Override
    public String[] getDescription() {
        return new String[] { "This is a multiline", "placeholder description." };
    }
}
