// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum FuzzyMode
{
    IGNORE_ALL(-1.0f), 
    PERCENT_99(0.0f), 
    PERCENT_75(25.0f), 
    PERCENT_50(50.0f), 
    PERCENT_25(75.0f);
    
    public final float breakPoint;
    public final float percentage;
    
    private FuzzyMode(final float p) {
        this.percentage = p;
        this.breakPoint = p / 100.0f;
    }
    
    public int calculateBreakPoint(final int maxDamage) {
        return (int)(this.percentage * maxDamage / 100.0f);
    }
}
