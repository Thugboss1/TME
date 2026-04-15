// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import org.apache.commons.io.FileUtils;
import com.rwtema.extrautils2.blocks.BlockScreen;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.IOException;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.apache.logging.log4j.LogManager;
import com.rwtema.extrautils2.tile.TileScreen;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.Minecraft;
import java.io.File;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Color;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.IImageBuffer;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.SimpleTexture;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.Logger;
import java.util.regex.Pattern;
import net.minecraft.util.ResourceLocation;

public class ImgurTextureHolder
{
    public static final ResourceLocation loading_texture;
    public static final ResourceLocation noSignal_texture;
    public static final ResourceLocation error_texture;
    private static final Pattern patternControlCode;
    private static final Logger logger;
    private static final AtomicInteger threadDownloadCounter;
    public static ImgurTextureHolder _default;
    private static HashMap<String, ImgurTextureHolder> holder;
    public ResourceLocation resourceLocation;
    public boolean deleteOldTexture;
    public SimpleTexture img;
    public BufferedImage image;
    public int width;
    public int height;
    public float u0;
    public float u1;
    public float v0;
    public float v1;
    
    public ImgurTextureHolder(final ResourceLocation resourceLocation) {
        this.width = 32;
        this.height = 32;
        this.u0 = 0.0f;
        this.u1 = 1.0f;
        this.v0 = 0.0f;
        this.v1 = 1.0f;
        this.resourceLocation = resourceLocation;
    }
    
    public ImgurTextureHolder(String key) {
        this.width = 32;
        this.height = 32;
        this.u0 = 0.0f;
        this.u1 = 1.0f;
        this.v0 = 0.0f;
        this.v1 = 1.0f;
        key = ImgurTextureHolder.patternControlCode.matcher(key).replaceAll("");
        final String url = "https://i.imgur.com/" + key + ".png";
        this.img = new XUDownloadImageData(null, url, ImgurTextureHolder.loading_texture, (IImageBuffer)new IImageBuffer() {
            @Nonnull
            public BufferedImage func_78432_a(@Nonnull final BufferedImage image) {
                if (image == null) {
                    return null;
                }
                final int w = image.getWidth();
                final int h = image.getHeight();
                ImgurTextureHolder.this.width = ImgurTextureHolder.nextPower2(w);
                ImgurTextureHolder.this.height = ImgurTextureHolder.nextPower2(h);
                final BufferedImage newImage = new BufferedImage(ImgurTextureHolder.this.width, ImgurTextureHolder.this.height, 2);
                final Graphics graphics = newImage.getGraphics();
                final int x = (ImgurTextureHolder.this.width - w) / 2;
                final int y = (ImgurTextureHolder.this.height - h) / 2;
                ImgurTextureHolder.this.u0 = x / (float)ImgurTextureHolder.this.width;
                ImgurTextureHolder.this.u1 = (x + (float)w) / ImgurTextureHolder.this.width;
                ImgurTextureHolder.this.v0 = y / (float)ImgurTextureHolder.this.height;
                ImgurTextureHolder.this.v1 = (y + (float)h) / ImgurTextureHolder.this.height;
                graphics.setColor(Color.BLACK);
                graphics.fillRect(0, 0, ImgurTextureHolder.this.width, ImgurTextureHolder.this.height);
                graphics.drawImage(image, x, y, null);
                graphics.dispose();
                return ImgurTextureHolder.this.image = newImage;
            }
            
            public void func_152634_a() {
            }
        });
        this.resourceLocation = new ResourceLocation("extrautils2", "texures/imgur/" + key);
        Minecraft.func_71410_x().field_71446_o.func_110579_a(this.resourceLocation, (ITextureObject)this.img);
    }
    
    public static ImgurTextureHolder getTex(final String tex) {
        if (tex.length() == 0) {
            return ImgurTextureHolder._default;
        }
        ImgurTextureHolder imgurTextureHolder = ImgurTextureHolder.holder.get(tex);
        if (imgurTextureHolder != null) {
            return imgurTextureHolder;
        }
        imgurTextureHolder = new ImgurTextureHolder(tex);
        ImgurTextureHolder.holder.put(tex, imgurTextureHolder);
        return imgurTextureHolder;
    }
    
    public static int nextPower2(int v) {
        v = (--v | v >> 1);
        v |= v >> 2;
        v |= v >> 4;
        v |= v >> 8;
        v |= v >> 16;
        return ++v;
    }
    
    public ResourceLocation getResourceLocationForBinding() {
        if (this.deleteOldTexture) {
            this.img.func_147631_c();
            this.deleteOldTexture = false;
        }
        return this.resourceLocation;
    }
    
    static {
        loading_texture = new ResourceLocation("extrautils2", "textures/screen_loading.png");
        noSignal_texture = new ResourceLocation("extrautils2", "textures/screen_no_signal.png");
        error_texture = new ResourceLocation("extrautils2", "textures/screen_error.png");
        patternControlCode = TileScreen.illegalPatternControlCode;
        logger = LogManager.getLogger();
        threadDownloadCounter = new AtomicInteger(0);
        ImgurTextureHolder._default = new ImgurTextureHolder(ImgurTextureHolder.loading_texture);
        ImgurTextureHolder.holder = new HashMap<String, ImgurTextureHolder>();
    }
    
