// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

public class CustomColorFader
{
    private bhe color;
    private long timeUpdate;
    
    public CustomColorFader() {
        this.color = null;
        this.timeUpdate = System.currentTimeMillis();
    }
    
    public bhe getColor(final double x, final double y, final double z) {
        if (this.color == null) {
            return this.color = new bhe(x, y, z);
        }
        final long timeNow = System.currentTimeMillis();
        final long timeDiff = timeNow - this.timeUpdate;
        if (timeDiff == 0L) {
            return this.color;
        }
        this.timeUpdate = timeNow;
        if (Math.abs(x - this.color.b) < 0.004 && Math.abs(y - this.color.c) < 0.004 && Math.abs(z - this.color.d) < 0.004) {
            return this.color;
        }
        double k = timeDiff * 0.001;
        k = Config.limit(k, 0.0, 1.0);
        final double dx = x - this.color.b;
        final double dy = y - this.color.c;
        final double dz = z - this.color.d;
        final double xn = this.color.b + dx * k;
        final double yn = this.color.c + dy * k;
        final double zn = this.color.d + dz * k;
        return this.color = new bhe(xn, yn, zn);
    }
}
