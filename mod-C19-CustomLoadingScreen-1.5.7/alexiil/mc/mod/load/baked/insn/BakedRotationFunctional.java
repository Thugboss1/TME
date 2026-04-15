// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedRotationFunctional extends BakedInsn
{
    private final IExpressionNode.INodeDouble angle;
    private final IExpressionNode.INodeDouble x;
    private final IExpressionNode.INodeDouble y;
    private final IExpressionNode.INodeDouble z;
    
    public BakedRotationFunctional(final IExpressionNode.INodeDouble angle, final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeDouble z) {
        this.angle = angle;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public void render() {
        final double angle = this.angle.evaluate();
        final double x = this.x.evaluate();
        final double y = this.y.evaluate();
        final double z = this.z.evaluate();
        GL11.glRotated(angle, x, y, z);
    }
}
