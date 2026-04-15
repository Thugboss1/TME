// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.genetics.IIndividual;
import java.util.Iterator;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeListener;

public class BeeHousingListener implements IBeeListener
{
    private final IBeeHousing beeHousing;
    
    public BeeHousingListener(final IBeeHousing beeHousing) {
        this.beeHousing = beeHousing;
    }
    
    @Override
    public void wearOutEquipment(final int amount) {
        for (final IBeeListener beeListener : this.beeHousing.getBeeListeners()) {
            beeListener.wearOutEquipment(amount);
        }
    }
    
    @Override
    public void onQueenDeath() {
        for (final IBeeListener beeListener : this.beeHousing.getBeeListeners()) {
            beeListener.onQueenDeath();
        }
    }
    
    @Override
    public boolean onPollenRetrieved(final IIndividual pollen) {
        for (final IBeeListener beeListener : this.beeHousing.getBeeListeners()) {
            if (beeListener.onPollenRetrieved(pollen)) {
                return true;
            }
        }
        return false;
    }
}
