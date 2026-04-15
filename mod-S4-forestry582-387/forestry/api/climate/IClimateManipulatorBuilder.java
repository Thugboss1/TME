// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import java.util.function.BiFunction;
import java.util.function.Consumer;

public interface IClimateManipulatorBuilder
{
    IClimateManipulatorBuilder setType(final ClimateType p0);
    
    IClimateManipulatorBuilder setAllowBackwards();
    
    IClimateManipulatorBuilder setOnFinish(final Consumer<IClimateState> p0);
    
    IClimateManipulatorBuilder setChangeSupplier(final BiFunction<ClimateType, IClimateManipulator, Float> p0);
    
    IClimateManipulatorBuilder setTarget(final IClimateState p0);
    
    IClimateManipulatorBuilder setDefault(final IClimateState p0);
    
    IClimateManipulatorBuilder setCurrent(final IClimateState p0);
    
    IClimateManipulator build();
}
