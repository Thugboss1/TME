// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.texture;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TinkerTexture extends TextureAtlasSprite
{
    public static TextureAtlasSprite loadManually(final ResourceLocation sprite) {
        return new TinkerTexture(sprite.toString());
    }
    
    protected TinkerTexture(final String spriteName) {
        super(spriteName);
    }
}
