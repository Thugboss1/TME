// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import javax.annotation.Nonnull;

public abstract class CustomizationItemContainer
{
    private final String itemIdentifier;
    
    public CustomizationItemContainer(@Nonnull final String uniqueItemIdentifier) {
        this.itemIdentifier = uniqueItemIdentifier;
    }
    
    public abstract CustomizationItem constructDefaultItemInstance();
    
    public abstract CustomizationItem constructCustomizedItemInstance(final PropertiesSection p0);
    
    public abstract LayoutEditorElement constructEditorElementInstance(final CustomizationItem p0, final LayoutEditorScreen p1);
    
    public abstract String getDisplayName();
    
    public abstract String[] getDescription();
    
    public String getIdentifier() {
        return this.itemIdentifier;
    }
}
