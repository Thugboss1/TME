// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.core.genetics.IGeneticDefinition;

public interface IFlowerDefinition extends IGeneticDefinition
{
    IFlowerGenome getGenome();
    
    IFlower getIndividual();
    
    ItemStack getMemberStack(final EnumFlowerStage p0);
}
