// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeTypeBase;

public final class NodeType<T> extends NodeTypeBase<T>
{
    public final Class<T> type;
    public final T defaultValue;
    
    public NodeType(final String name, final T defaultValue) {
        this(name, (Class<Object>)defaultValue.getClass(), defaultValue);
    }
    
    public NodeType(final String name, final Class<T> type, final T defaultValue) {
        super(name);
        this.type = type;
        this.defaultValue = defaultValue;
    }
    
    @Override
    protected Class<T> getType() {
        return this.type;
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this == obj || (obj != null && obj.getClass() == this.getClass() && this.type == ((NodeType)obj).type);
    }
    
    public void putConstant(final String name, final T value) {
        this.putConstant(name, this.type, value);
    }
}
