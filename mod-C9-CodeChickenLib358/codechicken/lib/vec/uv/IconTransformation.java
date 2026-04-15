// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec.uv;

import codechicken.lib.vec.ITransformation;
import codechicken.lib.render.CCRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class IconTransformation extends UVTransformation
{
    public TextureAtlasSprite icon;
    
    public IconTransformation(final TextureAtlasSprite icon) {
        this.icon = icon;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        super.operate(state);
        state.sprite = this.icon;
    }
    
    @Override
    public void apply(final UV uv) {
        uv.u = this.icon.func_94214_a(uv.u * 16.0);
        uv.v = this.icon.func_94207_b(uv.v * 16.0);
    }
    
    @Override
    public UVTransformation inverse() {
        return new UVTransformation() {
            @Override
            public void apply(final UV uv) {
                uv.u = IconTransformation.this.icon.func_188537_a((float)uv.u) / 16.0f;
                uv.v = IconTransformation.this.icon.func_188536_b((float)uv.v) / 16.0f;
            }
            
            @Override
            public UVTransformation inverse() {
                return new IconTransformation(IconTransformation.this.icon);
            }
        };
    }
}
