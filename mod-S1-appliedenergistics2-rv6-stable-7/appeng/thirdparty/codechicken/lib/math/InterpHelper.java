// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.math;

public class InterpHelper
{
    private float[][] posCache;
    private float[] valCache;
    private float x0;
    private float x1;
    private float y0;
    private float y1;
    private float rX;
    private float rY;
    private int p00;
    private int p10;
    private int p11;
    private int p01;
    
    public InterpHelper() {
        this.posCache = new float[4][2];
        this.valCache = new float[4];
    }
    
    public void reset(final float dx0, final float dy0, final float dx1, final float dy1, final float dx2, final float dy2, final float dx3, final float dy3) {
        final float[] vec0 = this.posCache[0];
        final float[] vec2 = this.posCache[1];
        final float[] vec3 = this.posCache[2];
        final float[] vec4 = this.posCache[3];
        vec0[0] = dx0;
        vec2[0] = dx1;
        vec3[0] = dx2;
        vec4[0] = dx3;
        vec0[1] = dy0;
        vec2[1] = dy1;
        vec3[1] = dy2;
        vec4[1] = dy3;
    }
    
    public void setup() {
        this.p00 = 0;
        this.x0 = this.posCache[this.p00][0];
        this.y0 = this.posCache[this.p00][1];
        for (int i = 1; i < 4; ++i) {
            final float x = this.posCache[i][0];
            final float y = this.posCache[i][1];
            if (this.y0 == y) {
                this.p10 = i;
                this.x1 = x;
            }
            else if (this.x0 == x) {
                this.p01 = i;
                this.y1 = y;
            }
            else {
                this.p11 = i;
            }
        }
    }
    
    public void locate(final float x, final float y) {
        this.rX = (x - this.x0) / (this.x1 - this.x0);
        this.rY = (y - this.y0) / (this.y1 - this.y0);
    }
    
    public float interpolate(final float q0, final float q1, final float q2, final float q3) {
        this.valCache[0] = q0;
        this.valCache[1] = q1;
        this.valCache[2] = q2;
        this.valCache[3] = q3;
        final float f0 = this.valCache[this.p00] * (1.0f - this.rX) + this.valCache[this.p10] * this.rX;
        final float f2 = this.valCache[this.p01] * (1.0f - this.rX) + this.valCache[this.p11] * this.rX;
        return f0 * (1.0f - this.rY) + f2 * this.rY;
    }
}
