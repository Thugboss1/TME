// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedScaleFunctional extends BakedInsn
{
    private final IExpressionNode.INodeDouble x;
    private final IExpressionNode.INodeDouble y;
    private final IExpressionNode.INodeDouble z;
    
    public BakedScaleFunctional(final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeDouble z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public void render() {
        GL11.glScaled(this.x.evaluate(), this.y.evaluate(), this.z.evaluate());
    }
}
