// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class DeepCustomizationLayer
{
    protected String parentMenuIdentifier;
    public Map<String, DeepCustomizationElement> elements;
    
    public DeepCustomizationLayer(final String parentMenuIdentifier) {
        this.elements = new HashMap<String, DeepCustomizationElement>();
        this.parentMenuIdentifier = parentMenuIdentifier;
    }
    
    public void registerElement(final DeepCustomizationElement element) {
        this.elements.put(element.getIdentifier(), element);
    }
    
    public void unregisterElement(final DeepCustomizationElement element) {
        this.elements.remove(element.getIdentifier());
    }
    
    public void unregisterElement(final String identifier) {
        this.elements.remove(identifier);
    }
    
    public Map<String, DeepCustomizationElement> getElementsMap() {
        return this.elements;
    }
    
    public List<DeepCustomizationElement> getElementsList() {
        final List<DeepCustomizationElement> l = new ArrayList<DeepCustomizationElement>();
        l.addAll(this.elements.values());
        return l;
    }
    
    @Nullable
    public DeepCustomizationElement getElementByIdentifier(final String identifier) {
        return this.elements.get(identifier);
    }
    
    public String getParentMenuIdentifier() {
        return this.parentMenuIdentifier;
    }
}
