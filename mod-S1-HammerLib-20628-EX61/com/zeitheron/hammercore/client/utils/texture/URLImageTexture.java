// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import org.apache.logging.log4j.LogManager;
import java.io.IOException;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.TextureUtil;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import java.io.InputStream;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.renderer.texture.AbstractTexture;

public class URLImageTexture extends AbstractTexture
{
    private static final Logger LOG;
    protected final ResourceLocation textureLocation;
    protected String url;
    
    public URLImageTexture(final ResourceLocation textureResourceLocation, final String url) {
        this.textureLocation = textureResourceLocation;
        this.url = url;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.func_147631_c();
        try (final InputStream input = IOUtils.getInput(this.url).get1()) {
            final BufferedImage bufferedimage = TextureUtil.func_177053_a(input);
            TextureUtil.func_110989_a(this.func_110552_b(), bufferedimage, false, false);
        }
    }
    
    static {
        LOG = LogManager.getLogger();
    }
}
