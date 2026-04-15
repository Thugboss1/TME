// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client;

import com.brandon3055.draconicevolution.DraconicEvolution;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import codechicken.lib.texture.TextureUtils;

@Deprecated
public class DETextureCache implements TextureUtils.IIconRegister
{
    private static HashMap<ResourceLocation, TextureAtlasSprite> textureCache;
    private static ArrayList<ResourceLocation> locations;
    
    public void registerIcons(final TextureMap textureMap) {
        DETextureCache.textureCache.clear();
        for (final ResourceLocation location : DETextureCache.locations) {
            DETextureCache.textureCache.put(location, textureMap.func_174942_a(location));
        }
    }
    
    public static TextureAtlasSprite getDETexture(final String texture) {
        return DETextureCache.textureCache.get(new ResourceLocation(DraconicEvolution.MOD_PREFIX + texture));
    }
    
    static {
        DETextureCache.textureCache = new HashMap<ResourceLocation, TextureAtlasSprite>();
        (DETextureCache.locations = new ArrayList<ResourceLocation>()).add(new ResourceLocation(DraconicEvolution.MOD_PREFIX + "models/pylon_sphere_texture"));
        DETextureCache.locations.add(new ResourceLocation(DraconicEvolution.MOD_PREFIX + "items/tools/obj/arrow_common"));
    }
}
