// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.util;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;

public class GLDownloader
{
    public static BufferedImage toBufferedImage(final ByteBuffer buffer, final int width, final int height, final int channels) {
        final BufferedImage image = new BufferedImage(width, height, 2);
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < height; ++y) {
                final int i = (x + y * width) * channels;
                final int r = buffer.get(i) & 0xFF;
                final int g = buffer.get(i + 1) & 0xFF;
                final int b = buffer.get(i + 2) & 0xFF;
                int a = 255;
                if (channels == 4) {
                    a = (buffer.get(i + 3) & 0xFF);
                }
                image.setRGB(x, y, a << 24 | r << 16 | g << 8 | b);
            }
        }
        return image;
    }
    
    public static void toGL4(final ByteBuffer buffer, final int glTex, final int width, final int height) {
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, buffer);
    }
    
    public static void toGL3(final ByteBuffer buffer, final int glTex, final int width, final int height) {
        GL11.glTexImage2D(3553, 0, 6407, width, height, 0, 6407, 5121, buffer);
    }
    
    public static ByteBuffer toByteBuffer(final int glTex) {
        final int format = getFormat(glTex);
        final int width = getWidth(glTex);
        final int height = getHeight(glTex);
        final int channels = getChannels(format);
        final ByteBuffer buffer = BufferUtils.createByteBuffer(width * height * channels);
        GL11.glGetTexImage(3553, 0, format, 5121, buffer);
        return buffer;
    }
    
    public static int getChannels(final int format) {
        int channels = 4;
        if (format == 6407) {
            channels = 3;
        }
        return channels;
    }
    
    public static int getFormat(final int glTex) {
        return GL11.glGetTexLevelParameteri(3553, 0, 4099);
    }
    
    public static int getHeight(final int glTex) {
        return GL11.glGetTexLevelParameteri(3553, 0, 4097);
    }
    
    public static int getWidth(final int glTex) {
        return GL11.glGetTexLevelParameteri(3553, 0, 4096);
    }
}
