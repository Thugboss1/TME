// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics.alleles;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.IEffectData;
import forestry.api.arboriculture.IAlleleLeafEffect;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleLeafEffect extends AlleleCategorized implements IAlleleLeafEffect
{
    protected AlleleLeafEffect(final String valueName, final boolean isDominant) {
        super("forestry", "leaves", valueName, isDominant);
    }
    
    @Override
    public boolean isCombinable() {
        return true;
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        return storedData;
    }
    
    @Override
    public IEffectData doEffect(final ITreeGenome genome, final IEffectData storedData, final World world, final BlockPos pos) {
        return storedData;
    }
}
