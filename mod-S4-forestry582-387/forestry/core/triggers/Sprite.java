// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.triggers;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import buildcraft.api.core.render.ISprite;

public class Sprite implements ISprite
{
    private final ResourceLocation rl;
    
    public Sprite(final ResourceLocation rl) {
        this.rl = rl;
    }
    
    public void bindTexture() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.rl);
    }
    
    public double getInterpU(final double u) {
        return u;
    }
    
    public double getInterpV(final double v) {
        return v;
    }
}
