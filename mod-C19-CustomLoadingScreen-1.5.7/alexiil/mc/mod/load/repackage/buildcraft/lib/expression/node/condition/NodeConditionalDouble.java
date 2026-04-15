// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeConditionalDouble implements IExpressionNode.INodeDouble, IDependantNode
{
    private final IExpressionNode.INodeBoolean condition;
    private final IExpressionNode.INodeDouble ifTrue;
    private final IExpressionNode.INodeDouble ifFalse;
    
    public NodeConditionalDouble(final IExpressionNode.INodeBoolean condition, final IExpressionNode.INodeDouble ifTrue, final IExpressionNode.INodeDouble ifFalse) {
        this.condition = condition;
        this.ifTrue = ifTrue;
        this.ifFalse = ifFalse;
    }
    
    @Override
    public double evaluate() {
        return this.condition.evaluate() ? this.ifTrue.evaluate() : this.ifFalse.evaluate();
    }
    
    @Override
    public IExpressionNode.INodeDouble inline() {
        final IExpressionNode.INodeBoolean c = this.condition.inline();
        final IExpressionNode.INodeDouble t = this.ifTrue.inline();
        final IExpressionNode.INodeDouble f = this.ifFalse.inline();
        if (c instanceof NodeConstantBoolean && t instanceof NodeConstantDouble && f instanceof NodeConstantDouble) {
            return new NodeConstantDouble(((NodeConstantBoolean)c).value ? ((NodeConstantDouble)t).value : ((NodeConstantDouble)f).value);
        }
        if (c != this.condition || t != this.ifTrue || f != this.ifFalse) {
            return new NodeConditionalDouble(c, t, f);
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
