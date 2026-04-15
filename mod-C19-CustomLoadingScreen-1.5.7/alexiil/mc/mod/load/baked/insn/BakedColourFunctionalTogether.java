// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedColourFunctionalTogether extends BakedInsn
{
    private final IExpressionNode.INodeLong argb;
    
    public BakedColourFunctionalTogether(final IExpressionNode.INodeLong argb) {
        this.argb = argb;
    }
    
    @Override
    public void render() {
        final long value = this.argb.evaluate();
        final float a = (value >> 24 & 0xFFL) / 255.0f;
        final float r = (value >> 16 & 0xFFL) / 255.0f;
        final float g = (value >> 8 & 0xFFL) / 255.0f;
        final float b = (value & 0xFFL) / 255.0f;
        GL11.glColor4f(r, g, b, a);
    }
}
