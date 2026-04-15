// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.world.World;
import forestry.api.genetics.IMutation;

public interface IButterflyMutation extends IMutation
{
    float getChance(final World p0, final IButterflyNursery p1, final IAllele p2, final IAllele p3, final IGenome p4, final IGenome p5);
}
