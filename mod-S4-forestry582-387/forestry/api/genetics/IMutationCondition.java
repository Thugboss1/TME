// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.climate.IClimateProvider;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IMutationCondition
{
    float getChance(final World p0, final BlockPos p1, final IAllele p2, final IAllele p3, final IGenome p4, final IGenome p5, final IClimateProvider p6);
    
    String getDescription();
}
