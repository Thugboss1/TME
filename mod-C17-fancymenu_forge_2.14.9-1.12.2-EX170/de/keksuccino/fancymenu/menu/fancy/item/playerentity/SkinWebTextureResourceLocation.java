// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.playerentity;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.io.InputStream;
import net.minecraft.client.renderer.texture.DynamicTexture;
import de.keksuccino.konkrete.resources.SelfcleaningDynamicTexture;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.konkrete.resources.WebTextureResourceLocation;

public class SkinWebTextureResourceLocation extends WebTextureResourceLocation
{
    protected boolean loaded;
    protected int width;
    protected int height;
    protected ResourceLocation location;
    protected String url;
    
    public SkinWebTextureResourceLocation(final String url) {
        super(url);
        this.loaded = false;
        this.width = 0;
        this.height = 0;
        this.location = null;
        this.url = url;
    }
    
    public void loadTexture() {
        if (!this.loaded) {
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
                BufferedImage i = ImageIO.read(s);
                this.width = i.getWidth();
                this.height = i.getHeight();
                if (this.height < 64) {
                    final BufferedImage skinNew = new BufferedImage(64, 64, 2);
                    copyPixelAreaToNewImage(i, skinNew, 0, 0, 0, 0, 64, 32, false);
                    final int xOffsetLeg = 16;
                    final int yOffsetLeg = 32;
                    cloneSkinPart(skinNew, 4, 16, 4, 4, xOffsetLeg, yOffsetLeg, true);
                    cloneSkinPart(skinNew, 8, 16, 4, 4, xOffsetLeg, yOffsetLeg, true);
                    cloneSkinPart(skinNew, 0, 20, 4, 12, xOffsetLeg + 8, yOffsetLeg, true);
                    cloneSkinPart(skinNew, 4, 20, 4, 12, xOffsetLeg, yOffsetLeg, true);
                    cloneSkinPart(skinNew, 8, 20, 4, 12, xOffsetLeg - 8, yOffsetLeg, true);
                    cloneSkinPart(skinNew, 12, 20, 4, 12, xOffsetLeg, yOffsetLeg, true);
                    final int xOffsetArm = -8;
                    final int yOffsetArm = 32;
                    cloneSkinPart(skinNew, 44, 16, 4, 4, xOffsetArm, yOffsetArm, true);
                    cloneSkinPart(skinNew, 48, 16, 4, 4, xOffsetArm, yOffsetArm, true);
                    cloneSkinPart(skinNew, 40, 20, 4, 12, xOffsetArm + 8, yOffsetArm, true);
                    cloneSkinPart(skinNew, 44, 20, 4, 12, xOffsetArm, yOffsetArm, true);
                    cloneSkinPart(skinNew, 48, 20, 4, 12, xOffsetArm - 8, yOffsetArm, true);
                    cloneSkinPart(skinNew, 52, 20, 4, 12, xOffsetArm, yOffsetArm, true);
                    i = skinNew;
                }
                this.location = Minecraft.func_71410_x().func_110434_K().func_110578_a(this.filterUrl(this.url), (DynamicTexture)new SelfcleaningDynamicTexture(i));
                s.close();
                this.loaded = true;
            }
            catch (final Exception var5) {
                System.out.println("######################### ERROR #########################");
                System.out.println("Can't load texture '" + this.url + "'! Invalid URL!");
                System.out.println("#########################################################");
                this.loaded = false;
                var5.printStackTrace();
            }
        }
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public ResourceLocation getResourceLocation() {
        return this.location;
    }
    
    public String getURL() {
        return this.url;
    }
    
    public boolean isReady() {
        return this.loaded;
    }
    
    protected String filterUrl(final String url) {
        final CharacterFilter c = new CharacterFilter();
        c.addAllowedCharacters(new String[] { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "." });
        return c.filterForAllowedChars(url.toLowerCase());
    }
    
    protected static void copyPixelAreaToNewImage(final BufferedImage in, final BufferedImage out, final int xFrom, final int yFrom, final int xTo, final int yTo, final int width, final int height, final boolean mirrorX) {
        for (int vertOffset = 0, vertical = yTo; vertical < yTo + height; ++vertical, ++vertOffset) {
            int horiOffset = 0;
            if (mirrorX) {
                horiOffset = width - 1;
            }
            int horizontal = xTo;
            while (horizontal < xTo + width) {
                final int pixel = in.getRGB(xFrom + horiOffset, yFrom + vertOffset);
                out.setRGB(horizontal, vertical, pixel);
                ++horizontal;
                if (mirrorX) {
                    --horiOffset;
                }
                else {
                    ++horiOffset;
                }
            }
        }
    }
    
    protected static void cloneSkinPart(final BufferedImage in, final int xStart, final int yStart, final int width, final int height, final int xOffset, final int yOffset, final boolean mirrorX) {
        copyPixelAreaToNewImage(in, in, xStart, yStart, xStart + xOffset, yStart + yOffset, width, height, mirrorX);
    }
}
