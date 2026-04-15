// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.config;

import javax.annotation.Nullable;

public class ConfigEntry
{
    private String name;
    private String value;
    private String category;
    private String desc;
    private EntryType type;
    
    public ConfigEntry(final String name, final String value, final EntryType type, final String category, @Nullable final String description) {
        this.name = name;
        this.value = value;
        this.type = type;
        this.category = category;
        this.desc = description;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public EntryType getType() {
        return this.type;
    }
    
    public String getCategory() {
        return this.category;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
    
    public void setCategory(final String category) {
        this.category = category;
    }
    
    public void setDescription(final String description) {
        this.desc = description;
    }
    
    public String getDescription() {
        return this.desc;
    }
    
    public enum EntryType
    {
        INTEGER, 
        STRING, 
        DOUBLE, 
        LONG, 
        FLOAT, 
        BOOLEAN;
    }
}
