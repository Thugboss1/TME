// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.visibilityrequirements.example;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import de.keksuccino.fancymenu.api.visibilityrequirements.VisibilityRequirement;

public class ExampleVisibilityRequirementWithValue extends VisibilityRequirement
{
    public ExampleVisibilityRequirementWithValue() {
        super("example_requirement_with_value");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(@Nullable final String value) {
        return value != null && value.equalsIgnoreCase("show_me");
    }
    
    @Override
    public String getDisplayName() {
        return "Example Requirement [With Value]";
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> l = new ArrayList<String>();
        l.add("This is an example requirement");
        l.add("with a value.");
        l.add("It checks if the value is 'show_me'.");
        return l;
    }
    
    @Override
    public String getValueDisplayName() {
        return "Example Value Name";
    }
    
    @Override
    public String getValuePreset() {
        return "cool value preset";
    }
    
    @Override
    public CharacterFilter getValueInputFieldFilter() {
        return null;
    }
}
