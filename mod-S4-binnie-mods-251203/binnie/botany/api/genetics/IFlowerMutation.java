// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IMutation;

public interface IFlowerMutation extends IMutation
{
    IFlowerRoot getRoot();
    
    float getChance(final World p0, final BlockPos p1, final IAlleleFlowerSpecies p2, final IAlleleFlowerSpecies p3, final IFlowerGenome p4, final IFlowerGenome p5);
}
