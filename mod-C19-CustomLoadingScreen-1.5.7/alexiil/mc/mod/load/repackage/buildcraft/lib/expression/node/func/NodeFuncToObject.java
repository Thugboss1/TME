// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import java.util.function.Supplier;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncToObject<T> implements INodeFunc.INodeFuncObject<T>, IExpressionNode.INodeObject<T>
{
    private final String name;
    private final Class<T> type;
    private final Supplier<T> func;
    
    public NodeFuncToObject(final String name, final Class<T> type, final Supplier<T> func) {
        this.name = name;
        this.type = type;
        this.func = func;
    }
    
    @Override
    public Class<T> getType() {
        return this.type;
    }
    
    @Override
    public T evaluate() {
        return this.func.get();
    }
    
    @Override
    public IExpressionNode.INodeObject<T> getNode(final INodeStack stack) throws InvalidExpressionException {
        return this;
    }
    
    @Override
    public String toString() {
        return "[ -> " + this.getType() + "] { " + this.name + " }";
    }
}
