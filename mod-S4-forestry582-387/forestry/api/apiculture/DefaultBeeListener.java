// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IIndividual;

public class DefaultBeeListener implements IBeeListener
{
    @Override
    public void wearOutEquipment(final int amount) {
    }
    
    @Override
    public void onQueenDeath() {
    }
    
    @Override
    public boolean onPollenRetrieved(final IIndividual pollen) {
        return false;
    }
}
