// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import org.apache.logging.log4j.LogManager;
import java.io.IOException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import java.awt.image.BufferedImage;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.AbstractTexture;

@SideOnly(Side.CLIENT)
public class BufferedTexture extends AbstractTexture
{
    private static final Logger LOG;
    protected final BufferedImage texture;
    protected final boolean field_174940_b;
    protected final boolean clamp;
    
    public BufferedTexture(final BufferedImage img, final boolean blur, final boolean clamp) {
        this.texture = img;
        this.field_174940_b = blur;
        this.clamp = clamp;
    }
    
    public BufferedTexture(final BufferedImage img) {
        this.texture = img;
        this.field_174940_b = false;
        this.clamp = false;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.func_147631_c();
        TextureUtil.func_110989_a(this.func_110552_b(), this.texture, this.field_174940_b, this.clamp);
    }
    
    static {
        LOG = LogManager.getLogger();
    }
}
