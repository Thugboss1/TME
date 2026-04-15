// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncGenericToBoolean extends NodeFuncGeneric implements INodeFunc.INodeFuncBoolean
{
    protected final IExpressionNode.INodeBoolean node;
    
    public NodeFuncGenericToBoolean(final IExpressionNode.INodeBoolean node, final Class<?>[] types, final IVariableNode[] nodes) {
        super(node, types, nodes);
        this.node = node;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        return new FuncBoolean(this.popArgs(stack));
    }
    
    protected class FuncBoolean extends Func implements IExpressionNode.INodeBoolean
    {
        public FuncBoolean(final IExpressionNode[] argsIn) {
            super(argsIn);
        }
        
        @Override
        public boolean evaluate() {
            this.setupEvaluate(this.realArgs);
            return NodeFuncGenericToBoolean.this.node.evaluate();
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            final IExpressionNode[] newArgs = new IExpressionNode[this.realArgs.length];
            final InlineType type = this.setupInline(newArgs);
            if (type == InlineType.FULL) {
                this.setupEvaluate(newArgs);
                return NodeConstantBoolean.of(NodeFuncGenericToBoolean.this.node.evaluate());
            }
            if (type == InlineType.PARTIAL) {
                return new FuncBoolean(newArgs);
            }
            return this;
        }
    }
}
