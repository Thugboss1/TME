// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IAlleleTolerance;

public class AlleleTolerance extends AlleleCategorized implements IAlleleTolerance
{
    private final EnumTolerance value;
    
    public AlleleTolerance(final String modId, final String category, final String name, final EnumTolerance value, final boolean isDominant) {
        super(modId, category, name, isDominant);
        this.value = value;
    }
    
    @Override
    public EnumTolerance getValue() {
        return this.value;
    }
}
