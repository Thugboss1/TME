// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.api.climate.IClimateManipulatorBuilder;
import java.math.BigDecimal;
import net.minecraft.util.math.MathHelper;
import java.util.function.Consumer;
import forestry.api.climate.ClimateType;
import java.util.function.BiFunction;
import forestry.api.climate.IClimateState;
import forestry.api.climate.IClimateManipulator;

public class ClimateManipulator implements IClimateManipulator
{
    private final IClimateState targetedState;
    private final IClimateState defaultState;
    private final IClimateState currentState;
    private final IClimateState startState;
    private final BiFunction<ClimateType, IClimateManipulator, Float> changeSupplier;
    private final Consumer<IClimateState> onFinish;
    private final boolean backwards;
    private final ClimateType type;
    
    private ClimateManipulator(final IClimateState targetedState, final IClimateState defaultState, final IClimateState currentState, final BiFunction<ClimateType, IClimateManipulator, Float> changeSupplier, final Consumer<IClimateState> onFinish, final boolean backwards, final ClimateType type) {
        final IClimateState current = currentState.isPresent() ? currentState : defaultState;
        this.targetedState = targetedState;
        this.defaultState = defaultState;
        this.currentState = current.copy(true);
        this.startState = current;
        this.changeSupplier = changeSupplier;
        this.onFinish = onFinish;
        this.backwards = backwards;
        this.type = type;
    }
    
    @Override
    public IClimateState getCurrent() {
        return this.currentState;
    }
    
    @Override
    public IClimateState getStart() {
        return this.startState;
    }
    
    @Override
    public IClimateState getTarget() {
        return this.targetedState;
    }
    
    @Override
    public boolean allowsBackwards() {
        return this.backwards;
    }
    
    @Override
    public IClimateState getDefault() {
        return this.defaultState;
    }
    
    @Override
    public ClimateType getType() {
        return this.type;
    }
    
    @Override
    public void finish() {
        if (!this.currentState.equals(this.startState)) {
            this.onFinish.accept(this.currentState);
        }
    }
    
    @Override
    public IClimateState addChange(final boolean simulated) {
        return this.applyChange(true, simulated);
    }
    
    @Override
    public IClimateState removeChange(final boolean simulated) {
        return this.applyChange(false, simulated);
    }
    
    @Override
    public boolean canAdd() {
        final IClimateState difference = this.targetedState.subtract(this.startState);
        if (ClimateStateHelper.isZero(this.type, difference)) {
            return true;
        }
        final float change = this.changeSupplier.apply(this.type, this);
        final boolean rightDirection = (difference.getClimate(this.type) > 0.0f && change > 0.0f) || (difference.getClimate(this.type) < 0.0f && change < 0.0f);
        if (!rightDirection) {
            final IClimateState diffToDefault = this.startState.subtract(this.defaultState);
            return this.backwards || (diffToDefault.getClimate(this.type) > 0.0f && change > 0.0f) || (diffToDefault.getClimate(this.type) < 0.0f && change < 0.0f);
        }
        return true;
    }
    
    private IClimateState applyChange(final boolean worked, final boolean simulated) {
        final IClimateState target = worked ? this.targetedState : this.defaultState;
        final IClimateState difference = target.subtract(this.startState);
        if (ClimateStateHelper.isZero(this.type, difference)) {
            return ClimateStateHelper.ZERO_STATE;
        }
        final float change = this.changeSupplier.apply(this.type, this);
        final IClimateState changeState = ClimateStateHelper.INSTANCE.create(this.type, change).toMutable();
        final boolean rightDirection = (difference.getClimate(this.type) > 0.0f && change > 0.0f) || (difference.getClimate(this.type) < 0.0f && change < 0.0f);
        if (!rightDirection) {
            final IClimateState diffToDefault = this.startState.subtract(this.defaultState);
            if (worked && !this.backwards && (diffToDefault.getClimate(this.type) <= 0.0f || change <= 0.0f) && (diffToDefault.getClimate(this.type) >= 0.0f || change >= 0.0f)) {
                return ClimateStateHelper.ZERO_STATE;
            }
            changeState.multiply(-1.0);
        }
        final IClimateState newState = this.startState.add(changeState);
        final IClimateState newDifference = target.subtract(newState);
        final float diff = newDifference.getClimate(this.type);
        if (canRound(diff)) {
            changeState.add(this.type, diff);
        }
        if (!simulated) {
            this.currentState.add(changeState);
        }
        return changeState;
    }
    
    private static boolean canRound(final float diff) {
        return BigDecimal.valueOf(MathHelper.func_76135_e(diff)).setScale(2, 4).floatValue() <= 0.01f;
    }
    
    public static class Builder implements IClimateManipulatorBuilder
    {
        @Nullable
        private IClimateState targetedState;
        @Nullable
        private IClimateState defaultState;
        @Nullable
        private IClimateState currentState;
        @Nullable
        private BiFunction<ClimateType, IClimateManipulator, Float> changeSupplier;
        @Nullable
        private ClimateType type;
        private Consumer<IClimateState> onFinish;
        private boolean backwards;
        
        public Builder() {
            this.targetedState = null;
            this.defaultState = null;
            this.currentState = null;
            this.changeSupplier = null;
            this.type = null;
            this.onFinish = (climateState -> {});
            this.backwards = false;
        }
        
        @Override
        public IClimateManipulatorBuilder setType(final ClimateType type) {
            this.type = type;
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setAllowBackwards() {
            this.backwards = true;
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setChangeSupplier(final BiFunction<ClimateType, IClimateManipulator, Float> changeSupplier) {
            this.changeSupplier = changeSupplier;
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setOnFinish(final Consumer<IClimateState> onFinish) {
            this.onFinish = onFinish;
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setTarget(final IClimateState state) {
            this.targetedState = state.toImmutable();
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setDefault(final IClimateState state) {
            this.defaultState = state.toImmutable();
            return this;
        }
        
        @Override
        public IClimateManipulatorBuilder setCurrent(final IClimateState state) {
            this.currentState = state.toImmutable();
            return this;
        }
        
        @Override
        public IClimateManipulator build() {
            Preconditions.checkNotNull((Object)this.targetedState);
            Preconditions.checkNotNull((Object)this.defaultState);
            Preconditions.checkNotNull((Object)this.currentState);
            Preconditions.checkNotNull((Object)this.changeSupplier);
            Preconditions.checkNotNull((Object)this.type);
            return new ClimateManipulator(this.targetedState, this.defaultState, this.currentState, this.changeSupplier, this.onFinish, this.backwards, this.type, null);
        }
    }
}
