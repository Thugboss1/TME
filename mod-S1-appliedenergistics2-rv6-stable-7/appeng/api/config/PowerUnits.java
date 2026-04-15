// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum PowerUnits
{
    AE("gui.appliedenergistics2.units.appliedenergstics"), 
    EU("gui.appliedenergistics2.units.ic2"), 
    RF("gui.appliedenergistics2.units.rf");
    
    public final String unlocalizedName;
    public double conversionRatio;
    
    private PowerUnits(final String un) {
        this.conversionRatio = 1.0;
        this.unlocalizedName = un;
    }
    
    public double convertTo(final PowerUnits target, final double value) {
        return value * this.conversionRatio / target.conversionRatio;
    }
}
