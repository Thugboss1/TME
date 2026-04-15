// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.properties;

import java.util.HashMap;
import java.util.Map;

public class PropertiesSection
{
    private String sectionType;
    private Map<String, String> entries;
    
    public PropertiesSection(final String sectionType) {
        this.entries = new HashMap<String, String>();
        this.sectionType = sectionType;
    }
    
    public void addEntry(final String name, final String value) {
        this.entries.putIfAbsent(name, value);
    }
    
    public Map<String, String> getEntries() {
        return this.entries;
    }
    
    public String getEntryValue(final String name) {
        return this.entries.get(name);
    }
    
    public void removeEntry(final String name) {
        if (this.entries.containsKey(name)) {
            this.entries.remove(name);
        }
    }
    
    public boolean hasEntry(final String name) {
        return this.entries.containsKey(name);
    }
    
    public String getSectionType() {
        return this.sectionType;
    }
}
