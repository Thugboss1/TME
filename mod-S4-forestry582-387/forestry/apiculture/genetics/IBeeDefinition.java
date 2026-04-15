// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeGenome;
import forestry.core.genetics.IGeneticDefinition;

public interface IBeeDefinition extends IGeneticDefinition
{
    IBeeGenome getGenome();
    
    IBee getIndividual();
    
    ItemStack getMemberStack(final EnumBeeType p0);
}
