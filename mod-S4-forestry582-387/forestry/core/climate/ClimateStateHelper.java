// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.climate.ClimateType;
import forestry.api.climate.IClimateState;
import forestry.api.climate.IClimateStateHelper;

public final class ClimateStateHelper implements IClimateStateHelper
{
    private static final String TEMPERATURE_NBT_KEY = "TEMP";
    private static final String HUMIDITY_NBT_KEY = "HUMID";
    private static final String ABSENT_NBT_KEY = "ABSENT";
    private static final String MUTABLE_NBT_KEY = "MUTABLE";
    public static final ClimateStateHelper INSTANCE;
    public static final IClimateState ZERO_STATE;
    public static final float CLIMATE_CHANGE = 0.01f;
    
    private ClimateStateHelper() {
    }
    
    public static IClimateState of(final float temperature, final float humidity, final boolean mutable) {
        return ClimateStateHelper.INSTANCE.create(temperature, humidity, mutable);
    }
    
    public static IClimateState of(final float temperature, final float humidity) {
        return ClimateStateHelper.INSTANCE.create(temperature, humidity, false);
    }
    
    public static IClimateState mutableOf(final float temperature, final float humidity) {
        return ClimateStateHelper.INSTANCE.create(temperature, humidity, true);
    }
    
    public static boolean isNearTarget(final IClimateState state, final IClimateState target) {
        return isNearTarget(ClimateType.HUMIDITY, state, target) && isNearTarget(ClimateType.TEMPERATURE, state, target);
    }
    
    public static boolean isNearTarget(final ClimateType type, final IClimateState state, final IClimateState target) {
        final float targetedValue = target.getClimate(type);
        final float value = state.getClimate(type);
        return targetedValue - 0.01f < value && targetedValue + 0.01f > value;
    }
    
    public static boolean isZero(final IClimateState state) {
        return state.getHumidity() == ClimateStateHelper.ZERO_STATE.getHumidity() && state.getTemperature() == ClimateStateHelper.ZERO_STATE.getTemperature();
    }
    
    public static boolean isNearZero(final ClimateType type, final IClimateState state) {
        return isNearTarget(type, state, ClimateStateHelper.ZERO_STATE);
    }
    
    public static boolean isZero(final ClimateType type, final IClimateState state) {
        return state.getClimate(type) == ClimateStateHelper.ZERO_STATE.getClimate(type);
    }
    
    public static boolean isNearZero(final IClimateState state) {
        return isNearTarget(state, ClimateStateHelper.ZERO_STATE);
    }
    
    @Override
    public IClimateState create(final float temperature, final float humidity) {
        return this.create(temperature, humidity, false);
    }
    
    @Override
    public IClimateState create(final ClimateType type, final float value) {
        return this.create((type == ClimateType.TEMPERATURE) ? value : 0.0f, (type == ClimateType.HUMIDITY) ? value : 0.0f);
    }
    
    @Override
    public IClimateState create(final IClimateState climateState) {
        return this.create(climateState, false);
    }
    
    @Override
    public IClimateState create(final IClimateState climateState, final boolean mutable) {
        return this.create(climateState.getTemperature(), climateState.getHumidity(), mutable);
    }
    
    @Override
    public IClimateState create(final float temperature, final float humidity, final boolean mutable) {
        IClimateState state;
        if (mutable) {
            state = new MutableClimateState(temperature, humidity);
        }
        else {
            state = new ImmutableClimateState(temperature, humidity);
        }
        return this.checkState(state);
    }
    
    @Override
    public IClimateState create(final NBTTagCompound compound, final boolean mutable) {
        if (compound.func_74767_n("ABSENT")) {
            return AbsentClimateState.INSTANCE;
        }
        return this.checkState(this.create(compound.func_74760_g("TEMP"), compound.func_74760_g("HUMID"), mutable));
    }
    
    @Override
    public IClimateState create(final NBTTagCompound compound) {
        return this.create(compound, compound.func_74767_n("MUTABLE"));
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound, final IClimateState state) {
        if (state.isPresent()) {
            compound.func_74757_a("ABSENT", false);
            compound.func_74776_a("TEMP", state.getTemperature());
            compound.func_74776_a("HUMID", state.getHumidity());
            compound.func_74757_a("MUTABLE", state instanceof MutableClimateState);
        }
        else {
            compound.func_74757_a("ABSENT", true);
        }
        return compound;
    }
    
    @Override
    public IClimateState checkState(final IClimateState climateState) {
        return climateState.isPresent() ? climateState : this.absent();
    }
    
    @Override
    public IClimateState clamp(final IClimateState climateState) {
        if (!climateState.isPresent()) {
            return this.absent();
        }
        final float temp = climateState.getTemperature();
        final float humid = climateState.getHumidity();
        if (temp > 2.0f || temp < 0.0f || humid > 2.0f || humid < 0.0f) {
            return climateState.setClimate(MathHelper.func_76131_a(temp, 0.0f, 2.0f), MathHelper.func_76131_a(humid, 0.0f, 2.0f));
        }
        return climateState;
    }
    
    @Override
    public IClimateState absent() {
        return AbsentClimateState.INSTANCE;
    }
    
    @Override
    public IClimateState min() {
        return ImmutableClimateState.MIN;
    }
    
    @Override
    public IClimateState max() {
        return ImmutableClimateState.MAX;
    }
    
    @Override
    public IClimateState zero() {
        return ClimateStateHelper.ZERO_STATE;
    }
    
    @Override
    public IClimateState mutableZero() {
        return this.create(0.0f, 0.0f, true);
    }
    
    static {
        INSTANCE = new ClimateStateHelper();
        ZERO_STATE = ImmutableClimateState.MIN;
    }
}
