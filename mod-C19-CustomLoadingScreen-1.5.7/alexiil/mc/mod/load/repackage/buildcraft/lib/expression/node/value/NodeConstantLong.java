// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public final class NodeConstantLong implements IExpressionNode.INodeLong, IConstantNode
{
    public static final NodeConstantLong ZERO;
    public final long value;
    
    public NodeConstantLong(final long value) {
        this.value = value;
    }
    
    public static NodeConstantLong of(final long value) {
        return new NodeConstantLong(value);
    }
    
    @Override
    public long evaluate() {
        return this.value;
    }
    
    @Override
    public IExpressionNode.INodeLong inline() {
        return this;
    }
    
    @Override
    public String toString() {
        return this.value + "L";
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(this.value);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final NodeConstantLong other = (NodeConstantLong)obj;
        return this.value == other.value;
    }
    
    static {
        ZERO = new NodeConstantLong(0L);
    }
}
