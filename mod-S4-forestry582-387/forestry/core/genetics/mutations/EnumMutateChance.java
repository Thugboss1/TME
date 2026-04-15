// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

public enum EnumMutateChance
{
    NONE(16777215), 
    LOWEST(16759415), 
    LOW(16776567), 
    NORMAL(16776567), 
    HIGH(16776567), 
    HIGHER(12517239), 
    HIGHEST(8126327);
    
    public final int colour;
    
    private EnumMutateChance(final int colour) {
        this.colour = colour;
    }
    
    public static EnumMutateChance rateChance(final float percent) {
        if (percent >= 20.0f) {
            return EnumMutateChance.HIGHEST;
        }
        if (percent >= 15.0f) {
            return EnumMutateChance.HIGHER;
        }
        if (percent >= 12.0f) {
            return EnumMutateChance.HIGH;
        }
        if (percent >= 10.0f) {
            return EnumMutateChance.NORMAL;
        }
        if (percent >= 5.0f) {
            return EnumMutateChance.LOW;
        }
        return EnumMutateChance.LOWEST;
    }
}
