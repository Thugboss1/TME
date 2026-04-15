// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132.io;

import com.zeitheron.hammercore.cfg.file1132.ConfigEntrySerializer;
import java.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import com.zeitheron.hammercore.cfg.file1132.Configuration;
import com.zeitheron.hammercore.cfg.file1132.IConfigEntry;

public class ConfigEntryCategory implements IConfigEntry
{
    final Configuration cfg;
    String description;
    String name;
    Map<String, IConfigEntry> entries;
    
    public ConfigEntryCategory(final Configuration cfg) {
        this.entries = new HashMap<String, IConfigEntry>();
        this.cfg = cfg;
    }
    
    public ConfigEntryCategory getCategory(final String name) {
        if (!(this.entries.get(name) instanceof ConfigEntryCategory)) {
            final ConfigEntryCategory ces = new ConfigEntryCategory(this.cfg);
            ces.setName(name);
            this.entries.put(name, ces);
        }
        return this.entries.get(name);
    }
    
    public ConfigEntryString getStringEntry(final String name, final String defaultValue) {
        if (!(this.entries.get(name) instanceof ConfigEntryString)) {
            final ConfigEntryString ces = new ConfigEntryString(this.cfg, defaultValue);
            ces.setName(name);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryString ces = this.entries.get(name);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryStringArray getStringArrayEntry(final String name, final String... defaultValue) {
        if (!(this.entries.get(name) instanceof ConfigEntryStringArray)) {
            final ConfigEntryStringArray ces = new ConfigEntryStringArray(this.cfg, defaultValue);
            ces.setName(name);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryStringArray ces = this.entries.get(name);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryBoolean getBooleanEntry(final String name, final boolean defaultValue) {
        if (!(this.entries.get(name) instanceof ConfigEntryBoolean)) {
            final ConfigEntryBoolean ces = new ConfigEntryBoolean(this.cfg, defaultValue);
            ces.setName(name);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryBoolean ces = this.entries.get(name);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryInt getIntEntry(final String name, final int defaultValue, final int min, final int max) {
        if (!(this.entries.get(name) instanceof ConfigEntryInt)) {
            final ConfigEntryInt ces = new ConfigEntryInt(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryInt ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryBigInt getBigIntEntry(final String name, final BigInteger defaultValue, final BigInteger min, final BigInteger max) {
        if (!(this.entries.get(name) instanceof ConfigEntryBigInt)) {
            final ConfigEntryBigInt ces = new ConfigEntryBigInt(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryBigInt ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryBigDecimal getBigDecimalEntry(final String name, final BigDecimal defaultValue, final BigDecimal min, final BigDecimal max) {
        if (!(this.entries.get(name) instanceof ConfigEntryBigDecimal)) {
            final ConfigEntryBigDecimal ces = new ConfigEntryBigDecimal(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryBigDecimal ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryLong getLongEntry(final String name, final long defaultValue, final long min, final long max) {
        if (!(this.entries.get(name) instanceof ConfigEntryLong)) {
            final ConfigEntryLong ces = new ConfigEntryLong(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryLong ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryFloat getFloatEntry(final String name, final float defaultValue, final float min, final float max) {
        if (!(this.entries.get(name) instanceof ConfigEntryFloat)) {
            final ConfigEntryFloat ces = new ConfigEntryFloat(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryFloat ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryDouble getDoubleEntry(final String name, final double defaultValue, final double min, final double max) {
        if (!(this.entries.get(name) instanceof ConfigEntryDouble)) {
            final ConfigEntryDouble ces = new ConfigEntryDouble(this.cfg, defaultValue);
            ces.setName(name).setMinValue(min).setMaxValue(max);
            this.entries.put(name, ces);
            return ces;
        }
        final ConfigEntryDouble ces = this.entries.get(name);
        ces.setMinValue(min).setMaxValue(max);
        ces.initialValue = defaultValue;
        return ces;
    }
    
    public ConfigEntryCategory setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public ConfigEntryCategory setName(final String name) {
        if (!Objects.equals(name, this.name)) {
            this.name = name;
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
    
    public Map<String, IConfigEntry> getEntries() {
        return this.entries;
    }
    
    public IConfigEntry getEntry(final String key) {
        return this.entries.get(key);
    }
    
    @Override
    public ConfigEntrySerializer<?> getSerializer() {
        return Configuration.SERIALIZER_CATEGORY;
    }
}
