// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;

public class NodeVariableBoolean extends NodeVariable implements IVariableNode.IVariableNodeBoolean, IDependantNode
{
    public boolean value;
    private IExpressionNode.INodeBoolean src;
    
    public NodeVariableBoolean(final String name) {
        super(name);
        this.src = null;
    }
    
    @Override
    public boolean evaluate() {
        return (this.src != null) ? this.src.evaluate() : this.value;
    }
    
    @Override
    public IExpressionNode.INodeBoolean inline() {
        if (this.isConst) {
            return NodeConstantBoolean.of(this.value);
        }
        if (this.src != null) {
            return this.src.inline();
        }
        return this;
    }
    
    @Override
    public void set(final boolean value) {
        this.value = value;
    }
    
    @Override
    public void setConstantSource(final IExpressionNode source) {
        if (this.src != null) {
            throw new IllegalStateException("Already have a constant source");
        }
        this.src = (IExpressionNode.INodeBoolean)source;
    }
    
    @Override
    public void visitDependants(final IDependancyVisitor visitor) {
        if (this.src != null) {
            visitor.dependOn(this.src);
        }
        else {
            visitor.dependOnExplictly(this);
        }
    }
}
