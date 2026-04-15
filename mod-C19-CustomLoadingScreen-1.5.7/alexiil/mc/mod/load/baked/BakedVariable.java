// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;

public class BakedVariable extends BakedTickable
{
    private final boolean constant;
    private final IVariableNode varNode;
    private final IExpressionNode expNode;
    
    public BakedVariable(final boolean constant, final IVariableNode varNode, final IExpressionNode expNode) {
        this.constant = constant;
        this.varNode = varNode;
        this.expNode = expNode;
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        if (!this.constant) {
            this.varNode.set(this.expNode);
        }
    }
    
    public BakedVariable copyAsConstant() {
        return new BakedVariable(false, this.varNode, NodeTypes.createConstantNode(this.expNode));
    }
    
    @Override
    public String toString() {
        return "" + this.expNode;
    }
}
