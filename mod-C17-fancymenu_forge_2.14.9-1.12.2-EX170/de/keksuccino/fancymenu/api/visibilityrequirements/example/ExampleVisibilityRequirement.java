// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.visibilityrequirements.example;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import de.keksuccino.fancymenu.api.visibilityrequirements.VisibilityRequirement;

public class ExampleVisibilityRequirement extends VisibilityRequirement
{
    public ExampleVisibilityRequirement() {
        super("example_requirement_no_value");
    }
    
    @Override
    public boolean hasValue() {
        return false;
    }
    
    @Override
    public boolean isRequirementMet(@Nullable final String value) {
        return Minecraft.func_71410_x().func_71372_G();
    }
    
    @Override
    public String getDisplayName() {
        return "Example Requirement [No Value]";
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> l = new ArrayList<String>();
        l.add("This is an example requirement");
        l.add("without a value.");
        l.add("It checks if the window is in fullscreen.");
        return l;
    }
    
    @Override
    public String getValueDisplayName() {
        return null;
    }
    
    @Override
    public String getValuePreset() {
        return null;
    }
    
    @Override
    public CharacterFilter getValueInputFieldFilter() {
        return null;
    }
}
