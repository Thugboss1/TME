// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.gui;

import javax.imageio.ImageIO;
import java.net.URL;
import java.net.HttpURLConnection;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.io.IOException;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.Minecraft;
import java.awt.image.BufferedImage;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.AbstractTexture;

@SideOnly(Side.CLIENT)
public class RemoteTexture extends AbstractTexture
{
    private static final AtomicInteger COUNTER;
    private final String url;
    private Thread thread;
    private boolean uploaded;
    private BufferedImage image;
    private volatile boolean finished;
    
    public RemoteTexture(final String url) {
        this.uploaded = false;
        this.finished = false;
        this.url = url;
        try {
            this.func_110551_a(Minecraft.func_71410_x().func_110442_L());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void func_110551_a(final IResourceManager manager) throws IOException {
        if (this.thread == null) {
            this.download();
        }
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public BufferedImage getImage() {
        return this.image;
    }
    
    public boolean isFinished() {
        return this.finished;
    }
    
    public int func_110552_b() {
        if (!this.uploaded && this.image != null) {
            TextureUtil.func_110987_a(super.func_110552_b(), this.image);
            this.uploaded = true;
        }
        return super.func_110552_b();
    }
    
    protected void download() {
        (this.thread = new Thread("Texture Downloader #" + RemoteTexture.COUNTER.incrementAndGet()) {
            @Override
            public void run() {
                HttpURLConnection httpurlconnection = null;
                try {
                    httpurlconnection = (HttpURLConnection)new URL(RemoteTexture.this.url).openConnection(Minecraft.func_71410_x().func_110437_J());
                    httpurlconnection.setDoInput(true);
                    httpurlconnection.setDoOutput(false);
                    httpurlconnection.connect();
                    if (httpurlconnection.getResponseCode() / 100 == 2) {
                        RemoteTexture.this.image = ImageIO.read(httpurlconnection.getInputStream());
                    }
                }
                catch (final Exception exception) {}
                finally {
                    if (httpurlconnection != null) {
                        httpurlconnection.disconnect();
                    }
                    RemoteTexture.this.finished = true;
                }
            }
        }).setDaemon(true);
        this.thread.start();
    }
    
    static {
        COUNTER = new AtomicInteger(0);
    }
}
