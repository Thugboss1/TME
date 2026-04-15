// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IClassification;

public class Branch extends Classification
{
    public Branch(final String uid, final String scientific) {
        super(IClassification.EnumClassLevel.GENUS, uid, scientific);
    }
}
