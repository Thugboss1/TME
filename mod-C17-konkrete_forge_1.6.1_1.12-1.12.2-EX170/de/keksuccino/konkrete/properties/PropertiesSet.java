// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.properties;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class PropertiesSet
{
    private String propertiesType;
    private List<PropertiesSection> properties;
    
    public PropertiesSet(final String propertiesType) {
        this.properties = new ArrayList<PropertiesSection>();
        this.propertiesType = propertiesType;
    }
    
    public void addProperties(final PropertiesSection data) {
        if (!this.properties.contains(data)) {
            this.properties.add(data);
        }
    }
    
    public List<PropertiesSection> getProperties() {
        return this.properties;
    }
    
    public List<PropertiesSection> getPropertiesOfType(final String type) {
        final List<PropertiesSection> props = new ArrayList<PropertiesSection>();
        for (final PropertiesSection d : this.properties) {
            if (d.getSectionType().equals(type)) {
                props.add(d);
            }
        }
        return props;
    }
    
    public String getPropertiesType() {
        return this.propertiesType;
    }
}
