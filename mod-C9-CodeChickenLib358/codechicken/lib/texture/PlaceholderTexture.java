// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class PlaceholderTexture extends TextureAtlasSprite
{
    protected PlaceholderTexture(final String par1) {
        super(par1);
    }
    
    public boolean hasCustomLoader(final IResourceManager manager, final ResourceLocation location) {
        return true;
    }
    
    public boolean load(final IResourceManager manager, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        return true;
    }
}
