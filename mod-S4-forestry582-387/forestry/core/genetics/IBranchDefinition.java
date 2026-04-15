// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IClassification;
import forestry.api.genetics.IAllele;

public interface IBranchDefinition
{
    IAllele[] getTemplate();
    
    IClassification getBranch();
}
