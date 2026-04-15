// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedTextRenderStatic extends BakedTextRender
{
    private final IExpressionNode.INodeObject<String> text;
    
    public BakedTextRenderStatic(final NodeVariableObject<String> varText, final NodeVariableDouble varWidth, final NodeVariableDouble varHeight, final IExpressionNode.INodeDouble scale, final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeLong colour, final String fontTexture, final IExpressionNode.INodeObject<String> text) {
        super(varText, varWidth, varHeight, scale, x, y, colour, fontTexture);
        this.text = text;
    }
    
    @Override
    public String getText() {
        return this.text.evaluate();
    }
}
