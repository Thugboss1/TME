// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.core.genetics.IGeneticDefinition;

public interface IButterflyDefinition extends IGeneticDefinition
{
    IButterflyGenome getGenome();
    
    IButterfly getIndividual();
    
    ItemStack getMemberStack(final EnumFlutterType p0);
}
