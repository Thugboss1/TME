// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IClassification;

public interface IBeeFactory
{
    IAlleleBeeSpeciesBuilder createSpecies(final String p0, final String p1, final boolean p2, final String p3, final String p4, final String p5, final IClassification p6, final String p7, final int p8, final int p9);
    
    IClassification createBranch(final String p0, final String p1);
    
    @Deprecated
    IAlleleBeeSpeciesBuilder createSpecies(final String p0, final boolean p1, final String p2, final String p3, final String p4, final IClassification p5, final String p6, final int p7, final int p8);
}
