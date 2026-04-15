// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.IImageBuffer;
import java.io.File;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.net.URI;

public class URLImageIcon extends ImageIcon
{
    public final URI uri;
    private final String url;
    
    public URLImageIcon(final ResourceLocation tex, final URI _uri) {
        super(tex);
        this.uri = _uri;
        this.url = this.uri.toString();
    }
    
    public URLImageIcon(final URI uri) {
        this(new ResourceLocation(uri.toString()), uri);
    }
    
    @Override
    public URLImageIcon copy() {
        final URLImageIcon icon = new URLImageIcon(this.texture, this.uri);
        icon.minU = this.minU;
        icon.minV = this.minV;
        icon.maxU = this.maxU;
        icon.maxV = this.maxV;
        icon.tileSize = this.tileSize;
        return icon;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void bindTexture() {
        final TextureManager manager = Minecraft.func_71410_x().func_110434_K();
        ITextureObject img = manager.func_110581_b(this.texture);
        if (img == null) {
            if (this.uri.getScheme().equals("http") || this.uri.getScheme().equals("https")) {
                img = (ITextureObject)new ThreadDownloadImageData((File)null, this.url, URLImageIcon.MISSING_IMAGE, (IImageBuffer)null);
            }
            else {
                File file = null;
                if (this.uri.getScheme().equals("file")) {
                    try {
                        file = new File(this.uri.getPath());
                    }
                    catch (final Exception ex) {
                        ex.printStackTrace();
                    }
                }
                if (file == null) {
                    file = new File(this.uri);
                }
                img = (ITextureObject)new ThreadDownloadImageData(file, this.url, URLImageIcon.MISSING_IMAGE, (IImageBuffer)null);
            }
            manager.func_110579_a(this.texture, img);
        }
        GlStateManager.func_179144_i(img.func_110552_b());
    }
    
    @Override
    public String toString() {
        return this.url;
    }
    
    @Override
    public IPixelBuffer createPixelBuffer() {
        try {
            return PixelBuffer.from(DataReader.get(this.uri, Minecraft.func_71410_x().func_110437_J()).image());
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
