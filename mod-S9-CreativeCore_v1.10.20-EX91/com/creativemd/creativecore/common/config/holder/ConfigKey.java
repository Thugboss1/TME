// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import com.creativemd.creativecore.common.config.ConfigTypeConveration;
import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;

public abstract class ConfigKey
{
    public final String name;
    public final ConfigSynchronization synchronization;
    public final boolean requiresRestart;
    protected final Object defaultValue;
    public boolean forceSynchronization;
    
    public ConfigKey(final String fieldName, final String name, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart) {
        this.synchronization = synchronization;
        this.requiresRestart = requiresRestart;
        if (name.isEmpty()) {
            this.name = fieldName;
        }
        else {
            this.name = name;
        }
        this.defaultValue = defaultValue;
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ConfigKey && ((ConfigKey)obj).name.equals(this.name);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public abstract void set(final Object p0);
    
    public abstract Object get();
    
    protected boolean checkEqual(final Object one, final Object two) {
        return one.equals(two);
    }
    
    public boolean isDefault(final Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return ((ICreativeConfigHolder)this.defaultValue).isDefault(side);
        }
        return this.checkEqual(this.defaultValue, this.get());
    }
    
    public boolean isDefault(final Object value, final Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return ((ICreativeConfigHolder)this.defaultValue).isDefault(side);
        }
        return this.checkEqual(this.defaultValue, value);
    }
    
    public void restoreDefault(final Side side, final boolean ignoreRestart) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            ((ICreativeConfigHolder)this.defaultValue).restoreDefault(side, ignoreRestart);
        }
        else {
            this.set(this.defaultValue);
        }
    }
    
    public Object getDefault() {
        return this.defaultValue;
    }
    
    public Class getType() {
        return this.defaultValue.getClass();
    }
    
    public boolean is(final Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return this.synchronization.useFolder(this.forceSynchronization, side);
        }
        return this.synchronization.useValue(this.forceSynchronization, side);
    }
    
    public boolean isWithoutForce(final Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return this.synchronization.useFolder(false, side);
        }
        return this.synchronization.useValue(false, side);
    }
    
    public static class ConfigKeyDynamic extends ConfigKey
    {
        private Object value;
        
        public ConfigKeyDynamic(final String name, final Object defaultValue, final ConfigSynchronization type, final boolean requiresRestart) {
            super(name, "", defaultValue, type, requiresRestart);
            if (defaultValue instanceof ICreativeConfigHolder) {
                this.value = null;
            }
            else {
                this.value = defaultValue;
            }
        }
        
        @Override
        public void set(final Object object) {
            if (!(this.defaultValue instanceof ICreativeConfigHolder)) {
                this.value = object;
            }
        }
        
        @Override
        public Object get() {
            if (this.defaultValue instanceof ICreativeConfigHolder) {
                return this.defaultValue;
            }
            return this.value;
        }
    }
    
    public abstract static class ConfigKeyField extends ConfigKey
    {
        public final Field field;
        public final ConfigTypeConveration converation;
        
        public ConfigKeyField(final Field field, final String name, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart) {
            super(name, name, defaultValue, synchronization, requiresRestart);
            this.field = field;
            if (defaultValue instanceof ICreativeConfigHolder) {
                this.converation = null;
            }
            else {
                this.converation = ConfigTypeConveration.get(field.getType());
            }
        }
        
        public abstract Object getParent();
        
        @Override
        public void set(final Object object) {
            try {
                if (!(this.defaultValue instanceof ICreativeConfigHolder)) {
                    this.field.set(this.getParent(), this.converation.set(this, object));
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
                return this.field.get(this.getParent());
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
    }
    
    public static class ConfigKeyDynamicField extends ConfigKeyField
    {
        public final Object parent;
        
        public ConfigKeyDynamicField(final Field field, final String name, final Object defaultValue, final ConfigSynchronization synchronization, final boolean requiresRestart, final Object parent) {
            super(field, name, defaultValue, synchronization, requiresRestart);
            this.parent = parent;
        }
        
        @Override
        public Object getParent() {
            return this.parent;
        }
    }
}
