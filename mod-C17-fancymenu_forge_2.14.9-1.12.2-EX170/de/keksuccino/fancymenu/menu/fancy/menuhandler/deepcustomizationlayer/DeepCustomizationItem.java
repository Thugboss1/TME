// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer;

import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;

public abstract class DeepCustomizationItem extends CustomizationItemBase
{
    public DeepCustomizationElement parentElement;
    public boolean hidden;
    
    public DeepCustomizationItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(item);
        this.hidden = false;
        this.parentElement = parentElement;
        if (this.value == null) {
            this.value = parentElement.getDisplayName();
        }
        if (this.width == -1) {
            this.setWidth(10);
        }
        if (this.height == -1) {
            this.setHeight(10);
        }
        final String hiddenString = item.getEntryValue("hidden");
        if (hiddenString != null && hiddenString.equals("true")) {
            this.hidden = true;
        }
    }
}
