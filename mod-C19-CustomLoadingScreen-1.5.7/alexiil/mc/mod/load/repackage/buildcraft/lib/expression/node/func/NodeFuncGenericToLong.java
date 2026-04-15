// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncGenericToLong extends NodeFuncGeneric implements INodeFunc.INodeFuncLong
{
    private final IExpressionNode.INodeLong node;
    
    public NodeFuncGenericToLong(final IExpressionNode.INodeLong node, final Class<?>[] types, final IVariableNode[] nodes) {
        super(node, types, nodes);
        this.node = node;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        return new FuncLong(this.popArgs(stack));
    }
    
    private class FuncLong extends Func implements IExpressionNode.INodeLong
    {
        public FuncLong(final IExpressionNode[] argsIn) {
            super(argsIn);
        }
        
        @Override
        public long evaluate() {
            this.setupEvaluate(this.realArgs);
            return NodeFuncGenericToLong.this.node.evaluate();
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            final IExpressionNode[] newArgs = new IExpressionNode[this.realArgs.length];
            final InlineType type = this.setupInline(newArgs);
            if (type == InlineType.FULL) {
                this.setupEvaluate(newArgs);
                return new NodeConstantLong(NodeFuncGenericToLong.this.node.evaluate());
            }
            if (type == InlineType.PARTIAL) {
                return new FuncLong(newArgs);
            }
            return this;
        }
    }
}
