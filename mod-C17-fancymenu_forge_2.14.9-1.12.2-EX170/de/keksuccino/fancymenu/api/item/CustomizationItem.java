// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item;

import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;

public abstract class CustomizationItem extends CustomizationItemBase
{
    public CustomizationItemContainer parentItemContainer;
    
    public CustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(item);
        this.parentItemContainer = parentContainer;
        if (this.value == null) {
            this.value = parentContainer.getDisplayName();
        }
        if (this.width == -1) {
            this.setWidth(10);
        }
        if (this.height == -1) {
            this.setHeight(10);
        }
    }
}
