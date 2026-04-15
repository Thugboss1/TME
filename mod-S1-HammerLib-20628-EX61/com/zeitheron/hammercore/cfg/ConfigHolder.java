// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg;

import java.lang.reflect.Field;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyBool;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyFloat;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyInt;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyStringList;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyString;
import net.minecraftforge.common.config.Configuration;

public class ConfigHolder
{
    public final IConfigReloadListener listener;
    public final Configuration configs;
    
    public ConfigHolder(final IConfigReloadListener listener, final Configuration configs) {
        this.listener = listener;
        this.configs = configs;
    }
    
    public void reload() {
        final Field[] declaredFields;
        final Field[] fields = declaredFields = this.listener.getClass().getDeclaredFields();
        for (final Field f : declaredFields) {
            try {
                f.setAccessible(true);
                final Class<?> type = f.getType();
                if (type == String.class) {
                    final ModConfigPropertyString prop = f.getAnnotation(ModConfigPropertyString.class);
                    final boolean flag = prop.allowedValues() == null || prop.allowedValues().length == 0;
                    if (prop != null && flag) {
                        f.set(this.listener, this.configs.getString(prop.name(), prop.category(), prop.defaultValue(), prop.comment()));
                    }
                    else if (prop != null) {
                        f.set(this.listener, this.configs.getString(prop.name(), prop.category(), prop.defaultValue(), prop.comment(), prop.allowedValues()));
                    }
                }
                if (type == String[].class) {
                    final ModConfigPropertyStringList prop2 = f.getAnnotation(ModConfigPropertyStringList.class);
                    final boolean flag = prop2.allowedValues() == null || prop2.allowedValues().length == 0;
                    if (prop2 != null && flag) {
                        f.set(this.listener, this.configs.getStringList(prop2.name(), prop2.category(), prop2.defaultValue(), prop2.comment()));
                    }
                    else if (prop2 != null) {
                        f.set(this.listener, this.configs.getStringList(prop2.name(), prop2.category(), prop2.defaultValue(), prop2.comment(), prop2.allowedValues()));
                    }
                }
                if (type == Integer.TYPE || type == Integer.class) {
                    final ModConfigPropertyInt prop3 = f.getAnnotation(ModConfigPropertyInt.class);
                    if (prop3 != null) {
                        f.set(this.listener, this.configs.getInt(prop3.name(), prop3.category(), prop3.defaultValue(), prop3.min(), prop3.max(), prop3.comment()));
                    }
                }
                if (type == Float.TYPE || type == Float.class) {
                    final ModConfigPropertyFloat prop4 = f.getAnnotation(ModConfigPropertyFloat.class);
                    if (prop4 != null) {
                        f.set(this.listener, this.configs.getFloat(prop4.name(), prop4.category(), prop4.defaultValue(), prop4.min(), prop4.max(), prop4.comment()));
                    }
                }
                if (type == Boolean.TYPE || type == Boolean.class) {
                    final ModConfigPropertyBool prop5 = f.getAnnotation(ModConfigPropertyBool.class);
                    if (prop5 != null) {
                        f.set(this.listener, this.configs.getBoolean(prop5.name(), prop5.category(), prop5.defaultValue(), prop5.comment()));
                    }
                }
            }
            catch (final Throwable t) {}
        }
        this.listener.reloadCustom(this.configs);
        if (this.configs.hasChanged()) {
            this.configs.save();
        }
    }
}
