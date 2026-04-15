// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec.uv;

import codechicken.lib.vec.ITransformation;
import codechicken.lib.vec.IrreversibleTransformationException;
import codechicken.lib.render.CCRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class MultiIconTransformation extends UVTransformation
{
    public TextureAtlasSprite[] icons;
    private TextureAtlasSprite icon;
    
    public MultiIconTransformation(final TextureAtlasSprite... icons) {
        this.icons = icons;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        super.operate(state);
        state.sprite = this.icon;
    }
    
    @Override
    public void apply(final UV uv) {
        this.icon = this.icons[uv.tex % this.icons.length];
        uv.u = this.icon.func_94214_a(uv.u * 16.0);
        uv.v = this.icon.func_94207_b(uv.v * 16.0);
    }
    
    @Override
    public UVTransformation inverse() {
        throw new IrreversibleTransformationException(this);
    }
}
