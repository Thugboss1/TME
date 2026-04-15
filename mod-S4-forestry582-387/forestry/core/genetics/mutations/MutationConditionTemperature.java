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
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionTemperature implements IMutationCondition
{
    private final EnumTemperature minTemperature;
    private final EnumTemperature maxTemperature;
    
    public MutationConditionTemperature(final EnumTemperature minTemperature, final EnumTemperature maxTemperature) {
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        final EnumTemperature biomeTemperature = climate.getTemperature();
        if (biomeTemperature.ordinal() < this.minTemperature.ordinal() || biomeTemperature.ordinal() > this.maxTemperature.ordinal()) {
            return 0.0f;
        }
        return 1.0f;
    }
    
    @Override
    public String getDescription() {
        final String minString = AlleleManager.climateHelper.toDisplay(this.minTemperature);
        if (this.minTemperature != this.maxTemperature) {
            final String maxString = AlleleManager.climateHelper.toDisplay(this.maxTemperature);
            return Translator.translateToLocal("for.mutation.condition.temperature.range").replace("%LOW", minString).replace("%HIGH", maxString);
        }
        return Translator.translateToLocalFormatted("for.mutation.condition.temperature.single", minString);
    }
}
