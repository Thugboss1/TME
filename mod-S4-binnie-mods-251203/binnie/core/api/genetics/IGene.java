// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.genetics;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IChromosomeType;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public interface IGene extends INbtReadable, INbtWritable
{
    IChromosomeType getChromosome();
    
    String getName();
    
    ISpeciesRoot getSpeciesRoot();
    
    IAllele getAllele();
    
    NBTTagCompound getNBTTagCompound();
}
