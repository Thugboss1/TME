// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;

public class AlleleFilter
{
    @Nullable
    public IAllele activeAllele;
    @Nullable
    public IAllele inactiveAllele;
    
    public boolean isValid(final String activeUID, final String inactiveUID) {
        return (this.activeAllele == null || activeUID.equals(this.activeAllele.getUID())) && (this.inactiveAllele == null || inactiveUID.equals(this.inactiveAllele.getUID()));
    }
    
    public boolean isEmpty() {
        return this.activeAllele == null && this.inactiveAllele == null;
    }
}
