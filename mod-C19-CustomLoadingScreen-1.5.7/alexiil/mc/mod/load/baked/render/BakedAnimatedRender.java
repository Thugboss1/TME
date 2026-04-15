// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class BakedAnimatedRender extends BakedImageRender
{
    private final IExpressionNode.INodeDouble frame;
    private final boolean loop;
    
    public BakedAnimatedRender(final NodeVariableDouble varWidth, final NodeVariableDouble varHeight, final String res, final BakedArea pos, final BakedArea tex, final IExpressionNode.INodeDouble frame, final boolean loop) {
        super(varWidth, varHeight, res, pos, tex);
        this.frame = frame;
        this.loop = loop;
    }
    
    @Override
    public void bindTexture(final MinecraftDisplayerRenderer renderer) {
        renderer.animator.bindTexture(this.res.toString(), (int)this.frame.evaluate(), this.loop);
    }
}
