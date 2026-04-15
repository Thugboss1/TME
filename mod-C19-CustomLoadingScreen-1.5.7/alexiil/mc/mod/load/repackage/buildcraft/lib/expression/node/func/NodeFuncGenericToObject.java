// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncGenericToObject<T> extends NodeFuncGeneric implements INodeFunc.INodeFuncObject<T>
{
    protected final IExpressionNode.INodeObject<T> node;
    
    public NodeFuncGenericToObject(final IExpressionNode.INodeObject<T> node, final Class<?>[] types, final IVariableNode[] nodes) {
        super(node, types, nodes);
        this.node = node;
    }
    
    @Override
    public IExpressionNode.INodeObject<T> getNode(final INodeStack stack) throws InvalidExpressionException {
        return new FuncObject(this.popArgs(stack));
    }
    
    @Override
    public Class<T> getType() {
        return this.node.getType();
    }
    
    protected class FuncObject extends Func implements IExpressionNode.INodeObject<T>
    {
        public FuncObject(final IExpressionNode[] argsIn) {
            super(argsIn);
        }
        
        @Override
        public Class<T> getType() {
            return NodeFuncGenericToObject.this.node.getType();
        }
        
        @Override
        public T evaluate() {
            this.setupEvaluate(this.realArgs);
            return NodeFuncGenericToObject.this.node.evaluate();
        }
        
        @Override
        public IExpressionNode.INodeObject<T> inline() {
            final IExpressionNode[] newArgs = new IExpressionNode[this.realArgs.length];
            final InlineType type = this.setupInline(newArgs);
            if (type == InlineType.FULL) {
                this.setupEvaluate(newArgs);
                return new NodeConstantObject<T>(this.getType(), NodeFuncGenericToObject.this.node.evaluate());
            }
            if (type == InlineType.PARTIAL) {
                return new FuncObject(newArgs);
            }
            return this;
        }
    }
}
