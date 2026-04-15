// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;

public interface IClimateProvider
{
    Biome getBiome();
    
    EnumTemperature getTemperature();
    
    EnumHumidity getHumidity();
}
