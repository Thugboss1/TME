// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.climate.IClimateProvider;

public class DefaultClimateProvider implements IClimateProvider
{
    private final World world;
    private final BlockPos pos;
    
    public DefaultClimateProvider(final World world, final BlockPos pos) {
        this.world = world;
        this.pos = pos;
    }
    
    @Override
    public Biome getBiome() {
        return this.world.func_180494_b(this.pos);
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromBiome(this.getBiome(), this.pos);
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getBiome().func_76727_i());
    }
}
