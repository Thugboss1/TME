// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.client;

import org.lwjgl.BufferUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.annotation.Nullable;

public interface IPixelBuffer
{
    int getWidth();
    
    int getHeight();
    
    int[] getPixels();
    
    void setPixels(final int[] p0);
    
    void setRGB(final int p0, final int p1, final int p2);
    
    int getRGB(final int p0, final int p1);
    
    default void setRGB(final int startX, final int startY, final int w, final int h, final int[] rgbArray) {
        if (startX == 0 && startY == 0 && w == this.getWidth() && h == this.getHeight()) {
            this.setPixels(rgbArray);
            return;
        }
        int off = -1;
        for (int y = startY; y < startY + h; ++y) {
            for (int x = startX; x < startX + w; ++x) {
                this.setRGB(x, y, rgbArray[++off]);
            }
        }
    }
    
    default void setRGB(final int startX, final int startY, final IPixelBuffer buffer) {
        this.setRGB(startX, startY, buffer.getWidth(), buffer.getHeight(), buffer.getPixels());
    }
    
    int[] getRGB(final int p0, final int p1, final int p2, final int p3, @Nullable final int[] p4);
    
    default void fill(final int col) {
        final int[] pixels = this.getPixels();
        Arrays.fill(pixels, col);
        this.setPixels(pixels);
    }
    
    default void fill(final int startX, final int startY, final int w, final int h, final int col) {
        for (int y = startY; y < startY + h; ++y) {
            for (int x = startX; x < startX + w; ++x) {
                this.setRGB(x, y, col);
            }
        }
    }
    
    IPixelBuffer copy();
    
    IPixelBuffer getSubimage(final int p0, final int p1, final int p2, final int p3);
    
    default ByteBuffer toByteBuffer(final boolean alpha) {
        final int[] pixels = this.getPixels();
        final ByteBuffer bb = BufferUtils.createByteBuffer(pixels.length * 4);
        final byte alpha2 = -1;
        for (final int c : pixels) {
            bb.put((byte)(c >> 16));
            bb.put((byte)(c >> 8));
            bb.put((byte)c);
            bb.put(alpha ? ((byte)(c >> 24)) : alpha2);
        }
        bb.flip();
        return bb;
    }
}
