// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.render;

import org.lwjgl.opengl.GL11;

public class CloudRenderer
{
    private bib mc;
    private boolean updated;
    private boolean renderFancy;
    int cloudTickCounter;
    private bhe cloudColor;
    float partialTicks;
    private boolean updateRenderFancy;
    private int updateCloudTickCounter;
    private bhe updateCloudColor;
    private double updatePlayerX;
    private double updatePlayerY;
    private double updatePlayerZ;
    private int glListClouds;
    
    public CloudRenderer(final bib mc) {
        this.updated = false;
        this.renderFancy = false;
        this.updateRenderFancy = false;
        this.updateCloudTickCounter = 0;
        this.updateCloudColor = new bhe(-1.0, -1.0, -1.0);
        this.updatePlayerX = 0.0;
        this.updatePlayerY = 0.0;
        this.updatePlayerZ = 0.0;
        this.glListClouds = -1;
        this.mc = mc;
        this.glListClouds = bia.a(1);
    }
    
    public void prepareToRender(final boolean renderFancy, final int cloudTickCounter, final float partialTicks, final bhe cloudColor) {
        this.renderFancy = renderFancy;
        this.cloudTickCounter = cloudTickCounter;
        this.partialTicks = partialTicks;
        this.cloudColor = cloudColor;
    }
    
    public boolean shouldUpdateGlList() {
        if (!this.updated) {
            return true;
        }
        if (this.renderFancy != this.updateRenderFancy) {
            return true;
        }
        if (this.cloudTickCounter >= this.updateCloudTickCounter + 20) {
            return true;
        }
        if (Math.abs(this.cloudColor.b - this.updateCloudColor.b) > 0.003) {
            return true;
        }
        if (Math.abs(this.cloudColor.c - this.updateCloudColor.c) > 0.003) {
            return true;
        }
        if (Math.abs(this.cloudColor.d - this.updateCloudColor.d) > 0.003) {
            return true;
        }
        final vg rve = this.mc.aa();
        final boolean belowCloudsPrev = this.updatePlayerY + rve.by() < 128.0 + this.mc.t.ofCloudsHeight * 128.0f;
        final boolean belowClouds = rve.n + rve.by() < 128.0 + this.mc.t.ofCloudsHeight * 128.0f;
        return belowClouds != belowCloudsPrev;
    }
    
    public void startUpdateGlList() {
        GL11.glNewList(this.glListClouds, 4864);
    }
    
    public void endUpdateGlList() {
        GL11.glEndList();
        this.updateRenderFancy = this.renderFancy;
        this.updateCloudTickCounter = this.cloudTickCounter;
        this.updateCloudColor = this.cloudColor;
        this.updatePlayerX = this.mc.aa().m;
        this.updatePlayerY = this.mc.aa().n;
        this.updatePlayerZ = this.mc.aa().o;
        this.updated = true;
        bus.I();
    }
    
    public void renderGlList() {
        final vg entityliving = this.mc.aa();
        final double exactPlayerX = entityliving.m + (entityliving.p - entityliving.m) * this.partialTicks;
        final double exactPlayerY = entityliving.n + (entityliving.q - entityliving.n) * this.partialTicks;
        final double exactPlayerZ = entityliving.o + (entityliving.r - entityliving.o) * this.partialTicks;
        final double dc = this.cloudTickCounter - this.updateCloudTickCounter + this.partialTicks;
        final float cdx = (float)(exactPlayerX - this.updatePlayerX + dc * 0.03);
        final float cdy = (float)(exactPlayerY - this.updatePlayerY);
        final float cdz = (float)(exactPlayerZ - this.updatePlayerZ);
        bus.G();
        if (this.renderFancy) {
            bus.c(-cdx / 12.0f, -cdy, -cdz / 12.0f);
        }
        else {
            bus.c(-cdx, -cdy, -cdz);
        }
        bus.s(this.glListClouds);
        bus.H();
        bus.I();
    }
    
    public void reset() {
        this.updated = false;
    }
}
