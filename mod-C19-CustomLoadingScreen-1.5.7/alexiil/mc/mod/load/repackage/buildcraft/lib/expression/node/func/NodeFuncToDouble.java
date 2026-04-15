// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncToDouble implements INodeFunc.INodeFuncDouble, IExpressionNode.INodeDouble
{
    private final String name;
    private final IFuncToDouble func;
    
    public NodeFuncToDouble(final String name, final IFuncToDouble func) {
        this.name = name;
        this.func = func;
    }
    
    @Override
    public double evaluate() {
        return this.func.apply();
    }
    
    @Override
    public IExpressionNode.INodeDouble inline() {
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        return this;
    }
    
    @Override
    public String toString() {
        return "[ -> double] { " + this.name + " }";
    }
    
    public interface IFuncToDouble
    {
        double apply();
    }
}
