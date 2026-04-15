// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IAlleleInteger;

public class AlleleInteger extends AlleleCategorized implements IAlleleInteger
{
    private final int value;
    
    public AlleleInteger(final String modId, final String category, final String name, final int value, final boolean isDominant) {
        super(modId, category, name, isDominant);
        this.value = value;
    }
    
    @Override
    public int getValue() {
        return this.value;
    }
}
