// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.DatabaseMode;
import javax.annotation.Nullable;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IMutation;
import forestry.api.gui.style.ITextStyle;
import java.util.function.Function;
import forestry.api.genetics.IAllele;
import java.util.function.BiFunction;
import forestry.api.genetics.IChromosomeType;

public interface IDatabaseElement extends IElementLayout
{
    void addLine(final String p0, final IChromosomeType p1);
    
     <A extends IAllele> void addLine(final String p0, final BiFunction<A, Boolean, String> p1, final IChromosomeType p2);
    
     <A extends IAllele> void addLine(final String p0, final BiFunction<A, Boolean, String> p1, final IChromosomeType p2, final boolean p3);
    
    void addLine(final String p0, final Function<Boolean, String> p1, final IChromosomeType p2);
    
    void addLine(final String p0, final String p1, final ITextStyle p2, final ITextStyle p3);
    
    void addLine(final String p0, final String p1, final boolean p2);
    
    void addLine(final String p0, final Function<Boolean, String> p1, final boolean p2);
    
    void addFertilityLine(final String p0, final IChromosomeType p1, final int p2);
    
    void addToleranceLine(final IChromosomeType p0);
    
    void addMutation(final int p0, final int p1, final int p2, final int p3, final IMutation p4, final IAllele p5, final IBreedingTracker p6);
    
    void addMutationResultant(final int p0, final int p1, final int p2, final int p3, final IMutation p4, final IBreedingTracker p5);
    
    void addSpeciesLine(final String p0, @Nullable final String p1, final IChromosomeType p2);
    
    void init(final DatabaseMode p0, final IIndividual p1, final int p2, final int p3);
    
    @Nullable
    IIndividual getIndividual();
    
    IGenome getGenome();
}
