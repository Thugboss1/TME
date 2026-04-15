// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    Configuration modConfiguration;
    String modVersion;
    
    public ConfigHandler(final String version) {
        this.modVersion = version;
    }
    
    public ConfigHandler setConfiguration(final Configuration config) {
        (this.modConfiguration = config).load();
        return this;
    }
    
    public Configuration getConfiguration() {
        return this.modConfiguration;
    }
    
    public String getVersion() {
        return this.modVersion;
    }
    
    public String getConfigVersion() {
        return this.get("Version", "Identifier", this.modVersion);
    }
    
    public boolean isOldConfig() {
        return !this.getConfigVersion().equals(this.modVersion);
    }
    
    public void save() {
        this.modConfiguration.save();
    }
    
    @Override
    public String toString() {
        return this.modConfiguration.toString();
    }
    
    public double get(final String category, final String key, final double defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue, (String)null).getDouble(0.0);
    }
    
    public double get(final String category, final String key, final double defaultValue, final String comment) {
        return this.modConfiguration.get(category, key, defaultValue, comment).getDouble(0.0);
    }
    
    public int get(final String category, final String key, final int defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue, (String)null).getInt();
    }
    
    public int get(final String category, final String key, final int defaultValue, final String comment) {
        return this.modConfiguration.get(category, key, defaultValue, comment).getInt();
    }
    
    public boolean get(final String category, final String key, final boolean defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue, (String)null).getBoolean(defaultValue);
    }
    
    public boolean get(final String category, final String key, final boolean defaultValue, final String comment) {
        return this.modConfiguration.get(category, key, defaultValue, comment).getBoolean(defaultValue);
    }
    
    public String get(final String category, final String key, final String defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue, (String)null).getString();
    }
    
    public String get(final String category, final String key, final String defaultValue, final String comment) {
        return this.modConfiguration.get(category, key, defaultValue, comment).getString();
    }
    
    public void set(final String category, final String key, final double value) {
        this.getProperty(category, key, value).set(value);
    }
    
    public void set(final String category, final String key, final int value) {
        this.getProperty(category, key, value).set(value);
    }
    
    public void set(final String category, final String key, final boolean value) {
        this.getProperty(category, key, value).set(value);
    }
    
    public void set(final String category, final String key, final String value) {
        this.getProperty(category, key, value).set(value);
    }
    
    public Property getProperty(final String category, final String key, final double defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue);
    }
    
    public Property getProperty(final String category, final String key, final int defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue);
    }
    
    public Property getProperty(final String category, final String key, final boolean defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue);
    }
    
    public Property getProperty(final String category, final String key, final String defaultValue) {
        return this.modConfiguration.get(category, key, defaultValue);
    }
    
    public ConfigCategory getCategory(final String category) {
        return this.modConfiguration.getCategory(category);
    }
    
    public Set<String> getCategoryNames() {
        return this.modConfiguration.getCategoryNames();
    }
    
    public Set<String> getCategoryKeys(final String category) {
        return this.modConfiguration.getCategory(category).getValues().keySet();
    }
    
    public boolean hasCategory(final String category) {
        return this.modConfiguration.hasCategory(category);
    }
    
    public boolean hasKey(final String category, final String key) {
        return this.modConfiguration.hasKey(category, key);
    }
    
    public boolean copyProperty(final String category, final String key, final String newCategory, final String newKey, final boolean forceValue) {
        if (this.modConfiguration.hasKey(category, key)) {
            final Property prop = this.modConfiguration.getCategory(category).get(key);
            if (prop.isIntValue()) {
                final int value = this.modConfiguration.getCategory(category).getValues().get(key).getInt();
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value);
            }
            else if (prop.isBooleanValue()) {
                final boolean value2 = this.modConfiguration.getCategory(category).getValues().get(key).getBoolean(false);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value2);
            }
            else if (prop.isDoubleValue()) {
                final double value3 = this.modConfiguration.getCategory(category).getValues().get(key).getDouble(0.0);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value3);
            }
            else {
                final String value4 = this.modConfiguration.getCategory(category).getValues().get(key).getString();
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value4);
            }
            return true;
        }
        return false;
    }
    
    public boolean renameProperty(final String category, final String key, final String newCategory, final String newKey, final boolean forceValue) {
        if (this.modConfiguration.hasKey(category, key)) {
            final Property prop = this.modConfiguration.getCategory(category).get(key);
            if (prop.isIntValue()) {
                final int value = this.modConfiguration.getCategory(category).getValues().get(key).getInt();
                this.removeProperty(category, key);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value);
            }
            else if (prop.isBooleanValue()) {
                final boolean value2 = this.modConfiguration.getCategory(category).getValues().get(key).getBoolean(false);
                this.removeProperty(category, key);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value2);
            }
            else if (prop.isDoubleValue()) {
                final double value3 = this.modConfiguration.getCategory(category).getValues().get(key).getDouble(0.0);
                this.removeProperty(category, key);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value3);
            }
            else {
                final String value4 = this.modConfiguration.getCategory(category).getValues().get(key).getString();
                this.removeProperty(category, key);
                if (forceValue) {
                    this.removeProperty(newCategory, newKey);
                }
                this.modConfiguration.get(newCategory, newKey, value4);
            }
            return true;
        }
        return false;
    }
    
    public boolean removeProperty(final String category, final String key) {
        if (!this.modConfiguration.hasKey(category, key)) {
            return false;
        }
        this.modConfiguration.getCategory(category).remove((Object)key);
        return true;
    }
    
    public boolean renameCategory(final String category, final String newCategory) {
        if (!this.modConfiguration.hasCategory(category)) {
            return false;
        }
        this.modConfiguration.getCategory(category);
        for (final Property prop : this.modConfiguration.getCategory(category).values()) {
            this.copyProperty(category, prop.getName(), newCategory, prop.getName(), true);
        }
        this.removeCategory(category);
        return true;
    }
    
    public boolean removeCategory(final String category) {
        if (!this.modConfiguration.hasCategory(category)) {
            return false;
        }
        this.modConfiguration.removeCategory(this.modConfiguration.getCategory(category));
        return true;
    }
    
    public void cleanUp(final boolean delConfig, final boolean saveVersion) {
        this.removeProperty("Version", "Identifier");
        if (saveVersion) {
            this.getConfigVersion();
        }
        this.modConfiguration.save();
        if (delConfig) {
            this.modConfiguration = null;
        }
    }
}
