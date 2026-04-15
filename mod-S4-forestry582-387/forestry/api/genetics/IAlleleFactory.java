// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.util.math.Vec3i;

public interface IAlleleFactory
{
    IAlleleFloat createFloat(final String p0, final String p1, final String p2, final float p3, final boolean p4, final IChromosomeType... p5);
    
    IAlleleArea createArea(final String p0, final String p1, final String p2, final Vec3i p3, final boolean p4, final IChromosomeType... p5);
    
    IAlleleInteger createInteger(final String p0, final String p1, final String p2, final int p3, final boolean p4, final IChromosomeType... p5);
    
    IAlleleBoolean createBoolean(final String p0, final String p1, final boolean p2, final boolean p3, final IChromosomeType... p4);
    
    IAlleleFlowers createFlowers(final String p0, final String p1, final String p2, final IFlowerProvider p3, final boolean p4, final IChromosomeType... p5);
}
