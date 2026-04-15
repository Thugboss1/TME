// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.baked.BakedTickable;

public abstract class BakedInsn extends BakedTickable
{
    public abstract void render();
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        this.render();
    }
}
