// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;
import java.util.Objects;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;

public class ConfigEntryLong implements IConfigEntry
{
    final Configuration cfg;
    public long min;
    public long max;
    String description;
    String name;
    Long value;
    Long initialValue;
    
    public ConfigEntryLong(final Configuration cfg, final Long initialValue) {
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.value = initialValue;
        this.initialValue = initialValue;
        this.cfg = cfg;
    }
    
    public ConfigEntryLong setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public ConfigEntryLong setMinValue(final long min) {
        this.min = min;
        if (this.value != null) {
            this.value = Math.max(min, Math.min(this.max, this.value));
        }
        return this;
    }
    
    public ConfigEntryLong setMaxValue(final long max) {
        this.max = max;
        if (this.value != null) {
            this.value = Math.max(this.min, Math.min(max, this.value));
        }
        return this;
    }
    
    public ConfigEntryLong setName(final String name) {
        if (!Objects.equals(name, this.name)) {
            this.name = name;
            this.cfg.markChanged();
        }
        return this;
    }
    
    public ConfigEntryLong setValue(Long value) {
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
    
    public Long getValue() {
        if (this.value == null) {
            this.setValue(this.initialValue);
        }
        return this.value;
    }
    
    @Override
    public ConfigEntrySerializer<?> getSerializer() {
        return Configuration.SERIALIZER_LONG;
    }
}
