// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.render;

public class AabbFrame extends bhb
{
    private int frameCount;
    private boolean inFrustumFully;
    
    public AabbFrame(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        super(x1, y1, z1, x2, y2, z2);
        this.frameCount = -1;
        this.inFrustumFully = false;
    }
    
    public boolean isBoundingBoxInFrustumFully(final bxy camera, final int frameCount) {
        if (this.frameCount != frameCount) {
            this.inFrustumFully = (camera instanceof bya && ((bya)camera).isBoxInFrustumFully(this.a, this.b, this.c, this.d, this.e, this.f));
            this.frameCount = frameCount;
        }
        return this.inFrustumFully;
    }
}
