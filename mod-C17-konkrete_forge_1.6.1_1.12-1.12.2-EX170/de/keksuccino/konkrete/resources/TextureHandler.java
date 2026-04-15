// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import java.util.HashMap;
import java.io.File;
import de.keksuccino.konkrete.rendering.animation.ExternalGifAnimationRenderer;
import java.util.Map;

public class TextureHandler
{
    private static Map<String, ITextureResourceLocation> textures;
    private static Map<String, ExternalGifAnimationRenderer> gifs;
    
    public static ExternalTextureResourceLocation getResource(final String path) {
        final File f = new File(path);
        if (TextureHandler.textures.containsKey(f.getAbsolutePath())) {
            return TextureHandler.textures.get(f.getAbsolutePath());
        }
        if (f.exists() && f.isFile()) {
            final ExternalTextureResourceLocation r = new ExternalTextureResourceLocation(f.getAbsolutePath());
            r.loadTexture();
            TextureHandler.textures.put(f.getAbsolutePath(), r);
            return r;
        }
        return null;
    }
    
    public static WebTextureResourceLocation getWebResource(final String url) {
        return getWebResource(url, true);
    }
    
    public static WebTextureResourceLocation getWebResource(final String url, final boolean loadTexture) {
        if (!TextureHandler.textures.containsKey(url)) {
            try {
                final WebTextureResourceLocation r = new WebTextureResourceLocation(url);
                if (loadTexture) {
                    r.loadTexture();
                    if (!r.isReady()) {
                        return null;
                    }
                }
                TextureHandler.textures.put(url, r);
                return r;
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return TextureHandler.textures.get(url);
    }
    
    public static ExternalGifAnimationRenderer getGifResource(final String path) {
        final File f = new File(path);
        if (TextureHandler.gifs.containsKey(f.getAbsolutePath())) {
            return TextureHandler.gifs.get(f.getAbsolutePath());
        }
        if (f.exists() && f.isFile() && f.getPath().toLowerCase().replace(" ", "").endsWith(".gif")) {
            final ExternalGifAnimationRenderer r = new ExternalGifAnimationRenderer(f.getPath(), true, 0, 0, 0, 0);
            r.prepareAnimation();
            TextureHandler.gifs.put(f.getAbsolutePath(), r);
            return r;
        }
        return null;
    }
    
    public static void removeResource(final String path) {
        final File f = new File(path);
        if (TextureHandler.textures.containsKey(f.getAbsolutePath())) {
            TextureHandler.textures.remove(f.getAbsolutePath());
        }
    }
    
    static {
        TextureHandler.textures = new HashMap<String, ITextureResourceLocation>();
        TextureHandler.gifs = new HashMap<String, ExternalGifAnimationRenderer>();
    }
}
