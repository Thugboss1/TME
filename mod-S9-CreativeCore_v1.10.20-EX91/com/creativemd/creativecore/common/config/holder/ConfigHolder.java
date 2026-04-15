// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.holder;

import com.creativemd.creativecore.common.config.ConfigTypeConveration;
import com.google.gson.JsonObject;
import com.creativemd.creativecore.common.utils.type.Pair;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Collection;
import com.google.common.collect.ObjectArrays;
import com.creativemd.creativecore.common.utils.type.PairList;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;

public abstract class ConfigHolder<T extends ConfigKey> implements ICreativeConfigHolder
{
    public final ConfigSynchronization synchronization;
    public final ICreativeConfigHolder parent;
    public final String[] path;
    protected PairList<String, T> fields;
    
    public ConfigHolder(final ICreativeConfigHolder parent, final String key, final ConfigSynchronization synchronization) {
        this.fields = new PairList<String, T>();
        this.parent = parent;
        this.path = (String[])ObjectArrays.concat((Object[])parent.path(), (Object)key);
        this.synchronization = synchronization;
    }
    
    ConfigHolder() {
        this.fields = new PairList<String, T>();
        this.parent = null;
        this.path = new String[0];
        this.synchronization = ConfigSynchronization.UNIVERSAL;
    }
    
    @Override
    public ConfigSynchronization synchronization() {
        return this.synchronization;
    }
    
    @Override
    public ICreativeConfigHolder parent() {
        return this.parent;
    }
    
    @Override
    public String[] path() {
        return this.path;
    }
    
    @Override
    public ConfigKey getField(final String key) {
        return this.fields.getValue(key);
    }
    
    @Override
    public Collection<? extends ConfigKey> fields() {
        return this.fields.values();
    }
    
    @Override
    public Collection<String> names() {
        return this.fields.keys();
    }
    
    @Override
    public Object get(final String key) {
        final T field = this.fields.getValue(key);
        if (field != null) {
            return field.get();
        }
        return null;
    }
    
    @Override
    public boolean isEmpty(final Side side) {
        for (int i = 0; i < this.fields.size(); ++i) {
            final T field = (T)this.fields.get(i).value;
            if (field.get() instanceof ICreativeConfigHolder) {
                if (!((ICreativeConfigHolder)field.get()).isEmpty(side)) {
                    return false;
                }
            }
            else if (field.is(side)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isEmptyWithoutForce(final Side side) {
        for (int i = 0; i < this.fields.size(); ++i) {
            final T field = (T)this.fields.get(i).value;
            if (field.get() instanceof ICreativeConfigHolder) {
                if (!((ICreativeConfigHolder)field.get()).isEmptyWithoutForce(side)) {
                    return false;
                }
            }
            else if (field.isWithoutForce(side)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isDefault(final Side side) {
        for (int i = 0; i < this.fields.size(); ++i) {
            if (((ConfigKey)this.fields.get(i).value).is(side) && !((ConfigKey)this.fields.get(i).value).isDefault(side)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void restoreDefault(final Side side, final boolean ignoreRestart) {
        for (int i = 0; i < this.fields.size(); ++i) {
            final T key = (T)this.fields.get(i).value;
            if (key.is(side) && (!ignoreRestart || !key.requiresRestart) && (!(key.get() instanceof ICreativeConfigHolder) || !((ICreativeConfigHolder)key.get()).isEmpty(side))) {
                key.restoreDefault(side, ignoreRestart);
            }
        }
    }
    
    @Override
    public void load(final boolean loadDefault, final boolean ignoreRestart, final JsonObject json, final Side side) {
        for (int i = 0; i < this.fields.size(); ++i) {
            final T field = (T)this.fields.get(i).value;
            if (field.is(side) && (!ignoreRestart || !field.requiresRestart)) {
                if (json.has(field.name)) {
                    field.set(ConfigTypeConveration.read(field.getType(), field.getDefault(), loadDefault, ignoreRestart, json.get(field.name), side, (field instanceof ConfigKey.ConfigKeyField) ? field : null));
                }
                else if (loadDefault && (!(field.get() instanceof ICreativeConfigHolder) || !((ICreativeConfigHolder)field.get()).isEmpty(side))) {
                    field.restoreDefault(side, ignoreRestart);
                }
            }
        }
    }
    
    @Override
    public JsonObject save(final boolean saveDefault, final boolean ignoreRestart, final Side side) {
        final JsonObject object = new JsonObject();
        for (int i = 0; i < this.fields.size(); ++i) {
            final T field = (T)this.fields.get(i).value;
            if (field.is(side) && (!ignoreRestart || !field.requiresRestart) && (saveDefault || !field.isDefault(side))) {
                object.add(field.name, ConfigTypeConveration.write(field.getType(), field.get(), field.getDefault(), saveDefault, ignoreRestart, side, (field instanceof ConfigKey.ConfigKeyField) ? field : null));
            }
        }
        return object;
    }
}
