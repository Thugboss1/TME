// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.ITreeGenome;
import forestry.core.genetics.IGeneticDefinition;

public interface ITreeDefinition extends IGeneticDefinition
{
    ITreeGenome getGenome();
    
    ITree getIndividual();
    
    ItemStack getMemberStack(final EnumGermlingType p0);
}
