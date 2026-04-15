// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedColourFunctional extends BakedInsn
{
    private final IExpressionNode.INodeDouble a;
    private final IExpressionNode.INodeDouble r;
    private final IExpressionNode.INodeDouble g;
    private final IExpressionNode.INodeDouble b;
    
    public BakedColourFunctional(final IExpressionNode.INodeDouble a, final IExpressionNode.INodeDouble r, final IExpressionNode.INodeDouble g, final IExpressionNode.INodeDouble b) {
        this.a = a;
        this.r = r;
        this.g = g;
        this.b = b;
    }
    
    @Override
    public void render() {
        GL11.glColor4d(this.r.evaluate(), this.g.evaluate(), this.b.evaluate(), this.a.evaluate());
    }
}
