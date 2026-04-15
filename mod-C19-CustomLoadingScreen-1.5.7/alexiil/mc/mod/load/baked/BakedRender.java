// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;

public abstract class BakedRender extends BakedTickable
{
    public abstract void evaluateVariables(final MinecraftDisplayerRenderer p0);
    
    public abstract void render(final MinecraftDisplayerRenderer p0);
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        this.render(renderer);
    }
    
    public abstract String getLocation();
}
