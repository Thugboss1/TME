// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import codechicken.lib.texture.TextureSpecial;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import codechicken.lib.texture.TextureDataHolder;
import net.minecraft.util.ResourceLocation;

public class TextureOverlay
{
    public static final String PATH_BASE = "thermaldynamics:textures/blocks/duct/base/";
    public static final String PATH_CONNECTION = "thermaldynamics:textures/blocks/duct/connection/";
    public static final String PATH_FRAME = "thermaldynamics:textures/blocks/duct/base/";
    
    public static ResourceLocation toLoc(final String path, final String name) {
        return new ResourceLocation(path + name + ".png");
    }
    
    public static TextureDataHolder incSize(final TextureDataHolder tex, final int newWidth) {
        final int n = newWidth / tex.width;
        final TextureDataHolder newTex = new TextureDataHolder(newWidth, tex.height * n);
        for (int i = 0; i < newTex.data.length; ++i) {
            newTex.data[i] = -1737058186;
        }
        for (int x = 0; x < tex.width; ++x) {
            for (int y = 0; y < tex.height; ++y) {
                final int col = tex.data[x + y * tex.width];
                for (int dx = 0; dx < n; ++dx) {
                    for (int dy = 0; dy < n; ++dy) {
                        newTex.data[x * n + dx + (y * n + dy) * newTex.width] = col;
                    }
                }
            }
        }
        return newTex;
    }
    
    public static TextureAtlasSprite generateBaseTexture(final TextureMap map, final String base, final String... textures) {
        TextureDataHolder image = TextureUtils.loadTexture(toLoc("thermaldynamics:textures/blocks/duct/base/", base));
        final StringBuilder builder = new StringBuilder("thermaldynamics:duct_").append(base);
        for (final String texture : textures) {
            if (texture != null) {
                builder.append('_').append(texture);
            }
        }
        final String name = builder.toString();
        final TextureAtlasSprite entry = map.getTextureExtry(name);
        if (entry != null) {
            return entry;
        }
        for (final String texture2 : textures) {
            if (texture2 != null) {
                TextureDataHolder newimage = TextureUtils.loadTexture(toLoc("thermaldynamics:textures/blocks/duct/base/", texture2));
                if (image.width != newimage.width) {
                    if (image.width < newimage.width) {
                        image = incSize(image, newimage.width);
                    }
                    else {
                        newimage = incSize(newimage, image.width);
                    }
                }
                if ("trans".equals(texture2)) {
                    for (int j = 0; j < newimage.data.length; ++j) {
                        if ((newimage.data[j] >> 24 & 0xFF) != 0x0) {
                            image.data[j] = 0;
                        }
                    }
                }
                else {
                    for (int j = 0; j < newimage.data.length; ++j) {
                        final int colour = newimage.data[j];
                        if ((colour >> 24 & 0xFF) != 0x0) {
                            image.data[j] = colour;
                        }
                    }
                }
            }
        }
        final TextureSpecial texture3 = TextureUtils.getTextureSpecial(map, name);
        texture3.addTexture(image);
        return (TextureAtlasSprite)texture3;
    }
    
    public static TextureAtlasSprite generateConnectionTexture(final TextureMap map, final String connection) {
        final TextureDataHolder image = TextureUtils.loadTexture(toLoc("thermaldynamics:textures/blocks/duct/connection/", connection));
        final String name = "thermaldynamics:conn_" + connection;
        final TextureAtlasSprite entry = map.getTextureExtry(name);
        if (entry != null) {
            return entry;
        }
        final TextureSpecial texture = TextureUtils.getTextureSpecial(map, name);
        texture.addTexture(image);
        return (TextureAtlasSprite)texture;
    }
    
    public static TextureAtlasSprite generateFrameTexture(final TextureMap map, final String frame) {
        final TextureDataHolder image = TextureUtils.loadTexture(toLoc("thermaldynamics:textures/blocks/duct/base/", frame + "_trans"));
        final String name = "thermaldynamics:frame_" + frame;
        final TextureAtlasSprite entry = map.getTextureExtry(name);
        if (entry != null) {
            return entry;
        }
        final TextureSpecial texture = TextureUtils.getTextureSpecial(map, name);
        texture.addTexture(image);
        return (TextureAtlasSprite)texture;
    }
    
    public static TextureAtlasSprite generateFrameBandTexture(final TextureMap register, final String frame) {
        final TextureDataHolder image = TextureUtils.loadTexture(toLoc("thermaldynamics:textures/blocks/duct/base/", frame + "_band"));
        final String name = "thermaldynamics:band_" + frame;
        final TextureAtlasSprite entry = register.getTextureExtry(name);
        if (entry != null) {
            return entry;
        }
        final TextureSpecial texture = TextureUtils.getTextureSpecial(register, name);
        texture.addTexture(image);
        return (TextureAtlasSprite)texture;
    }
}
