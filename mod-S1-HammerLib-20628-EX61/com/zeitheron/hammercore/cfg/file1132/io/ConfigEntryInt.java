// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;
import java.util.Objects;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;

public class ConfigEntryInt implements IConfigEntry
{
    final Configuration cfg;
    public int min;
    public int max;
    String description;
    String name;
    Integer value;
    Integer initialValue;
    
    public ConfigEntryInt(final Configuration cfg, final Integer initialValue) {
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.value = initialValue;
        this.initialValue = initialValue;
        this.cfg = cfg;
    }
    
    public ConfigEntryInt setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public ConfigEntryInt setMinValue(final int min) {
        this.min = min;
        if (this.value != null) {
            this.value = Math.max(min, Math.min(this.max, this.value));
        }
        return this;
    }
    
    public ConfigEntryInt setMaxValue(final int max) {
        this.max = max;
        if (this.value != null) {
            this.value = Math.max(this.min, Math.min(max, this.value));
        }
        return this;
    }
    
    public ConfigEntryInt setName(final String name) {
        if (!Objects.equals(name, this.name)) {
            this.name = name;
            this.cfg.markChanged();
        }
        return this;
    }
    
    public ConfigEntryInt setValue(Integer value) {
        if (value != null) {
            value = Math.max(this.min, Math.min(this.max, value));
        }
        if (!Objects.equals(value, this.value)) {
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
    
    public Integer getValue() {
        if (this.value == null) {
            this.setValue(this.initialValue);
        }
        return this.value;
    }
    
    @Override
    public ConfigEntrySerializer<?> getSerializer() {
        return Configuration.SERIALIZER_INT;
    }
}
