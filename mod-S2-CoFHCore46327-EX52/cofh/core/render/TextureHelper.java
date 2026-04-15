// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureMap;

public class TextureHelper
{
    public static TextureMap getTextureMap() {
        return Minecraft.func_71410_x().func_147117_R();
    }
    
    public static TextureAtlasSprite getTexture(final String location) {
        return getTextureMap().func_110572_b(location);
    }
    
    public static TextureAtlasSprite getTexture(final ResourceLocation location) {
        return getTexture(location.toString());
    }
    
    public static TextureAtlasSprite getMissingSprite() {
        return getTextureMap().func_174944_f();
    }
}
