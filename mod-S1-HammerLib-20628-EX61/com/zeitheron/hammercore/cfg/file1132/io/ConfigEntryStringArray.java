// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;
import java.util.Arrays;
import java.util.Objects;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;

public class ConfigEntryStringArray implements IConfigEntry
{
    final Configuration cfg;
    String description;
    String name;
    String[] value;
    String[] initialValue;
    
    public ConfigEntryStringArray(final Configuration cfg, final String[] initialValue) {
        this.value = initialValue;
        this.initialValue = initialValue;
        this.cfg = cfg;
    }
    
    public ConfigEntryStringArray setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public ConfigEntryStringArray setName(final String name) {
        if (!Objects.equals(name, this.name)) {
            this.name = name;
            this.cfg.markChanged();
        }
        return this;
    }
    
    public ConfigEntryStringArray setValue(final String[] value) {
        if (!Arrays.equals(value, this.value)) {
            this.value = value;
            this.cfg.markChanged();
        }
        return this;
    }
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public String[] getValue() {
        if (this.value == null) {
            this.setValue(this.initialValue);
        }
        return this.value;
    }
    
    @Override
    public ConfigEntrySerializer<?> getSerializer() {
        return Configuration.SERIALIZER_STRING_ARRAY;
    }
}
