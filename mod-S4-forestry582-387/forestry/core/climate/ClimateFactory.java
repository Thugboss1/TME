// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import forestry.api.climate.IClimateListener;
import forestry.api.core.ILocatable;
import forestry.api.climate.IClimateTransformer;
import forestry.api.climate.IClimateHousing;
import forestry.api.climate.IClimateFactory;

public class ClimateFactory implements IClimateFactory
{
    public static final IClimateFactory INSTANCE;
    
    private ClimateFactory() {
    }
    
    @Override
    public IClimateTransformer createTransformer(final IClimateHousing housing) {
        return new ClimateTransformer(housing);
    }
    
    @Override
    public IClimateListener createListener(final ILocatable locatable) {
        return new ClimateListener(locatable);
    }
    
    static {
        INSTANCE = new ClimateFactory();
    }
}
