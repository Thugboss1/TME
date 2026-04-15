// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IEffectData;
import forestry.api.genetics.IAlleleEffect;

public interface IAlleleLeafEffect extends IAlleleEffect
{
    IEffectData doEffect(final ITreeGenome p0, final IEffectData p1, final World p2, final BlockPos p3);
}
