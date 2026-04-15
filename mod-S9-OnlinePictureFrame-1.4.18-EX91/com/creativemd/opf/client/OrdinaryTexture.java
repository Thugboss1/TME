// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.client;

public class OrdinaryTexture extends PictureTexture
{
    private final int textureID;
    
    public OrdinaryTexture(final ProcessedImageData image) {
        super(image.getWidth(), image.getHeight());
        this.textureID = image.uploadFrame(0);
    }
    
    @Override
    public void tick() {
    }
    
    @Override
    public int getTextureID() {
        return this.textureID;
    }
}
