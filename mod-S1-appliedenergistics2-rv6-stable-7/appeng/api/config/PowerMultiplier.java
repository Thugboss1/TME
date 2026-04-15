// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum PowerMultiplier
{
    ONE, 
    CONFIG;
    
    public double multiplier;
    
    private PowerMultiplier() {
        this.multiplier = 1.0;
    }
    
    public double multiply(final double in) {
        return in * this.multiplier;
    }
    
    public double divide(final double in) {
        return in / this.multiplier;
    }
}
