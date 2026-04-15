// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import java.awt.image.BufferedImage;
import javax.imageio.stream.ImageInputStream;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import net.minecraft.client.renderer.texture.DynamicTexture;
import javax.imageio.ImageIO;
import java.io.FileInputStream;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.InputStream;

public class ExternalTextureResourceLocation implements ITextureResourceLocation
{
    private InputStream in;
    private String path;
    private ResourceLocation location;
    private boolean loaded;
    private int width;
    private int height;
    
    public ExternalTextureResourceLocation(final String path) {
        this.loaded = false;
        this.width = 0;
        this.height = 0;
        this.path = path;
    }
    
    public ExternalTextureResourceLocation(final InputStream in) {
        this.loaded = false;
        this.width = 0;
        this.height = 0;
        this.in = in;
    }
    
    @Override
    public void loadTexture() {
        if (this.loaded) {
            return;
        }
        try {
            if (Minecraft.func_71410_x().func_110434_K() == null) {
                System.out.println("################################ WARNING ################################");
                System.out.println("Can't load texture '" + this.path + "'! Minecraft TextureManager instance not ready yet!");
                return;
            }
            if (this.in == null) {
                final File f = new File(this.path);
                this.in = new FileInputStream(f);
            }
            final ImageInputStream s = ImageIO.createImageInputStream(this.in);
            final BufferedImage i = ImageIO.read(s);
            this.width = i.getWidth();
            this.height = i.getHeight();
            this.location = Minecraft.func_71410_x().func_110434_K().func_110578_a("externaltexture", (DynamicTexture)new SelfcleaningDynamicTexture(i));
            this.loaded = true;
            i.getGraphics().dispose();
            IOUtils.closeQuietly((Closeable)s);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public ResourceLocation getResourceLocation() {
        return this.location;
    }
    
    public String getPath() {
        return this.path;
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
}
