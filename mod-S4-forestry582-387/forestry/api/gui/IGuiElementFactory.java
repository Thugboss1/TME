// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAlleleInteger;
import javax.annotation.Nullable;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IMutation;
import forestry.api.gui.style.ITextStyle;
import forestry.api.genetics.IGeneticAnalyzer;
import forestry.api.genetics.IGeneticAnalyzerProvider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IGuiElementFactory
{
    IGeneticAnalyzer createAnalyzer(final IWindowElement p0, final int p1, final int p2, final boolean p3, final IGeneticAnalyzerProvider p4);
    
    int getColorCoding(final boolean p0);
    
    ITextStyle getStateStyle(final boolean p0);
    
    ITextStyle getGuiStyle();
    
    @Nullable
    IGuiElement createMutation(final int p0, final int p1, final int p2, final int p3, final IMutation p4, final IAllele p5, final IBreedingTracker p6);
    
    @Nullable
    IGuiElement createMutationResultant(final int p0, final int p1, final int p2, final int p3, final IMutation p4, final IBreedingTracker p5);
    
    IGuiElement createFertilityInfo(final IAlleleInteger p0, final int p1);
    
    IGuiElement createToleranceInfo(final IAlleleTolerance p0, final IAlleleSpecies p1, final String p2);
    
    IGuiElement createToleranceInfo(final IAlleleTolerance p0);
    
    IElementLayout createHorizontal(final int p0, final int p1, final int p2);
    
    IElementLayout createVertical(final int p0, final int p1, final int p2);
    
    IElementGroup createPane(final int p0, final int p1, final int p2, final int p3);
}
