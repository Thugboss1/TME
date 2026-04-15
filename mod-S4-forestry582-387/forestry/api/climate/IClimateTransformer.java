// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import forestry.api.core.ILocatable;

public interface IClimateTransformer extends ILocatable
{
    void update();
    
    void removeTransformer();
    
    IClimateHousing getHousing();
    
    int getRange();
    
    void setRange(final int p0);
    
    void setCircular(final boolean p0);
    
    boolean isCircular();
    
    int getArea();
    
    float getAreaModifier();
    
    float getCostModifier();
    
    float getSpeedModifier();
    
    IClimateState getTarget();
    
    void setTarget(final IClimateState p0);
    
    IClimateState getCurrent();
    
    void setCurrent(final IClimateState p0);
    
    IClimateState getDefault();
    
    IClimateManipulatorBuilder createManipulator(final ClimateType p0);
}
