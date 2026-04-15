// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config;

import java.util.List;

public class ConfigCategory
{
    private String name;
    private List<ConfigProperty> properties;
    
    public ConfigCategory(final String name, final List<ConfigProperty> properties) {
        this.name = name;
        this.properties = properties;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<ConfigProperty> getProperties() {
        return this.properties;
    }
}
