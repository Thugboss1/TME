// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.Locale;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;

public abstract class NodeVariable implements IVariableNode
{
    public final String name;
    protected boolean isConst;
    
    public NodeVariable(final String name) {
        this.isConst = false;
        this.name = name.toLowerCase(Locale.ROOT);
    }
    
    @Override
    public void setConstant(final boolean isConst) {
        this.isConst = isConst;
    }
    
    @Override
    public boolean isConstant() {
        return this.isConst;
    }
    
    public abstract void setConstantSource(final IExpressionNode p0);
    
    @Override
    public String toString() {
        return "variable: " + this.name + " = " + this.evaluateAsString();
    }
}
