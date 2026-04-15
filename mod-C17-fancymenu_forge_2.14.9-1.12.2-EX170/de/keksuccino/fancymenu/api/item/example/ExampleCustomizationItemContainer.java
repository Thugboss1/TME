// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item.example;

import de.keksuccino.fancymenu.api.item.LayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;

public class ExampleCustomizationItemContainer extends CustomizationItemContainer
{
    public ExampleCustomizationItemContainer() {
        super("example_item_identifier");
    }
    
    @Override
    public CustomizationItem constructDefaultItemInstance() {
        final ExampleCustomizationItem i = new ExampleCustomizationItem(this, new PropertiesSection("dummy"));
        i.width = 100;
        i.height = 100;
        return i;
    }
    
    @Override
    public CustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new ExampleCustomizationItem(this, serializedItem);
    }
    
    @Override
    public LayoutEditorElement constructEditorElementInstance(final CustomizationItem item, final LayoutEditorScreen handler) {
        return new ExampleLayoutEditorElement(this, (ExampleCustomizationItem)item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return "Example Item";
    }
    
    @Override
    public String[] getDescription() {
        return new String[] { "This is a description", "with 2 lines of text." };
    }
}
