// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IMutation;

public interface ITreeMutation extends IMutation
{
    ITreeRoot getRoot();
    
    float getChance(final World p0, final BlockPos p1, final IAlleleTreeSpecies p2, final IAlleleTreeSpecies p3, final ITreeGenome p4, final ITreeGenome p5);
}
