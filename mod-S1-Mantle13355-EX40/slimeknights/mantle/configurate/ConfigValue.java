// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

import java.util.Iterator;

abstract class ConfigValue
{
    protected final SimpleConfigurationNode holder;
    
    protected ConfigValue(final SimpleConfigurationNode holder) {
        this.holder = holder;
    }
    
    abstract Object getValue();
    
    abstract void setValue(final Object p0);
    
    abstract SimpleConfigurationNode putChild(final Object p0, final SimpleConfigurationNode p1);
    
    abstract SimpleConfigurationNode putChildIfAbsent(final Object p0, final SimpleConfigurationNode p1);
    
    abstract SimpleConfigurationNode getChild(final Object p0);
    
    abstract Iterable<SimpleConfigurationNode> iterateChildren();
    
    void clear() {
        final Iterator<SimpleConfigurationNode> it = this.iterateChildren().iterator();
        while (it.hasNext()) {
            final SimpleConfigurationNode node = it.next();
            node.attached = false;
            it.remove();
            if (node.getParentAttached().equals(this.holder)) {
                node.clear();
            }
        }
    }
}
