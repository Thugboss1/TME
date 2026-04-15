// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.apiculture.IJubilanceProvider;

public class JubilanceDefault implements IJubilanceProvider
{
    public static final JubilanceDefault instance;
    
    protected JubilanceDefault() {
    }
    
    @Override
    public boolean isJubilant(final IAlleleBeeSpecies species, final IBeeGenome genome, final IBeeHousing housing) {
        final EnumTemperature temperature = housing.getTemperature();
        final EnumHumidity humidity = housing.getHumidity();
        return temperature == species.getTemperature() && humidity == species.getHumidity();
    }
    
    static {
        instance = new JubilanceDefault();
    }
}
