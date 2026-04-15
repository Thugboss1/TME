// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncToBoolean implements INodeFunc.INodeFuncBoolean, IExpressionNode.INodeBoolean
{
    private final String name;
    private final IFuncToBoolean func;
    
    public NodeFuncToBoolean(final String name, final IFuncToBoolean func) {
        this.name = name;
        this.func = func;
    }
    
    @Override
    public boolean evaluate() {
        return this.func.apply();
    }
    
    @Override
    public IExpressionNode.INodeBoolean inline() {
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        return this;
    }
    
    @Override
    public String toString() {
        return "[ -> boolean] { " + this.name + " }";
    }
    
    public interface IFuncToBoolean
    {
        boolean apply();
    }
}
