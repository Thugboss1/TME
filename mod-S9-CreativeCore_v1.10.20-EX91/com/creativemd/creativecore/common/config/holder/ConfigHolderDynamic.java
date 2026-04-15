// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import java.lang.reflect.Field;
import com.creativemd.creativecore.common.config.ConfigTypeConveration;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;

public class ConfigHolderDynamic extends ConfigHolder<ConfigKey>
{
    public ConfigHolderDynamic(final ICreativeConfigHolder parent, final String key, final ConfigSynchronization synchronization) {
        super(parent, key, synchronization);
    }
    
    ConfigHolderDynamic() {
    }
    
    public ConfigHolderDynamic registerFolder(final String key) {
        return this.registerFolder(key, ConfigSynchronization.UNIVERSAL);
    }
    
    public ConfigHolderDynamic registerFolder(final String key, ConfigSynchronization synchronization) {
        if (key.contains(".") || key.contains("/")) {
            throw new RuntimeException("Invalid key " + key + "");
        }
        if (this.fields.containsKey(key)) {
            throw new RuntimeException("Key already registered " + key + "");
        }
        synchronization = ((this.synchronization != ConfigSynchronization.UNIVERSAL) ? this.synchronization : synchronization);
        final ConfigHolderDynamic holder = new ConfigHolderDynamic(this, key, synchronization);
        this.fields.add(key, (T)new ConfigKey.ConfigKeyDynamic(key, holder, synchronization, false));
        return holder;
    }
    
    public ConfigHolderDynamic registerValue(final String key, final Object defaultValue) {
        return this.registerValue(key, defaultValue, ConfigSynchronization.UNIVERSAL, false);
    }
    
    public ConfigHolderDynamic registerValue(final String key, final Object defaultValue, ConfigSynchronization synchronization, final boolean requiresRestart) {
        if (ConfigTypeConveration.has(defaultValue.getClass())) {
            throw new IllegalArgumentException("Only holder objects are allowed");
        }
        if (key.contains(".") || key.contains("/")) {
            throw new RuntimeException("Invalid key " + key + "");
        }
        if (this.fields.containsKey(key)) {
            throw new RuntimeException("Key already registered " + key + "");
        }
        synchronization = ((this.synchronization != ConfigSynchronization.UNIVERSAL) ? this.synchronization : synchronization);
        this.fields.add(key, (T)new ConfigKey.ConfigKeyDynamic(key, ConfigTypeConveration.parseObject(this, synchronization, key, defaultValue), synchronization, requiresRestart));
        return this;
    }
    
    public void registerField(final String key, final Field field, final Object object) {
        this.registerField(key, field, object, ConfigSynchronization.CLIENT, false);
    }
    
    public void registerField(final String key, final Field field, final Object object, ConfigSynchronization synchronization, final boolean requiresRestart) {
        synchronization = ((this.synchronization != ConfigSynchronization.UNIVERSAL) ? this.synchronization : synchronization);
        if (!ConfigTypeConveration.has(field.getType())) {
            throw new RuntimeException("Field cannot contain holder object, use register value instead");
        }
        try {
            final ConfigKey.ConfigKeyDynamicField configKey = new ConfigKey.ConfigKeyDynamicField(field, key, field.get(object), synchronization, requiresRestart, object);
            this.fields.add(key, (T)configKey);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}
