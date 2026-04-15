// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background.example.no_input_string;

import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.api.background.MenuBackground;
import java.awt.Color;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;

public class ExampleMenuBackgroundType extends MenuBackgroundType
{
    public ExampleMenuBackgroundType() {
        super("example_type_no_input_string");
    }
    
    @Override
    public void loadBackgrounds() {
        this.backgrounds.clear();
        this.addBackground(new ExampleMenuBackground("green_background", this, new Color(117, 245, 66)));
        this.addBackground(new ExampleMenuBackground("blue_background", this, new Color(66, 126, 245)));
        this.addBackground(new ExampleMenuBackground("orange_background", this, new Color(245, 164, 51)));
    }
    
    @Override
    public String getDisplayName() {
        return "Example Type No Input";
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> l = new ArrayList<String>();
        l.add("This background type has a set");
        l.add("of backgrounds to choose from.");
        l.add("It doesn't use input strings.");
        return l;
    }
    
    @Override
    public boolean needsInputString() {
        return false;
    }
    
    @Override
    public MenuBackground createInstanceFromInputString(final String inputString) {
        return null;
    }
}
