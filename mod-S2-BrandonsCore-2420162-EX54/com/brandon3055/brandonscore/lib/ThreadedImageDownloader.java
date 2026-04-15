// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import java.util.Locale;
import java.net.HttpURLConnection;
import org.apache.commons.io.FileUtils;
import com.brandon3055.brandonscore.handlers.FileHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.io.IOException;
import javax.imageio.ImageIO;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.client.resources.IResourceManager;
import java.awt.image.BufferedImage;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.IImageBuffer;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.SimpleTexture;

public class ThreadedImageDownloader extends SimpleTexture
{
    private static final ResourceLocation RESOURCE_BROKEN_DOWNLOAD;
    private static final AtomicInteger TEXTURE_DOWNLOADER_THREAD_ID;
    private final File cacheFile;
    private final String resourceUrl;
    @Nullable
    private final IImageBuffer imageBuffer;
    @Nullable
    private Thread downloadThread;
    @Nullable
    private BufferedImage bufferedImage;
    private boolean textureUploadedToGPU;
    private volatile boolean downloadFailed;
    private DLResourceLocation dlLocation;
    
    public ThreadedImageDownloader(final File cacheFile, final String imageUrl, final ResourceLocation textureLocation, @Nullable final IImageBuffer imageBuffer) {
        super(textureLocation);
        this.downloadFailed = false;
        this.dlLocation = null;
        this.cacheFile = cacheFile;
        this.resourceUrl = imageUrl;
        this.imageBuffer = imageBuffer;
    }
    
    public void setDlLocation(final DLResourceLocation dlLocation) {
        this.dlLocation = dlLocation;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        if (this.bufferedImage == null && this.field_110568_b != null) {
            if (this.dlLocation != null && this.field_110568_b instanceof DLResourceLocation && ((DLResourceLocation)this.field_110568_b).sizeSet) {
                this.dlLocation.sizeSet = ((DLResourceLocation)this.field_110568_b).sizeSet;
                this.dlLocation.width = ((DLResourceLocation)this.field_110568_b).width;
                this.dlLocation.height = ((DLResourceLocation)this.field_110568_b).height;
                this.dlLocation.dlFailed = false;
                this.dlLocation.dlFinished = false;
            }
            super.func_110551_a(resourceManager);
        }
        if (this.downloadThread == null) {
            if (this.cacheFile != null && this.cacheFile.isFile()) {
                LogHelperBC.debug("Loading texture from local cache (%s)", this.cacheFile);
                try {
                    this.bufferedImage = ImageIO.read(this.cacheFile);
                    if (this.imageBuffer != null) {
                        this.setBufferedImage(this.imageBuffer.func_78432_a(this.bufferedImage));
                    }
                    if (this.dlLocation != null) {
                        this.dlLocation.width = this.bufferedImage.getWidth();
                        this.dlLocation.height = this.bufferedImage.getHeight();
                        this.dlLocation.sizeSet = true;
                        this.dlLocation.dlFailed = false;
                        this.dlLocation.dlFinished = true;
                    }
                }
                catch (final IOException ioexception) {
                    LogHelperBC.error("Couldn't load texture %s %s", this.cacheFile, ioexception);
                    this.downloadTextureFromURL();
                }
            }
            else {
                this.downloadTextureFromURL();
            }
        }
        else if (this.downloadFailed) {
            this.loadBrokenTexture(resourceManager);
        }
    }
    
    private void loadBrokenTexture(final IResourceManager resourceManager) {
        this.func_147631_c();
        IResource iresource = null;
        try {
            iresource = resourceManager.func_110536_a(ThreadedImageDownloader.RESOURCE_BROKEN_DOWNLOAD);
            final BufferedImage bufferedimage = TextureUtil.func_177053_a(iresource.func_110527_b());
            boolean flag = false;
            boolean flag2 = false;
            if (iresource.func_110528_c()) {
                try {
                    final TextureMetadataSection texturemetadatasection = (TextureMetadataSection)iresource.func_110526_a("texture");
                    if (texturemetadatasection != null) {
                        flag = texturemetadatasection.func_110479_a();
                        flag2 = texturemetadatasection.func_110480_b();
                    }
                }
                catch (final RuntimeException runtimeexception) {
                    LogHelperBC.warn("Failed reading metadata of: %s %a", ThreadedImageDownloader.RESOURCE_BROKEN_DOWNLOAD, runtimeexception);
                }
            }
            TextureUtil.func_110989_a(this.func_110552_b(), bufferedimage, flag, flag2);
            LogHelperBC.warn((Object)("Unable to load resource from URL: " + this.resourceUrl));
            if (this.dlLocation != null) {
                this.dlLocation.width = bufferedimage.getWidth();
                this.dlLocation.height = bufferedimage.getHeight();
                this.dlLocation.sizeSet = true;
            }
        }
        catch (final Exception e) {
            LogHelperBC.error((Object)"Failed to load broken texture");
            e.printStackTrace();
        }
        finally {
            IOUtils.closeQuietly((Closeable)iresource);
        }
    }
    
