// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.texture;

import java.io.IOException;
import java.awt.Graphics2D;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.awt.image.ImageObserver;
import java.awt.Image;
import javax.imageio.ImageIO;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.AbstractTexture;

public class TextureThaumonomiconBG extends AbstractTexture implements ITickableTextureObject
{
    private BufferedImage baseTex;
    public final BufferedImage texture;
    public boolean field_174940_b;
    public boolean clamp;
    private boolean hasChanged;
    private int x;
    
    public TextureThaumonomiconBG() {
        this.texture = new BufferedImage(1024, 1024, 1);
        this.field_174940_b = true;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.baseTex = ImageIO.read(resourceManager.func_110536_a(new ResourceLocation("thaumadditions", "textures/gui/thaumonomicon_back.jpg")).func_110527_b());
        final Graphics2D g = this.texture.createGraphics();
        g.drawImage(this.baseTex, 0, 0, this.texture.getWidth(), this.texture.getHeight(), null);
        g.dispose();
        this.func_147631_c();
        TextureUtil.func_110989_a(this.func_110552_b(), this.baseTex, this.field_174940_b, this.clamp);
    }
    
    public void func_110550_d() {
        if (this.hasChanged) {
            this.hasChanged = false;
            this.func_147631_c();
            TextureUtil.func_110989_a(this.func_110552_b(), this.texture, this.field_174940_b, this.clamp);
        }
    }
    
    private void makeOffset(final int x) {
        final Graphics2D g = this.texture.createGraphics();
        g.drawImage(this.baseTex, x, 0, null);
        g.drawImage(this.baseTex, x - this.baseTex.getWidth(), 0, null);
        g.dispose();
        this.hasChanged = true;
    }
}
