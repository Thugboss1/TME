// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import com.google.gson.JsonObject;
import com.creativemd.creativecore.common.config.api.ICreativeConfig;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.ConfigTypeConveration;
import java.lang.annotation.Annotation;
import com.creativemd.creativecore.common.config.api.CreativeConfig;
import java.util.ArrayList;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import java.util.List;

public class ConfigHolderObject extends ConfigHolder<ConfigKeyFieldObject>
{
    public final Object object;
    
    private static List<Field> collectFields(final Class clazz, final List<Field> fields) {
        if (clazz.getSuperclass() != Object.class) {
            collectFields(clazz.getSuperclass(), fields);
        }
        final Field[] declaredFields = clazz.getDeclaredFields();
        for (int i = 0; i < declaredFields.length; ++i) {
            if (Modifier.isPublic(declaredFields[i].getModifiers())) {
                fields.add(declaredFields[i]);
            }
        }
        return fields;
    }
    
    public ConfigHolderObject(final ICreativeConfigHolder parent, final ConfigSynchronization synchronization, final String key, final Object object) {
        super(parent, key, synchronization);
        this.object = object;
        final List<Field> fields = collectFields(object.getClass(), new ArrayList<Field>());
        for (int i = 0; i < fields.size(); ++i) {
            final Field field = fields.get(i);
            if (field.isAnnotationPresent(CreativeConfig.class)) {
                try {
                    final CreativeConfig config = field.getAnnotation(CreativeConfig.class);
                    String name;
                    if (config.name().isEmpty()) {
                        name = field.getName();
                    }
                    else {
                        name = config.name();
                    }
                    final ConfigSynchronization fieldSync = (synchronization != ConfigSynchronization.UNIVERSAL) ? synchronization : config.type();
                    final ConfigKeyFieldObject fieldKey = new ConfigKeyFieldObject(field, name, ConfigTypeConveration.parseObject(this, fieldSync, name, field.get(object)), fieldSync, config.requiresRestart());
                    this.fields.add(name, (T)fieldKey);
                }
                catch (final IllegalArgumentException | IllegalAccessException ex) {}
            }
        }
    }
    
    @Override
    public void restoreDefault(final Side side, final boolean ignoreRestart) {
        super.restoreDefault(side, ignoreRestart);
        if (this.object instanceof ICreativeConfig) {
            ((ICreativeConfig)this.object).configured();
        }
    }
    
    @Override
    public void load(final boolean loadDefault, final boolean ignoreRestart, final JsonObject json, final Side side) {
        super.load(loadDefault, ignoreRestart, json, side);
        if (this.object instanceof ICreativeConfig) {
            ((ICreativeConfig)this.object).configured();
        }
    }
    
    public class ConfigKeyFieldObject extends ConfigKey.ConfigKeyField
    {
        public ConfigKeyFieldObject(final Field field, final String name, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart) {
            super(field, name, defaultValue, synchronization, requiresRestart);
        }
        
        @Override
        public Object getParent() {
            return this.getHolder().object;
        }
        
        public ConfigHolderObject getHolder() {
            return ConfigHolderObject.this;
        }
    }
    
    public class ConfigKeyField extends ConfigKey
    {
        public final Field field;
        public final ConfigTypeConveration converation;
        
        public ConfigKeyField(final Field field, final String configName, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart) {
            super(field.getName(), configName, defaultValue, synchronization, requiresRestart);
            this.field = field;
            if (defaultValue instanceof ICreativeConfigHolder) {
                this.converation = null;
            }
            else {
                this.converation = ConfigTypeConveration.get(field.getType());
            }
        }
        
        @Override
        public void set(final Object object) {
            try {
                if (!(this.defaultValue instanceof ICreativeConfigHolder)) {
                    this.field.set(ConfigHolderObject.this.object, this.converation.set(this, object));
                }
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public Object get() {
            try {
                if (this.defaultValue instanceof ICreativeConfigHolder) {
                    return this.defaultValue;
                }
                return this.field.get(ConfigHolderObject.this.object);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        protected boolean checkEqual(final Object one, final Object two) {
            if (this.converation != null) {
                return this.converation.areEqual(one, two);
            }
            return super.checkEqual(one, two);
        }
        
        public ConfigHolderObject getHolder() {
            return ConfigHolderObject.this;
        }
    }
}
