// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncToLong implements INodeFunc.INodeFuncLong, IExpressionNode.INodeLong
{
    private final String name;
    private final IFuncToLong func;
    
    public NodeFuncToLong(final String name, final IFuncToLong func) {
        this.name = name;
        this.func = func;
    }
    
    @Override
    public long evaluate() {
        return this.func.apply();
    }
    
    @Override
    public IExpressionNode.INodeLong inline() {
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        return this;
    }
    
    @Override
    public String toString() {
        return "[ -> long] { " + this.name + " }";
    }
    
    public interface IFuncToLong
    {
        long apply();
    }
}
