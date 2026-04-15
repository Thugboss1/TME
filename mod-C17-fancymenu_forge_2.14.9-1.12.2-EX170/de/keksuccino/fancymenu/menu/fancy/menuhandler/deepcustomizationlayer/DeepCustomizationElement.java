// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;

public abstract class DeepCustomizationElement
{
    protected String identifier;
    public DeepCustomizationLayer parentLayer;
    
    public DeepCustomizationElement(final String uniqueIdentifier, final DeepCustomizationLayer parentLayer) {
        this.identifier = uniqueIdentifier;
        this.parentLayer = parentLayer;
    }
    
    public abstract DeepCustomizationItem constructDefaultItemInstance();
    
    public abstract DeepCustomizationItem constructCustomizedItemInstance(final PropertiesSection p0);
    
    public abstract DeepCustomizationLayoutEditorElement constructEditorElementInstance(final DeepCustomizationItem p0, final LayoutEditorScreen p1);
    
    public abstract String getDisplayName();
    
    public String getIdentifier() {
        return this.identifier;
    }
}
