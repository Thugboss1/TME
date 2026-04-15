// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IAlleleFloat;

public class AlleleFloat extends AlleleCategorized implements IAlleleFloat
{
    private final float value;
    
    public AlleleFloat(final String modId, final String category, final String valueName, final float value, final boolean isDominant) {
        super(modId, category, valueName, isDominant);
        this.value = value;
    }
    
    @Override
    public float getValue() {
        return this.value;
    }
}
