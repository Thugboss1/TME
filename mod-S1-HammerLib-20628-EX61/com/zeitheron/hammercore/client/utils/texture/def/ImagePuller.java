// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.def;

import java.util.HashMap;
import com.zeitheron.hammercore.lib.zlib.utils.Threading;
import com.zeitheron.hammercore.client.utils.texture.TexLocUploader;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import com.zeitheron.hammercore.HammerCore;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import java.awt.image.BufferedImage;

public class ImagePuller
{
    private static BufferedImage nosignal;
    public static ResourceLocation nosignal_gl;
    public static final Map<String, Thread> DWN;
    public static final Map<String, ResourceLocation> GL_IMAGES;
    
    @Nullable
    public static BufferedImage noSignalBI() {
        if (ImagePuller.nosignal == null) {
            try {
                ImagePuller.nosignal = ImageIO.read(HammerCore.class.getResourceAsStream("/assets/hammercore/textures/nosignal.png"));
            }
            catch (final Throwable t) {}
        }
        return ImagePuller.nosignal;
    }
    
    public static ResourceLocation getImageGL(final String url, final IImagePreprocessor... proc) {
        if (url == null || url.isEmpty() || !url.toLowerCase().startsWith("http")) {
            return ImagePuller.nosignal_gl;
        }
        if (ImagePuller.DWN.get(url) != null) {
            return ImagePuller.nosignal_gl;
        }
        if (ImagePuller.GL_IMAGES.get(url) == null) {
            download(url, proc);
        }
        return ImagePuller.GL_IMAGES.getOrDefault(url, ImagePuller.nosignal_gl);
    }
    
    public static boolean bind(final String url, final IImagePreprocessor... proc) {
        final ResourceLocation gl = getImageGL(url, proc);
        if (gl != null) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(gl);
        }
        return gl != null;
    }
    
    private static void download(final String url, final IImagePreprocessor... proc) {
        final ResourceLocation rl = getLocationForURL(url);
        HammerCore.LOG.info("Start download " + rl);
        ImagePuller.DWN.put(url, Threading.createAndStart(() -> {
            BufferedImage img = IOUtils.downloadPicture(url);
            if (img == null) {
                img = noSignalBI();
            }
            else {
                int i = 0;
                for (int length = proc.length; i < length; ++i) {
                    final IImagePreprocessor p = proc[i];
                    img = p.process(img);
                }
            }
            final BufferedImage icon = img;
            Minecraft.func_71410_x().func_152344_a(() -> {
                TexLocUploader.upload(rl, icon);
                ImagePuller.GL_IMAGES.put(url, rl);
                return;
            });
            ImagePuller.DWN.remove(url);
        }));
    }
    
    public static ResourceLocation getLocationForURL(final String url) {
        return new ResourceLocation("hammercore", url.substring(url.indexOf("://") + 3));
    }
    
    static {
        ImagePuller.nosignal = null;
        ImagePuller.nosignal_gl = new ResourceLocation("hammercore", "textures/nosignal.png");
        DWN = new HashMap<String, Thread>();
        GL_IMAGES = new HashMap<String, ResourceLocation>();
    }
}
