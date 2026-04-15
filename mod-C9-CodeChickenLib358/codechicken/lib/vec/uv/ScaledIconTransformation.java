// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec.uv;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class ScaledIconTransformation extends IconTransformation
{
    double su;
    double sv;
    
    public ScaledIconTransformation(final TextureAtlasSprite icon) {
        super(icon);
        this.su = 0.0;
        this.sv = 0.0;
    }
    
    public ScaledIconTransformation(final TextureAtlasSprite icon, final double scaleu, final double scalev) {
        super(icon);
        this.su = 0.0;
        this.sv = 0.0;
        this.su = scaleu;
        this.sv = scalev;
    }
    
    @Override
    public void apply(final UV texcoord) {
        texcoord.u = this.icon.func_94214_a(texcoord.u % 2.0 * 16.0) + this.su * (this.icon.func_94212_f() - this.icon.func_94209_e());
        texcoord.v = this.icon.func_94207_b(texcoord.v % 2.0 * 16.0) + this.sv * (this.icon.func_94210_h() - this.icon.func_94206_g());
    }
}
