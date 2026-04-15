// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import com.google.common.base.MoreObjects;
import java.util.function.Function;
import forestry.api.climate.IClimateState;

class MutableClimateState implements IClimateState
{
    protected float temperature;
    protected float humidity;
    protected float clamp;
    
    MutableClimateState(final IClimateState climateState) {
        this(climateState.getTemperature(), climateState.getHumidity());
    }
    
    MutableClimateState(final float temperature, final float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }
    
    @Override
    public IClimateState copy(final boolean mutable) {
        return ClimateStateHelper.INSTANCE.create(this, mutable);
    }
    
    @Override
    public IClimateState copy() {
        return this.copy(true);
    }
    
    @Override
    public IClimateState toMutable() {
        return this;
    }
    
    @Override
    public IClimateState toImmutable() {
        return this.copy(false);
    }
    
    @Override
    public IClimateState setTemperature(final float temperature) {
        this.temperature = temperature;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState setHumidity(final float humidity) {
        this.humidity = humidity;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState setClimate(final float temperature, final float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState addTemperature(final float temperature) {
        this.temperature += temperature;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState addHumidity(final float humidity) {
        this.humidity += humidity;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState add(final IClimateState state) {
        this.humidity += state.getHumidity();
        this.temperature += state.getTemperature();
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState multiply(final double factor) {
        this.humidity *= (float)factor;
        this.temperature *= (float)factor;
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState subtract(final IClimateState state) {
        this.humidity -= state.getHumidity();
        this.temperature -= state.getTemperature();
        return ClimateStateHelper.INSTANCE.checkState(this);
    }
    
    @Override
    public IClimateState map(final Function<Float, Float> mapper) {
        this.temperature = mapper.apply(this.temperature);
        this.humidity = mapper.apply(this.humidity);
        return this;
    }
    
    @Override
    public boolean isPresent() {
        return !Float.isNaN(this.temperature) && !Float.isNaN(this.humidity);
    }
    
    @Override
    public boolean isMutable() {
        return true;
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
}
