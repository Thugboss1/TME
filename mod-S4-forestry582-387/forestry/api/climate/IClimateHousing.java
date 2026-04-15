// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.core.ILocatable;
import forestry.api.core.IErrorLogicSource;

public interface IClimateHousing extends IErrorLogicSource, ILocatable, IClimateProvider
{
    EnumTemperature getTemperature();
    
    EnumHumidity getHumidity();
    
    float getExactTemperature();
    
    float getExactHumidity();
    
    IClimateTransformer getTransformer();
    
    float getChangeForState(final ClimateType p0, final IClimateManipulator p1);
    
    void markNetworkUpdate();
}
