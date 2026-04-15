// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IAlleleBoolean;

public class AlleleBoolean extends AlleleCategorized implements IAlleleBoolean
{
    private final boolean value;
    
    public AlleleBoolean(final String modId, final String category, final boolean value, final boolean isDominant) {
        super(modId, category, Boolean.toString(value), isDominant);
        this.value = value;
    }
    
    @Override
    public boolean getValue() {
        return this.value;
    }
}
