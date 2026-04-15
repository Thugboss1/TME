// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import java.util.function.Function;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeCastToString implements IExpressionNode.INodeObject<String>, IDependantNode
{
    private final IExpressionNode from;
    
    public NodeCastToString(final IExpressionNode from) {
        this.from = from;
    }
    
    @Override
    public Class<String> getType() {
        return String.class;
    }
    
    @Override
    public String evaluate() {
        return this.from.evaluateAsString();
    }
    
    @Override
    public IExpressionNode.INodeObject<String> inline() {
        return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<String>)this, this.from, (Function<IExpressionNode, IExpressionNode.INodeObject<String>>)NodeCastToString::new, f -> new NodeConstantObject((Class<Object>)String.class, f.evaluateAsString()));
    }
    
    @Override
    public void visitDependants(final IDependancyVisitor visitor) {
        visitor.dependOn(this.from);
    }
    
    @Override
    public String toString() {
        return "_to_string(" + this.from + ")";
    }
}
