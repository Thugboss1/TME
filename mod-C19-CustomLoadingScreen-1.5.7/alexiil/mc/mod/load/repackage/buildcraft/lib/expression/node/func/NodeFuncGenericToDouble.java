// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncGenericToDouble extends NodeFuncGeneric implements INodeFunc.INodeFuncDouble
{
    protected final IExpressionNode.INodeDouble node;
    
    public NodeFuncGenericToDouble(final IExpressionNode.INodeDouble node, final Class<?>[] types, final IVariableNode[] nodes) {
        super(node, types, nodes);
        this.node = node;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        return new FuncDouble(this.popArgs(stack));
    }
    
    protected class FuncDouble extends Func implements IExpressionNode.INodeDouble
    {
        public FuncDouble(final IExpressionNode[] argsIn) {
            super(argsIn);
        }
        
        @Override
        public double evaluate() {
            this.setupEvaluate(this.realArgs);
            return NodeFuncGenericToDouble.this.node.evaluate();
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            final IExpressionNode[] newArgs = new IExpressionNode[this.realArgs.length];
            final InlineType type = this.setupInline(newArgs);
            if (type == InlineType.FULL) {
                this.setupEvaluate(newArgs);
                return new NodeConstantDouble(NodeFuncGenericToDouble.this.node.evaluate());
            }
            if (type == InlineType.PARTIAL) {
                return new FuncDouble(newArgs);
            }
            return this;
        }
    }
}
