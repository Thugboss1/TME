// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import java.awt.image.BufferedImage;
import java.awt.Dimension;

public class PlayerItemModel
{
    private Dimension textureSize;
    private boolean usePlayerTexture;
    private PlayerItemRenderer[] modelRenderers;
    private nf textureLocation;
    private BufferedImage textureImage;
    private cdg texture;
    private nf locationMissing;
    public static final int ATTACH_BODY = 0;
    public static final int ATTACH_HEAD = 1;
    public static final int ATTACH_LEFT_ARM = 2;
    public static final int ATTACH_RIGHT_ARM = 3;
    public static final int ATTACH_LEFT_LEG = 4;
    public static final int ATTACH_RIGHT_LEG = 5;
    public static final int ATTACH_CAPE = 6;
    
    public PlayerItemModel(final Dimension textureSize, final boolean usePlayerTexture, final PlayerItemRenderer[] modelRenderers) {
        this.textureSize = null;
        this.usePlayerTexture = false;
        this.modelRenderers = new PlayerItemRenderer[0];
        this.textureLocation = null;
        this.textureImage = null;
        this.texture = null;
        this.locationMissing = new nf("textures/blocks/wool_colored_red.png");
        this.textureSize = textureSize;
        this.usePlayerTexture = usePlayerTexture;
        this.modelRenderers = modelRenderers;
    }
    
    public void render(final bpx modelBiped, final bua player, final float scale, final float partialTicks) {
        final cdr textureManager = Config.getTextureManager();
        if (this.usePlayerTexture) {
            textureManager.a(player.m());
        }
        else if (this.textureLocation != null) {
            if (this.texture == null && this.textureImage != null) {
                this.texture = new cdg(this.textureImage);
                bib.z().N().a(this.textureLocation, (cds)this.texture);
            }
            textureManager.a(this.textureLocation);
        }
        else {
            textureManager.a(this.locationMissing);
        }
        for (int i = 0; i < this.modelRenderers.length; ++i) {
            final PlayerItemRenderer pir = this.modelRenderers[i];
            bus.G();
            if (player.aU()) {
                bus.c(0.0f, 0.2f, 0.0f);
            }
            pir.render(modelBiped, scale);
            bus.H();
        }
    }
    
    public static brs getAttachModel(final bpx modelBiped, final int attachTo) {
        switch (attachTo) {
            case 0: {
                return modelBiped.g;
            }
            case 1: {
                return modelBiped.e;
            }
            case 2: {
                return modelBiped.i;
            }
            case 3: {
                return modelBiped.h;
            }
            case 4: {
                return modelBiped.k;
            }
            case 5: {
                return modelBiped.j;
            }
            default: {
                return null;
            }
        }
    }
    
    public BufferedImage getTextureImage() {
        return this.textureImage;
    }
    
    public void setTextureImage(final BufferedImage textureImage) {
        this.textureImage = textureImage;
    }
    
    public cdg getTexture() {
        return this.texture;
    }
    
    public nf getTextureLocation() {
        return this.textureLocation;
    }
    
    public void setTextureLocation(final nf textureLocation) {
        this.textureLocation = textureLocation;
    }
    
    public boolean isUsePlayerTexture() {
        return this.usePlayerTexture;
    }
}
