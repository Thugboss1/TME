// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeConditionalBoolean implements IExpressionNode.INodeBoolean, IDependantNode
{
    private final IExpressionNode.INodeBoolean condition;
    private final IExpressionNode.INodeBoolean ifTrue;
    private final IExpressionNode.INodeBoolean ifFalse;
    
    public NodeConditionalBoolean(final IExpressionNode.INodeBoolean condition, final IExpressionNode.INodeBoolean ifTrue, final IExpressionNode.INodeBoolean ifFalse) {
        this.condition = condition;
        this.ifTrue = ifTrue;
        this.ifFalse = ifFalse;
    }
    
    @Override
    public boolean evaluate() {
        return this.condition.evaluate() ? this.ifTrue.evaluate() : this.ifFalse.evaluate();
    }
    
    @Override
    public IExpressionNode.INodeBoolean inline() {
        final IExpressionNode.INodeBoolean c = this.condition.inline();
        final IExpressionNode.INodeBoolean t = this.ifTrue.inline();
        final IExpressionNode.INodeBoolean f = this.ifFalse.inline();
        if (c instanceof NodeConstantBoolean) {
            return ((NodeConstantBoolean)c).value ? t : f;
        }
        if (c != this.condition || t != this.ifTrue || f != this.ifFalse) {
            return new NodeConditionalBoolean(c, t, f);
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
