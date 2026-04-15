// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeConditionalLong implements IExpressionNode.INodeLong, IDependantNode
{
    private final IExpressionNode.INodeBoolean condition;
    private final IExpressionNode.INodeLong ifTrue;
    private final IExpressionNode.INodeLong ifFalse;
    
    public NodeConditionalLong(final IExpressionNode.INodeBoolean condition, final IExpressionNode.INodeLong ifTrue, final IExpressionNode.INodeLong ifFalse) {
        this.condition = condition;
        this.ifTrue = ifTrue;
        this.ifFalse = ifFalse;
    }
    
    @Override
    public long evaluate() {
        return this.condition.evaluate() ? this.ifTrue.evaluate() : this.ifFalse.evaluate();
    }
    
    @Override
    public IExpressionNode.INodeLong inline() {
        final IExpressionNode.INodeBoolean c = this.condition.inline();
        final IExpressionNode.INodeLong t = this.ifTrue.inline();
        final IExpressionNode.INodeLong f = this.ifFalse.inline();
        if (c instanceof NodeConstantBoolean && t instanceof NodeConstantLong && f instanceof NodeConstantLong) {
            return new NodeConstantLong(((NodeConstantBoolean)c).value ? ((NodeConstantLong)t).value : ((NodeConstantLong)f).value);
        }
        if (c != this.condition || t != this.ifTrue || f != this.ifFalse) {
            return new NodeConditionalLong(c, t, f);
        }
        if (c instanceof NodeConstantBoolean) {
            return ((NodeConstantBoolean)c).value ? t : f;
        }
        return this;
    }
    
    @Override
    public void visitDependants(final IDependancyVisitor visitor) {
        visitor.dependOn(this.condition, this.ifTrue, this.ifFalse);
    }
    
    @Override
    public String toString() {
        return "(" + this.condition + ") ? (" + this.ifTrue + ") : (" + this.ifFalse + ")";
    }
}