    private void checkTextureUploadedToGPU() {
        if (!this.textureUploadedToGPU && this.bufferedImage != null) {
            if (this.field_110568_b != null) {
                this.func_147631_c();
            }
            TextureUtil.func_110987_a(super.func_110552_b(), this.bufferedImage);
            this.textureUploadedToGPU = true;
        }
        if (this.downloadFailed) {
            this.downloadFailed = false;
            this.loadBrokenTexture(Minecraft.func_71410_x().func_110442_L());
            if (this.dlLocation != null) {
                final DLResourceLocation dlLocation = this.dlLocation;
                final DLResourceLocation dlLocation2 = this.dlLocation;
                final boolean b = true;
                dlLocation2.dlFinished = b;
                dlLocation.dlFailed = b;
            }
        }
    }
    
    public int func_110552_b() {
        this.checkTextureUploadedToGPU();
        return super.func_110552_b();
    }
    
    public void setBufferedImage(final BufferedImage bufferedImageIn) {
        this.bufferedImage = bufferedImageIn;
        if (this.imageBuffer != null) {
            this.imageBuffer.func_152634_a();
        }
    }
    
    protected void downloadTextureFromURL() {
        (this.downloadThread = new Thread("Texture Downloader #" + ThreadedImageDownloader.TEXTURE_DOWNLOADER_THREAD_ID.incrementAndGet()) {
            @Override
            public void run() {
                HttpURLConnection connection = null;
                LogHelperBC.debug("Downloading http texture from %s to %s", ThreadedImageDownloader.this.resourceUrl, ThreadedImageDownloader.this.cacheFile);
                try {
                    connection = FileHandler.openConnection(ThreadedImageDownloader.this.resourceUrl, Minecraft.func_71410_x().func_110437_J());
                    final int response = connection.getResponseCode();
                    if (response / 100 == 2) {
                        BufferedImage bufferedimage;
                        if (ThreadedImageDownloader.this.cacheFile != null) {
                            FileUtils.copyInputStreamToFile(connection.getInputStream(), ThreadedImageDownloader.this.cacheFile);
                            bufferedimage = ImageIO.read(ThreadedImageDownloader.this.cacheFile);
                        }
                        else {
                            bufferedimage = TextureUtil.func_177053_a(connection.getInputStream());
                        }
                        if (ThreadedImageDownloader.this.imageBuffer != null) {
                            bufferedimage = ThreadedImageDownloader.this.imageBuffer.func_78432_a(bufferedimage);
                        }
                        if (ThreadedImageDownloader.this.dlLocation != null) {
                            ThreadedImageDownloader.this.dlLocation.width = bufferedimage.getWidth();
                            ThreadedImageDownloader.this.dlLocation.height = bufferedimage.getHeight();
                            ThreadedImageDownloader.this.dlLocation.sizeSet = true;
                            ThreadedImageDownloader.this.dlLocation.dlFailed = false;
                            ThreadedImageDownloader.this.dlLocation.dlFinished = true;
                        }
                        ThreadedImageDownloader.this.setBufferedImage(bufferedimage);
                        return;
                    }
                    LogHelperBC.error((Object)("Could not download resource. Server returned response code " + connection.getResponseCode()));
                    ThreadedImageDownloader.this.downloadFailed = true;
                    if (ThreadedImageDownloader.this.dlLocation != null) {
                        final DLResourceLocation access$300 = ThreadedImageDownloader.this.dlLocation;
                        final DLResourceLocation access$301 = ThreadedImageDownloader.this.dlLocation;
                        final boolean b = true;
                        access$301.dlFinished = b;
                        access$300.dlFailed = b;
                    }
                }
                catch (final Exception exception) {
                    LogHelperBC.error((Object)("Couldn't download http texture " + exception));
                    ThreadedImageDownloader.this.downloadFailed = true;
                    if (ThreadedImageDownloader.this.dlLocation != null) {
                        final DLResourceLocation access$302 = ThreadedImageDownloader.this.dlLocation;
                        final DLResourceLocation access$303 = ThreadedImageDownloader.this.dlLocation;
                        final boolean b2 = true;
                        access$303.dlFinished = b2;
                        access$302.dlFailed = b2;
                    }
                }
                finally {
                    if (connection != null) {
                        connection.disconnect();
                    }
                }
            }
        }).setDaemon(true);
        this.downloadThread.start();
    }
    
    static {
        RESOURCE_BROKEN_DOWNLOAD = new ResourceLocation("brandonscore".toLowerCase(Locale.ENGLISH) + ":textures/loading_texture_failed.png");
        TEXTURE_DOWNLOADER_THREAD_ID = new AtomicInteger(0);
    }
}
