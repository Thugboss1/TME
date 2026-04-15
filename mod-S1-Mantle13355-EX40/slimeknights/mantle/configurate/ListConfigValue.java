// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

class ListConfigValue extends ConfigValue
{
    final AtomicReference<List<SimpleConfigurationNode>> values;
    
    ListConfigValue(final SimpleConfigurationNode holder) {
        super(holder);
        (this.values = new AtomicReference<List<SimpleConfigurationNode>>()).set(new ArrayList<SimpleConfigurationNode>());
    }
    
    ListConfigValue(final SimpleConfigurationNode holder, final Object startValue) {
        super(holder);
        (this.values = new AtomicReference<List<SimpleConfigurationNode>>()).set(new ArrayList<SimpleConfigurationNode>());
        final SimpleConfigurationNode child = holder.createNode(0);
        child.attached = true;
        child.setValue(startValue);
        this.values.get().add(child);
    }
    
    public Object getValue() {
        final List<SimpleConfigurationNode> values = this.values.get();
        synchronized (values) {
            final List<Object> ret = new ArrayList<Object>(values.size());
            for (final SimpleConfigurationNode obj : values) {
                ret.add(obj.getValue());
            }
            return ret.isEmpty() ? null : ret;
        }
    }
    
    public void setValue(Object value) {
        if (!(value instanceof Collection)) {
            value = Collections.singleton(value);
        }
        final Collection<?> valueList = (Collection<?>)value;
        final List<SimpleConfigurationNode> newValue = new ArrayList<SimpleConfigurationNode>(valueList.size());
        int count = 0;
        for (final Object o : valueList) {
            if (o == null) {
                continue;
            }
            final SimpleConfigurationNode child = this.holder.createNode(count);
            newValue.add(count, child);
            child.attached = true;
            child.setValue(o);
            ++count;
        }
        this.detachNodes(this.values.getAndSet(newValue));
    }
    
    public SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value) {
        return this.putChild(key, value, false);
    }
    
    @Override
    SimpleConfigurationNode putChildIfAbsent(final Object key, final SimpleConfigurationNode value) {
        return this.putChild(key, value, true);
    }
    
    private SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value, final boolean onlyIfAbsent) {
        SimpleConfigurationNode ret = null;
        List<SimpleConfigurationNode> values;
        do {
            values = this.values.get();
            synchronized (values) {
                final int index = (int)key;
                if (value == null) {
                    if (index >= values.size()) {
                        continue;
                    }
                    ret = values.remove(index);
                    for (int i = index; i < values.size(); ++i) {
                        values.get(i).key = index;
                    }
                }
                else if (index >= 0 && index < values.size()) {
                    if (onlyIfAbsent) {
                        return values.get(index);
                    }
                    ret = values.set(index, value);
                }
                else if (index == -1) {
                    values.add(value);
                    value.key = values.lastIndexOf(value);
                }
                else {
                    values.add(index, value);
                }
            }
        } while (!this.values.compareAndSet(values, values));
        return ret;
    }
    
    public SimpleConfigurationNode getChild(final Object key) {
        final List<SimpleConfigurationNode> values = this.values.get();
        synchronized (values) {
            final Integer value = Types.asInt(key);
            if (value == null || value < 0 || value >= values.size()) {
                return null;
            }
            return values.get(value);
        }
    }
    
    public Iterable<SimpleConfigurationNode> iterateChildren() {
        final List<SimpleConfigurationNode> values = this.values.get();
        synchronized (values) {
            return (Iterable<SimpleConfigurationNode>)ImmutableList.copyOf((Collection)values);
        }
    }
    
    private void detachNodes(final List<SimpleConfigurationNode> children) {
        synchronized (children) {
            for (final SimpleConfigurationNode node : children) {
                node.attached = false;
                node.clear();
            }
        }
    }
    
    public void clear() {
        final List<SimpleConfigurationNode> oldValues = this.values.getAndSet(new ArrayList<SimpleConfigurationNode>());
        this.detachNodes(oldValues);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ListConfigValue that = (ListConfigValue)o;
        return Objects.equal((Object)this.values, (Object)that.values);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.values });
    }
}
