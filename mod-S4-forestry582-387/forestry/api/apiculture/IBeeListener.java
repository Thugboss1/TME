// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IIndividual;

public interface IBeeListener
{
    void wearOutEquipment(final int p0);
    
    void onQueenDeath();
    
    boolean onPollenRetrieved(final IIndividual p0);
}
