// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Arrays;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;

public class CompressedImage
{
    private static final byte[] endBuffer;
    private BufferedImage bufImage;
    
    public CompressedImage(final int width, final int height) {
        this.bufImage = new BufferedImage(width, height, 2);
    }
    
    public int getRGB(final int x, final int y) {
        return this.bufImage.getRGB(x, y);
    }
    
    public void setRGB(final int x, final int y, final int rgb) {
        this.bufImage.setRGB(x, y, rgb);
    }
    
    public int getWidth() {
        return this.bufImage.getWidth();
    }
    
    public int getHeight() {
        return this.bufImage.getHeight();
    }
    
    public BufferedImage toBufferedImage() {
        final BufferedImage img = new BufferedImage(this.getWidth(), this.getHeight(), 2);
        img.createGraphics().drawImage(this.bufImage, 0, 0, this.getWidth(), this.getHeight(), null);
        return img;
    }
    
    public static CompressedImage wrap(final BufferedImage img) {
        final CompressedImage i = new CompressedImage(img.getWidth(), img.getHeight());
        for (int x = 0; x < i.getWidth(); ++x) {
            for (int y = 0; y < i.getHeight(); ++y) {
                i.setRGB(x, y, img.getRGB(x, y));
            }
        }
        return i;
    }
    
    public void write(final OutputStream output) throws IOException {
        output.write(137);
        output.write("CIG".getBytes());
        final DataOutputStream data = new DataOutputStream(output);
        final int w = this.bufImage.getWidth();
        final int h = this.bufImage.getHeight();
        data.writeInt(w);
        data.writeInt(h);
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < h; ++y) {
                data.writeInt(this.getRGB(x, y));
            }
        }
        output.write("IEND".getBytes());
        output.write(CompressedImage.endBuffer);
    }
    
    public static CompressedImage read(final InputStream input) throws IOException {
        if (input.read() != 137) {
            throw new IOException("Unexpected beginning char at 0!");
        }
        byte[] b = new byte[3];
        input.read(b);
        if (!new String(b).equals("CIG")) {
            throw new IOException("Unexpected beginning chars at 1-3!");
        }
        final DataInputStream data = new DataInputStream(input);
        final int width = data.readInt();
        final int height = data.readInt();
        final CompressedImage image = new CompressedImage(width, height);
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < height; ++y) {
                image.setRGB(x, y, data.readInt());
            }
        }
        b = new byte[4];
        input.read(b);
        if (!new String(b).equals("IEND")) {
            throw new IOException("Unexpected end!");
        }
        input.read(b);
        if (!Arrays.equals(CompressedImage.endBuffer, b)) {
            throw new IOException("Unexpected end!");
        }
        return image;
    }
    
    static {
        endBuffer = new byte[] { -82, 66, 96, -126 };
    }
}
