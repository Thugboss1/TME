// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import com.google.common.base.MoreObjects;
import java.util.function.Function;
import forestry.api.climate.IClimateState;

class ImmutableClimateState implements IClimateState
{
    static final ImmutableClimateState MIN;
    static final ImmutableClimateState MAX;
    private final float temperature;
    private final float humidity;
    
    ImmutableClimateState(final IClimateState climateState) {
        this(climateState.getTemperature(), climateState.getHumidity());
    }
    
    ImmutableClimateState(final float temperature, final float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }
    
    @Override
    public IClimateState copy(final boolean mutable) {
        return ClimateStateHelper.INSTANCE.create(this, mutable);
    }
    
    @Override
    public IClimateState copy() {
        return this;
    }
    
    @Override
    public IClimateState toMutable() {
        return this.copy(true);
    }
    
    @Override
    public IClimateState toImmutable() {
        return this;
    }
    
    @Override
    public IClimateState addTemperature(final float temperature) {
        return ClimateStateHelper.of(this.temperature + temperature, this.humidity);
    }
    
    @Override
    public IClimateState addHumidity(final float humidity) {
        return ClimateStateHelper.of(this.temperature, this.humidity + humidity);
    }
    
    @Override
    public IClimateState add(final IClimateState state) {
        return ClimateStateHelper.of(this.temperature + state.getTemperature(), this.humidity + state.getHumidity());
    }
    
    @Override
    public IClimateState setTemperature(final float temperature) {
        return ClimateStateHelper.of(temperature, this.humidity);
    }
    
    @Override
    public IClimateState setHumidity(final float humidity) {
        return ClimateStateHelper.of(this.temperature, humidity);
    }
    
    @Override
    public IClimateState setClimate(final float temperature, final float humidity) {
        return ClimateStateHelper.of(temperature, humidity);
    }
    
    @Override
    public IClimateState multiply(final double factor) {
        return ClimateStateHelper.of((float)(this.temperature * factor), (float)(this.humidity * factor));
    }
    
    @Override
    public IClimateState subtract(final IClimateState state) {
        return ClimateStateHelper.of(this.temperature - state.getTemperature(), this.humidity - state.getHumidity());
    }
    
    @Override
    public IClimateState map(final Function<Float, Float> mapper) {
        return ClimateStateHelper.of(mapper.apply(this.temperature), mapper.apply(this.humidity));
    }
    
    @Override
    public boolean isPresent() {
        return !Float.isNaN(this.temperature) && !Float.isNaN(this.humidity);
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public boolean isClamped() {
        return this.temperature < 2.0f && this.temperature >= 0.0f && this.humidity < 2.0f && this.humidity >= 0.0f;
    }
    
    @Override
    public float getTemperature() {
        return this.temperature;
    }
    
    @Override
    public float getHumidity() {
        return this.humidity;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof IClimateState)) {
            return false;
        }
        final IClimateState otherState = (IClimateState)obj;
        return otherState.getTemperature() == this.temperature && otherState.getHumidity() == this.humidity;
    }
    
    @Override
    public int hashCode() {
        return Float.hashCode(this.temperature) * 31 + Float.hashCode(this.humidity);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("temperature", this.temperature).add("humidity", this.humidity).toString();
    }
    
    static {
        MIN = new ImmutableClimateState(0.0f, 0.0f);
        MAX = new ImmutableClimateState(2.0f, 2.0f);
    }
}
