// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.awt.Color;
import javax.annotation.Nullable;
import forestry.api.genetics.IClassification;

public interface ITreeFactory
{
    IAlleleTreeSpeciesBuilder createSpecies(final String p0, final String p1, final String p2, final String p3, final boolean p4, final IClassification p5, final String p6, final String p7, final ILeafSpriteProvider p8, final IGermlingModelProvider p9, final IWoodProvider p10, final ITreeGenerator p11, @Nullable final ILeafProvider p12);
    
    @Deprecated
    IAlleleTreeSpeciesBuilder createSpecies(final String p0, final String p1, final String p2, final String p3, final boolean p4, final IClassification p5, final String p6, final String p7, final ILeafSpriteProvider p8, final IGermlingModelProvider p9, final IWoodProvider p10, final ITreeGenerator p11);
    
    ILeafSpriteProvider getLeafIconProvider(final EnumLeafType p0, final Color p1, final Color p2);
}
