// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.items;

import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;

public interface IGeneSample
{
    ISpeciesRoot root();
    
    int chromosome();
    
    IAllele allele();
    
    String getLocalizedName();
}
