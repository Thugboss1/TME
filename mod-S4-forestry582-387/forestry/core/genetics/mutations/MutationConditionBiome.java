// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import forestry.core.utils.Translator;
import java.util.Locale;
import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Arrays;
import net.minecraftforge.common.BiomeDictionary;
import java.util.List;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionBiome implements IMutationCondition
{
    private final List<BiomeDictionary.Type> validBiomeTypes;
    
    public MutationConditionBiome(final BiomeDictionary.Type... types) {
        this.validBiomeTypes = Arrays.asList(types);
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        final Biome biome = climate.getBiome();
        for (final BiomeDictionary.Type type : this.validBiomeTypes) {
            if (BiomeDictionary.hasType(biome, type)) {
                return 1.0f;
            }
        }
        return 0.0f;
    }
    
    @Override
    public String getDescription() {
        if (this.validBiomeTypes.size() > 1) {
            final String biomeTypes = Arrays.toString(this.validBiomeTypes.toArray()).toLowerCase(Locale.ENGLISH);
            return Translator.translateToLocalFormatted("for.mutation.condition.biome.multiple", biomeTypes);
        }
        final String biomeType = this.validBiomeTypes.get(0).toString().toLowerCase(Locale.ENGLISH);
        return Translator.translateToLocalFormatted("for.mutation.condition.biome.single", biomeType);
    }
}
