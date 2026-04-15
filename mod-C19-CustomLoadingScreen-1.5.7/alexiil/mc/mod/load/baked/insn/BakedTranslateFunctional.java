// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedTranslateFunctional extends BakedInsn
{
    private final IExpressionNode.INodeDouble x;
    private final IExpressionNode.INodeDouble y;
    private final IExpressionNode.INodeDouble z;
    
    public static BakedTranslateFunctional bake(final String x, final String y, final FunctionContext functions) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble expX = GenericExpressionCompiler.compileExpressionDouble(x, functions);
        final IExpressionNode.INodeDouble expY = GenericExpressionCompiler.compileExpressionDouble(y, functions);
        return new BakedTranslateFunctional(expX, expY, NodeConstantDouble.ZERO);
    }
    
    public BakedTranslateFunctional(final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeDouble z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public void render() {
        GL11.glTranslated(this.x.evaluate(), this.y.evaluate(), this.z.evaluate());
    }
}
