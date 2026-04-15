// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import com.google.common.base.MoreObjects;
import java.util.function.Function;
import javax.annotation.concurrent.Immutable;
import forestry.api.climate.IClimateState;

@Immutable
public final class AbsentClimateState implements IClimateState
{
    public static final AbsentClimateState INSTANCE;
    
    @Override
    public IClimateState copy() {
        return this;
    }
    
    @Override
    public IClimateState setTemperature(final float temperature) {
        return this;
    }
    
    @Override
    public IClimateState setHumidity(final float humidity) {
        return this;
    }
    
    @Override
    public IClimateState setClimate(final float temperature, final float humidity) {
        return this;
    }
    
    @Override
    public IClimateState addTemperature(final float temperature) {
        return this;
    }
    
    @Override
    public IClimateState addHumidity(final float humidity) {
        return this;
    }
    
    @Override
    public IClimateState add(final IClimateState state) {
        return this;
    }
    
    @Override
    public IClimateState multiply(final double factor) {
        return this;
    }
    
    @Override
    public IClimateState subtract(final IClimateState state) {
        return this;
    }
    
    @Override
    public IClimateState map(final Function<Float, Float> mapper) {
        return this;
    }
    
    @Override
    public boolean isPresent() {
        return false;
    }
    
    @Override
    public boolean isClamped() {
        return false;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public IClimateState toImmutable() {
        return this;
    }
    
    @Override
    public IClimateState copy(final boolean mutable) {
        return this;
    }
    
    @Override
    public IClimateState toMutable() {
        return this;
    }
    
    @Override
    public float getTemperature() {
        return Float.NaN;
    }
    
    @Override
    public float getHumidity() {
        return Float.NaN;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof IClimateState)) {
            return false;
        }
        final IClimateState otherState = (IClimateState)obj;
        return Float.isNaN(otherState.getTemperature()) && Float.isNaN(otherState.getHumidity());
    }
    
    @Override
    public int hashCode() {
        return Float.hashCode(Float.NaN) * 31 + Float.hashCode(Float.NaN);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("temperature", Float.NaN).add("humidity", Float.NaN).toString();
    }
    
    static {
        INSTANCE = new AbsentClimateState();
    }
}
