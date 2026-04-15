// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public final class NodeConstantObject<T> implements IExpressionNode.INodeObject<T>, IConstantNode
{
    public static final NodeConstantObject<String> EMPTY_STRING;
    public final Class<T> type;
    public final T value;
    
    public NodeConstantObject(final Class<T> type, final T value) {
        this.type = type;
        this.value = value;
    }
    
    @Override
    public Class<T> getType() {
        return this.type;
    }
    
    @Override
    public T evaluate() {
        return this.value;
    }
    
    @Override
    public IExpressionNode.INodeObject<T> inline() {
        return this;
    }
    
    @Override
    public String toString() {
        return (this.value instanceof String) ? ("'" + this.value + "'") : this.value.toString();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.value);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final NodeConstantObject<?> other = (NodeConstantObject<?>)obj;
        return this.getType() == other.getType() && Objects.equals(this.value, other.value);
    }
    
    static {
        EMPTY_STRING = new NodeConstantObject<String>(String.class, "");
    }
}
