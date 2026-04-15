// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.texture;

import java.util.function.Function;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class AnimatedColoredTexture extends TextureColoredTexture
{
    private TextureAtlasSprite actualTexture;
    
    public AnimatedColoredTexture(final ResourceLocation addTexture, final ResourceLocation baseTexture, final String spriteName) {
        super(addTexture, baseTexture, spriteName);
    }
    
    @Override
    public boolean load(final IResourceManager manager, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        if (this.addTexture.func_110970_k() > 0) {
            this.actualTexture = this.addTexture;
        }
        else {
            this.actualTexture = textureGetter.apply(this.addTextureLocation);
        }
        return super.load(manager, location, textureGetter);
    }
    
    @Override
    protected void processData(final int[] data) {
    }
}
