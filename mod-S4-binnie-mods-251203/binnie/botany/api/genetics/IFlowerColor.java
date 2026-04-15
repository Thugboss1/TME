// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IAlleleInteger;

public interface IFlowerColor
{
    int getColor(final boolean p0);
    
    IAlleleInteger getAllele();
    
    int getID();
    
    String getColorName();
}
