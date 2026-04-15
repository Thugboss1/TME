// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import java.util.function.Function;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeCastLongToDouble implements IExpressionNode.INodeDouble, IDependantNode
{
    private final IExpressionNode.INodeLong from;
    
    public NodeCastLongToDouble(final IExpressionNode.INodeLong from) {
        this.from = from;
    }
    
    @Override
    public double evaluate() {
        return (double)this.from.evaluate();
    }
    
    @Override
    public IExpressionNode.INodeDouble inline() {
        return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.from, (Function<IExpressionNode.INodeLong, IExpressionNode.INodeDouble>)NodeCastLongToDouble::new, f -> new NodeConstantDouble((double)f.evaluate()));
    }
    
    @Override
    public void visitDependants(final IDependancyVisitor visitor) {
        visitor.dependOn(this.from);
    }
    
    @Override
    public String toString() {
        return "_long_to_double( " + this.from + " )";
    }
}
