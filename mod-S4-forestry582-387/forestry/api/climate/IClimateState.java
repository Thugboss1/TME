// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import java.util.function.Function;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;

public interface IClimateState
{
    float getTemperature();
    
    default EnumTemperature getTemperatureEnum() {
        return EnumTemperature.getFromValue(this.getTemperature());
    }
    
    float getHumidity();
    
    default EnumHumidity getHumidityEnum() {
        return EnumHumidity.getFromValue(this.getHumidity());
    }
    
    default float getClimate(final ClimateType type) {
        return (type == ClimateType.HUMIDITY) ? this.getHumidity() : this.getTemperature();
    }
    
    IClimateState addTemperature(final float p0);
    
    IClimateState addHumidity(final float p0);
    
    IClimateState add(final IClimateState p0);
    
    default IClimateState add(final ClimateType type, final float value) {
        return (type == ClimateType.HUMIDITY) ? this.addHumidity(value) : this.addTemperature(value);
    }
    
    IClimateState setTemperature(final float p0);
    
    IClimateState setHumidity(final float p0);
    
    IClimateState setClimate(final float p0, final float p1);
    
    default IClimateState setClimate(final ClimateType type, final float value) {
        return (type == ClimateType.HUMIDITY) ? this.setHumidity(value) : this.setTemperature(value);
    }
    
    IClimateState multiply(final double p0);
    
    default IClimateState subtractTemperature(final float value) {
        return this.addTemperature(-value);
    }
    
    default IClimateState subtractHumidity(final float value) {
        return this.addHumidity(-value);
    }
    
    IClimateState subtract(final IClimateState p0);
    
    default IClimateState subtract(final ClimateType type, final float value) {
        return (type == ClimateType.HUMIDITY) ? this.subtractHumidity(value) : this.subtractTemperature(value);
    }
    
    IClimateState map(final Function<Float, Float> p0);
    
    IClimateState copy(final boolean p0);
    
    IClimateState copy();
    
    IClimateState toMutable();
    
    IClimateState toImmutable();
    
    boolean isPresent();
    
    boolean isMutable();
    
    boolean isClamped();
}
