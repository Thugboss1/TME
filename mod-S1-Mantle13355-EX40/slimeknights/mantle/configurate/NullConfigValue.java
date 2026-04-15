// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import java.util.Collections;

class NullConfigValue extends ConfigValue
{
    NullConfigValue(final SimpleConfigurationNode holder) {
        super(holder);
    }
    
    public Object getValue() {
        return null;
    }
    
    public void setValue(final Object value) {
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
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof NullConfigValue;
    }
    
    @Override
    public int hashCode() {
        return 1009;
    }
}
