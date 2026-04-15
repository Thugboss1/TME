// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.client;

public abstract class PictureTexture
{
    public final int width;
    public final int height;
    
    public PictureTexture(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
    
    public abstract void tick();
    
    public abstract int getTextureID();
}
