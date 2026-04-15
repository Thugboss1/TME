// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

public enum TemperatureState
{
    UNKNOWN, 
    COOL, 
    WARMED_UP, 
    OPERATING_TEMPERATURE, 
    RUNNING_HOT, 
    OVERHEATING, 
    MELTING;
    
    public static TemperatureState getState(final double heat, final double maxHeat) {
        final double scaledHeat = heat / maxHeat;
        if (scaledHeat < 0.2) {
            return TemperatureState.COOL;
        }
        if (scaledHeat < 0.45) {
            return TemperatureState.WARMED_UP;
        }
        if (scaledHeat < 0.65) {
            return TemperatureState.OPERATING_TEMPERATURE;
        }
        if (scaledHeat < 0.85) {
            return TemperatureState.RUNNING_HOT;
        }
        if (scaledHeat < 1.0) {
            return TemperatureState.OVERHEATING;
        }
        return TemperatureState.MELTING;
    }
}
