// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import com.google.common.base.Objects;
import java.util.Collections;
import com.google.common.base.Preconditions;

class ScalarConfigValue extends ConfigValue
{
    private volatile Object value;
    
    ScalarConfigValue(final SimpleConfigurationNode holder) {
        super(holder);
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public void setValue(final Object value) {
        Preconditions.checkNotNull(value);
        if (!this.holder.getOptions().acceptsType(value.getClass())) {
            throw new IllegalArgumentException("Configuration does not accept objects of type " + value.getClass());
        }
        this.value = value;
    }
    
    @Override
    SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value) {
        return null;
    }
    
    @Override
    SimpleConfigurationNode putChildIfAbsent(final Object key, final SimpleConfigurationNode value) {
        return null;
    }
    
    public SimpleConfigurationNode getChild(final Object key) {
        return null;
    }
    
    public Iterable<SimpleConfigurationNode> iterateChildren() {
        return (Iterable<SimpleConfigurationNode>)Collections.emptySet();
    }
    
    public void clear() {
        this.value = null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ScalarConfigValue that = (ScalarConfigValue)o;
        return Objects.equal(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.value });
    }
}
