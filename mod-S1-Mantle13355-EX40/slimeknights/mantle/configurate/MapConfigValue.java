// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import com.google.common.base.Objects;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentMap;

class MapConfigValue extends ConfigValue
{
    volatile ConcurrentMap<Object, SimpleConfigurationNode> values;
    
    public MapConfigValue(final SimpleConfigurationNode holder) {
        super(holder);
        this.values = this.newMap();
    }
    
    public Object getValue() {
        final Map<Object, Object> value = new LinkedHashMap<Object, Object>();
        for (final Map.Entry<Object, ? extends SimpleConfigurationNode> ent : this.values.entrySet()) {
            value.put(ent.getKey(), ((SimpleConfigurationNode)ent.getValue()).getValue());
        }
        return value;
    }
    
    public void setValue(final Object value) {
        if (value instanceof Map) {
            final ConcurrentMap<Object, SimpleConfigurationNode> newValue = this.newMap();
            for (final Map.Entry<?, ?> ent : ((Map)value).entrySet()) {
                if (ent.getValue() == null) {
                    continue;
                }
                final SimpleConfigurationNode child = this.holder.createNode(ent.getKey());
                newValue.put(ent.getKey(), child);
                child.attached = true;
                child.setValue((Object)ent.getValue());
            }
            synchronized (this) {
                final ConcurrentMap<Object, SimpleConfigurationNode> oldMap = this.values;
                this.values = newValue;
                this.detachChildren(oldMap);
            }
            return;
        }
        throw new IllegalArgumentException("Map configuration values can only be set to values of type Map");
    }
    
    @Override
    SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value) {
        if (value == null) {
            return this.values.remove(key);
        }
        return this.values.put(key, value);
    }
    
    @Override
    SimpleConfigurationNode putChildIfAbsent(final Object key, final SimpleConfigurationNode value) {
        if (value == null) {
            return this.values.remove(key);
        }
        return this.values.putIfAbsent(key, value);
    }
    
    public SimpleConfigurationNode getChild(final Object key) {
        return this.values.get(key);
    }
    
    public Iterable<SimpleConfigurationNode> iterateChildren() {
        return (Iterable<SimpleConfigurationNode>)this.values.values();
    }
    
    private void detachChildren(final Map<Object, SimpleConfigurationNode> map) {
        for (final SimpleConfigurationNode value : map.values()) {
            value.attached = false;
            value.clear();
        }
    }
    
    public void clear() {
        synchronized (this) {
            final ConcurrentMap<Object, SimpleConfigurationNode> oldMap = this.values;
            this.values = this.newMap();
            this.detachChildren(oldMap);
        }
    }
    
    private ConcurrentMap<Object, SimpleConfigurationNode> newMap() {
        return this.holder.getOptions().getMapFactory().create();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MapConfigValue that = (MapConfigValue)o;
        return Objects.equal((Object)this.values, (Object)that.values);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.values });
    }
}
