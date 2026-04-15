// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import java.awt.image.BufferedImage;

public class TextureDataHolder
{
    public int width;
    public int height;
    public int[] data;
    
    public TextureDataHolder(final int width, final int height) {
        this.width = width;
        this.height = height;
        this.data = new int[width * height];
    }
    
    public TextureDataHolder(final int[] data, final int width) {
        this.data = data;
        this.width = width;
        this.height = data.length / width;
    }
    
    public TextureDataHolder(final BufferedImage img) {
        this(img.getWidth(), img.getHeight());
        img.getRGB(0, 0, this.width, this.height, this.data, 0, this.width);
    }
    
    public TextureDataHolder copyData() {
        final int[] copy = new int[this.data.length];
        System.arraycopy(this.data, 0, copy, 0, this.data.length);
        this.data = copy;
        return this;
    }
}
