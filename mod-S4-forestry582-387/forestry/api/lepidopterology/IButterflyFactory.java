// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import java.awt.Color;
import forestry.api.genetics.IClassification;

public interface IButterflyFactory
{
    IAlleleButterflySpeciesBuilder createSpecies(final String p0, final String p1, final String p2, final String p3, final String p4, final String p5, final boolean p6, final IClassification p7, final String p8, final Color p9);
}
