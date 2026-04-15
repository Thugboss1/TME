// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import java.awt.image.BufferedImage;

public class CapeImageBuffer extends buz
{
    private bua player;
    private nf resourceLocation;
    private boolean elytraOfCape;
    
    public CapeImageBuffer(final bua player, final nf resourceLocation) {
        this.player = player;
        this.resourceLocation = resourceLocation;
    }
    
    public BufferedImage a(final BufferedImage imageRaw) {
        final BufferedImage image = CapeUtils.parseCape(imageRaw);
        this.elytraOfCape = CapeUtils.isElytraCape(imageRaw, image);
        return image;
    }
    
    public void a() {
        if (this.player != null) {
            this.player.setLocationOfCape(this.resourceLocation);
            this.player.setElytraOfCape(this.elytraOfCape);
        }
        this.cleanup();
    }
    
    public void cleanup() {
        this.player = null;
    }
    
    public boolean isElytraOfCape() {
        return this.elytraOfCape;
    }
}
