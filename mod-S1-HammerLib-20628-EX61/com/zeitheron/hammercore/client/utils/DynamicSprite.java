// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.GlStateManager;

public class DynamicSprite
{
    public final int glId;
    public boolean isMirrored;
    
    public DynamicSprite() {
        this.glId = GlStateManager.func_179146_y();
        this.isMirrored = false;
    }
    
    public void bind() {
        GlStateManager.func_179144_i(this.glId);
    }
    
    public void upload(final BufferedImage image) {
        GLImageManager.loadTexture(image, this.glId, this.isMirrored);
    }
    
    public void upload(final IPixelGetter image) {
        GLImageManager.loadTexture(image, this.glId, this.isMirrored);
    }
    
    protected void update() {
    }
}
