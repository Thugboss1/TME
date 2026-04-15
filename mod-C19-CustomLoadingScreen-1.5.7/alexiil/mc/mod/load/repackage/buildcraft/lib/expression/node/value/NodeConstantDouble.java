// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public final class NodeConstantDouble implements IExpressionNode.INodeDouble, IConstantNode
{
    public static final NodeConstantDouble ZERO;
    public static final NodeConstantDouble ONE;
    public final double value;
    
    public NodeConstantDouble(final double value) {
        this.value = value;
    }
    
    public static NodeConstantDouble of(final double value) {
        return new NodeConstantDouble(value);
    }
    
    @Override
    public double evaluate() {
        return this.value;
    }
    
    @Override
    public IExpressionNode.INodeDouble inline() {
        return this;
    }
    
    @Override
    public String toString() {
        return Double.toString(this.value) + "D";
    }
    
    @Override
    public int hashCode() {
        return Double.hashCode(this.value);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this == obj || (obj != null && this.getClass() == obj.getClass() && this.value == ((NodeConstantDouble)obj).value);
    }
    
    static {
        ZERO = new NodeConstantDouble(0.0);
        ONE = new NodeConstantDouble(1.0);
    }
}
