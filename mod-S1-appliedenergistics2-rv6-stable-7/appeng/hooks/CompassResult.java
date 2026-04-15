// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

public class CompassResult
{
    private final boolean hasResult;
    private final boolean spin;
    private final double rad;
    private final long time;
    private boolean requested;
    
    public CompassResult(final boolean hasResult, final boolean spin, final double rad) {
        this.requested = false;
        this.hasResult = hasResult;
        this.spin = spin;
        this.rad = rad;
        this.time = System.currentTimeMillis();
    }
    
    public boolean isValidResult() {
        return this.hasResult;
    }
    
    public boolean isSpin() {
        return this.spin;
    }
    
    public double getRad() {
        return this.rad;
    }
    
    boolean isRequested() {
        return this.requested;
    }
    
    void setRequested(final boolean requested) {
        this.requested = requested;
    }
    
    long getTime() {
        return this.time;
    }
}
