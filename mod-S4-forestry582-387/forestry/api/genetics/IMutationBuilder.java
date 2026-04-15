// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.BiomeDictionary;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;

public interface IMutationBuilder
{
    IMutation build();
    
    IMutationBuilder setIsSecret();
    
    IMutationBuilder restrictTemperature(final EnumTemperature p0);
    
    IMutationBuilder restrictTemperature(final EnumTemperature p0, final EnumTemperature p1);
    
    IMutationBuilder restrictHumidity(final EnumHumidity p0);
    
    IMutationBuilder restrictHumidity(final EnumHumidity p0, final EnumHumidity p1);
    
    IMutationBuilder restrictBiomeType(final BiomeDictionary.Type... p0);
    
    IMutationBuilder restrictDateRange(final int p0, final int p1, final int p2, final int p3);
    
    IMutationBuilder requireDay();
    
    IMutationBuilder requireNight();
    
    IMutationBuilder requireResource(final IBlockState... p0);
    
    IMutationBuilder requireResource(final String p0);
    
    IMutationBuilder addMutationCondition(final IMutationCondition p0);
}
