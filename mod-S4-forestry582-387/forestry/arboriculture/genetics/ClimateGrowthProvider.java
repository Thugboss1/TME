// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.AlleleManager;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.EnumTolerance;
import forestry.api.core.EnumHumidity;
import javax.annotation.Nullable;
import forestry.api.core.EnumTemperature;
import forestry.api.arboriculture.IGrowthProvider;

public class ClimateGrowthProvider implements IGrowthProvider
{
    @Nullable
    private EnumTemperature temperature;
    @Nullable
    private EnumHumidity humidity;
    private final EnumTolerance temperatureTolerance;
    private final EnumTolerance humidityTolerance;
    
    public ClimateGrowthProvider(final EnumTemperature temperature, final EnumTolerance temperatureTolerance, final EnumHumidity humidity, final EnumTolerance humidityTolerance) {
        this.temperature = temperature;
        this.temperatureTolerance = temperatureTolerance;
        this.humidity = humidity;
        this.humidityTolerance = humidityTolerance;
    }
    
    public ClimateGrowthProvider() {
        this.temperature = null;
        this.temperatureTolerance = EnumTolerance.NONE;
        this.humidity = null;
        this.humidityTolerance = EnumTolerance.NONE;
    }
    
    @Override
    public boolean canSpawn(final ITree tree, final World world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public boolean isBiomeValid(final ITree tree, final Biome biome) {
        final EnumTemperature biomeTemperature = EnumTemperature.getFromBiome(biome);
        final EnumHumidity biomeHumidity = EnumHumidity.getFromValue(biome.func_76727_i());
        final ITreeGenome genome = tree.getGenome();
        if (this.temperature == null) {
            this.temperature = genome.getPrimary().getTemperature();
        }
        if (this.humidity == null) {
            this.humidity = genome.getPrimary().getHumidity();
        }
        return AlleleManager.climateHelper.isWithinLimits(biomeTemperature, biomeHumidity, this.temperature, this.temperatureTolerance, this.humidity, this.humidityTolerance);
    }
}