    public class XUDownloadImageData extends SimpleTexture
    {
        private final File cacheFile;
        private final String imageUrl;
        private final IImageBuffer imageBuffer;
        private BufferedImage bufferedImage;
        private Thread imageThread;
        private boolean textureUploaded;
        
        public XUDownloadImageData(final File cacheFileIn, final String imageUrlIn, final ResourceLocation textureResourceLocation, final IImageBuffer imageBufferIn) {
            super(textureResourceLocation);
            this.cacheFile = cacheFileIn;
            this.imageUrl = imageUrlIn;
            this.imageBuffer = imageBufferIn;
        }
        
        private void checkTextureUploaded() {
            if (!this.textureUploaded && this.bufferedImage != null) {
                if (this.field_110568_b != null) {
                    this.func_147631_c();
                }
                TextureUtil.func_110987_a(super.func_110552_b(), this.bufferedImage);
                this.textureUploaded = true;
            }
        }
        
        public int func_110552_b() {
            this.checkTextureUploaded();
            return super.func_110552_b();
        }
        
        public void setBufferedImage(final BufferedImage bufferedImageIn) {
            this.bufferedImage = bufferedImageIn;
            if (this.imageBuffer != null) {
                this.imageBuffer.func_152634_a();
            }
        }
        
        public void func_110551_a(final IResourceManager resourceManager) throws IOException {
            if (this.bufferedImage == null && this.field_110568_b != null) {
                super.func_110551_a(resourceManager);
            }
            if (this.imageThread == null) {
                if (this.cacheFile != null && this.cacheFile.isFile()) {
                    ImgurTextureHolder.logger.debug("Loading http texture from local cache ({})", (Object)this.cacheFile);
                    try {
                        this.bufferedImage = ImageIO.read(this.cacheFile);
                        if (this.imageBuffer != null) {
                            this.setBufferedImage(this.imageBuffer.func_78432_a(this.bufferedImage));
                        }
                    }
                    catch (final IOException ioexception) {
                        ImgurTextureHolder.logger.error("Couldn't load texture " + this.cacheFile, (Throwable)ioexception);
                        this.loadTextureFromServer();
                    }
                }
                else {
                    this.loadTextureFromServer();
                }
            }
        }
        
        protected void loadTextureFromServer() {
            (this.imageThread = new Thread("XU Texture Downloader #" + ImgurTextureHolder.threadDownloadCounter.incrementAndGet()) {
                @Override
                public void run() {
                    HttpURLConnection httpurlconnection = null;
                    ImgurTextureHolder.logger.debug("Downloading http texture from {} to {}", (Object)XUDownloadImageData.this.imageUrl, (Object)XUDownloadImageData.this.cacheFile);
                    try {
                        httpurlconnection = (HttpURLConnection)new URL(XUDownloadImageData.this.imageUrl).openConnection(Minecraft.func_71410_x().func_110437_J());
                        httpurlconnection.setDoInput(true);
                        httpurlconnection.setDoOutput(false);
                        httpurlconnection.connect();
                        if (httpurlconnection.getResponseCode() / 100 == 2) {
                            final int contentLength = httpurlconnection.getContentLength();
                            if (BlockScreen.maxSize > 0 && contentLength > BlockScreen.maxSize) {
                                ImgurTextureHolder.logger.debug(contentLength + " is larger than " + BlockScreen.maxSize);
                                ImgurTextureHolder.this.resourceLocation = ImgurTextureHolder.error_texture;
                                ImgurTextureHolder.this.deleteOldTexture = true;
                            }
                            else {
                                BufferedImage bufferedimage;
                                if (XUDownloadImageData.this.cacheFile != null) {
                                    FileUtils.copyInputStreamToFile(httpurlconnection.getInputStream(), XUDownloadImageData.this.cacheFile);
                                    bufferedimage = ImageIO.read(XUDownloadImageData.this.cacheFile);
                                }
                                else {
                                    bufferedimage = TextureUtil.func_177053_a(httpurlconnection.getInputStream());
                                }
                                if (XUDownloadImageData.this.imageBuffer != null) {
                                    bufferedimage = XUDownloadImageData.this.imageBuffer.func_78432_a(bufferedimage);
                                }
                                XUDownloadImageData.this.setBufferedImage(bufferedimage);
                            }
                        }
                        else {
                            ImgurTextureHolder.this.resourceLocation = ImgurTextureHolder.noSignal_texture;
                            ImgurTextureHolder.this.deleteOldTexture = true;
                        }
                    }
                    catch (final Exception exception) {
                        ImgurTextureHolder.logger.error("Couldn't download http texture", (Throwable)exception);
                        ImgurTextureHolder.this.resourceLocation = ImgurTextureHolder.error_texture;
                        ImgurTextureHolder.this.deleteOldTexture = true;
                    }
                    finally {
                        if (httpurlconnection != null) {
                            httpurlconnection.disconnect();
                        }
                    }
                }
            }).setDaemon(true);
            this.imageThread.start();
        }
    }
}
