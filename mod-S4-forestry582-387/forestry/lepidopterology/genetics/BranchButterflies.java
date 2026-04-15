// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import java.util.Locale;
import forestry.core.genetics.Branch;

public class BranchButterflies extends Branch
{
    public BranchButterflies(final String scientific) {
        super("moth." + scientific.toLowerCase(Locale.ENGLISH), scientific);
    }
}
