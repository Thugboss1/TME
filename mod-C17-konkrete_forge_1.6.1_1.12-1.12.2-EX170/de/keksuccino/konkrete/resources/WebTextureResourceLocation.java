// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.client.renderer.texture.DynamicTexture;
import javax.imageio.ImageIO;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class WebTextureResourceLocation implements ITextureResourceLocation
{
    private String url;
    private ResourceLocation location;
    private boolean loaded;
    private int width;
    private int height;
    
    public WebTextureResourceLocation(final String url) {
        this.loaded = false;
        this.width = 0;
        this.height = 0;
        this.url = url;
    }
    
    @Override
    public void loadTexture() {
        if (this.loaded) {
            return;
        }
        try {
            if (Minecraft.func_71410_x().func_110434_K() == null) {
                System.out.println("################################ WARNING ################################");
                System.out.println("Can't load texture '" + this.url + "'! Minecraft TextureManager instance not ready yet!");
                return;
            }
            final URL u = new URL(this.url);
            final HttpURLConnection httpcon = (HttpURLConnection)u.openConnection();
            httpcon.addRequestProperty("User-Agent", "Mozilla/4.0");
            final InputStream s = httpcon.getInputStream();
            if (s == null) {
                return;
            }
            final BufferedImage i = ImageIO.read(s);
            this.width = i.getWidth();
            this.height = i.getHeight();
            this.location = Minecraft.func_71410_x().func_110434_K().func_110578_a(this.filterUrl(this.url), (DynamicTexture)new SelfcleaningDynamicTexture(i));
            s.close();
            this.loaded = true;
        }
        catch (final Exception e) {
            System.out.println("######################### ERROR #########################");
            System.out.println("Can't load texture '" + this.url + "'! Invalid URL!");
            System.out.println("#########################################################");
            this.loaded = false;
            e.printStackTrace();
        }
    }
    
    @Override
    public ResourceLocation getResourceLocation() {
        return this.location;
    }
    
    public String getURL() {
        return this.url;
    }
    
    @Override
    public boolean isReady() {
        return this.loaded;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    private String filterUrl(final String url) {
        final CharacterFilter c = new CharacterFilter();
        c.addAllowedCharacters("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ".");
        return c.filterForAllowedChars(url.toLowerCase());
    }
}
