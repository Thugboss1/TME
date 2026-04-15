// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import forestry.core.utils.Translator;
import forestry.api.genetics.AlleleManager;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.core.EnumHumidity;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionHumidity implements IMutationCondition
{
    private final EnumHumidity minHumidity;
    private final EnumHumidity maxHumidity;
    
    public MutationConditionHumidity(final EnumHumidity minHumidity, final EnumHumidity maxHumidity) {
        this.minHumidity = minHumidity;
        this.maxHumidity = maxHumidity;
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        final EnumHumidity biomeHumidity = climate.getHumidity();
        if (biomeHumidity.ordinal() < this.minHumidity.ordinal() || biomeHumidity.ordinal() > this.maxHumidity.ordinal()) {
            return 0.0f;
        }
        return 1.0f;
    }
    
    @Override
    public String getDescription() {
        final String minHumidityString = AlleleManager.climateHelper.toDisplay(this.minHumidity);
        if (this.minHumidity != this.maxHumidity) {
            final String maxHumidityString = AlleleManager.climateHelper.toDisplay(this.maxHumidity);
            return Translator.translateToLocal("for.mutation.condition.humidity.range").replace("%LOW", minHumidityString).replace("%HIGH", maxHumidityString);
        }
        return Translator.translateToLocalFormatted("for.mutation.condition.humidity.single", minHumidityString);
    }
}
