// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

public interface IClimateManipulator
{
    IClimateState getCurrent();
    
    IClimateState getStart();
    
    IClimateState getTarget();
    
    IClimateState getDefault();
    
    boolean allowsBackwards();
    
    ClimateType getType();
    
    IClimateState addChange(final boolean p0);
    
    IClimateState removeChange(final boolean p0);
    
    boolean canAdd();
    
    void finish();
}
