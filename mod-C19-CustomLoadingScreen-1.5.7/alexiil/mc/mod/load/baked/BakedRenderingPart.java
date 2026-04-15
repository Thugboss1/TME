// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.insn.BakedInsn;

public class BakedRenderingPart extends BakedTickable
{
    public final BakedInsn[] instructions;
    public final BakedRender render;
    public final IExpressionNode.INodeBoolean shouldRender;
    
    public BakedRenderingPart(final BakedInsn[] instructions, final BakedRender render, final IExpressionNode.INodeBoolean shouldRender) {
        this.instructions = instructions;
        this.render = render;
        if (render == null) {
            throw new NullPointerException("render");
        }
        this.shouldRender = shouldRender;
    }
    
    public void render(final MinecraftDisplayerRenderer renderer) {
        GL11.glPushMatrix();
        GL11.glMatrixMode(5889);
        GL11.glPushMatrix();
        GL11.glMatrixMode(5888);
        this.render.evaluateVariables(renderer);
        for (final BakedInsn insn : this.instructions) {
            insn.render();
        }
        this.render.render(renderer);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        if (this.shouldRender.evaluate()) {
            this.render(renderer);
        }
    }
    
    @Override
    public void preLoad(final MinecraftDisplayerRenderer renderer) {
        super.preLoad(renderer);
        for (final BakedInsn insn : this.instructions) {
            insn.preLoad(renderer);
        }
        this.render.preLoad(renderer);
    }
}
