// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;

public class BakedConfig extends BakedTickable
{
    public final BakedVariable[] variables;
    public final BakedRenderingPart[] renderingParts;
    public final BakedAction[] actions;
    public final BakedFactory[] factories;
    
    public BakedConfig(final BakedVariable[] vars, final BakedRenderingPart[] renderingParts, final BakedAction[] actions, final BakedFactory[] factories) {
        this.variables = vars;
        this.renderingParts = renderingParts;
        this.actions = actions;
        this.factories = factories;
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
    }
    
    @Override
    public void preLoad(final MinecraftDisplayerRenderer renderer) {
        super.preLoad(renderer);
        for (final BakedRenderingPart part : this.renderingParts) {
            part.preLoad(renderer);
        }
        for (final BakedFactory factory : this.factories) {
            factory.preLoad(renderer);
        }
    }
}
