// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.client;

import java.util.Arrays;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import java.io.InputStream;
import java.awt.image.BufferedImage;

public class PixelBuffer implements IPixelBuffer
{
    private final int width;
    private final int height;
    private final int[] pixels;
    
    public static PixelBuffer from(final BufferedImage img) {
        final PixelBuffer buffer = new PixelBuffer(img.getWidth(), img.getHeight());
        buffer.setPixels(img.getRGB(0, 0, buffer.getWidth(), buffer.getHeight(), buffer.getPixels(), 0, buffer.getWidth()));
        return buffer;
    }
    
    public static PixelBuffer from(final InputStream stream) throws Exception {
        return from(ImageIO.read(stream));
    }
    
    public PixelBuffer(final int w, final int h) {
        this.width = w;
        this.height = h;
        this.pixels = new int[w * h];
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public int[] getPixels() {
        return this.pixels;
    }
    
    @Override
    public void setPixels(final int[] p) {
        if (p.length == this.pixels.length) {
            System.arraycopy(p, 0, this.pixels, 0, this.pixels.length);
        }
    }
    
    @Override
    public void setRGB(final int x, final int y, final int col) {
        this.pixels[x + y * this.width] = col;
    }
    
    @Override
    public int getRGB(final int x, final int y) {
        return this.pixels[x + y * this.width];
    }
    
    @Override
    public int[] getRGB(final int startX, final int startY, int w, int h, @Nullable int[] p) {
        if (p == null || p.length != w * h) {
            p = new int[w * h];
        }
        int off = -1;
        w += startX;
        h += startY;
        for (int y = startY; y < h; ++y) {
            for (int x = startX; x < w; ++x) {
                p[++off] = this.getRGB(x, y);
            }
        }
        return p;
    }
    
    public BufferedImage toImage(final int type) {
        final BufferedImage image = new BufferedImage(this.width, this.height, type);
        image.setRGB(0, 0, this.width, this.height, this.pixels, 0, this.width);
        return image;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == null) {
            return false;
        }
        if (o == this) {
            return true;
        }
        if (o instanceof PixelBuffer) {
            final PixelBuffer b = (PixelBuffer)o;
            if (this.width == b.width && this.height == b.height) {
                for (int i = 0; i < this.pixels.length; ++i) {
                    if (this.pixels[i] != b.pixels[i]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getPixels());
    }
    
    @Override
    public PixelBuffer copy() {
        final PixelBuffer b = new PixelBuffer(this.width, this.height);
        System.arraycopy(this.pixels, 0, b.pixels, 0, this.pixels.length);
        return b;
    }
    
    @Override
    public PixelBuffer getSubimage(final int x, final int y, final int w, final int h) {
        final PixelBuffer b = new PixelBuffer(w, h);
        this.getRGB(x, y, w, h, b.pixels);
        return b;
    }
}
