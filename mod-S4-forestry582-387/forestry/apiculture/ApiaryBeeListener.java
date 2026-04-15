// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.apiculture.inventory.IApiaryInventory;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.DefaultBeeListener;

public class ApiaryBeeListener extends DefaultBeeListener
{
    private final IApiary apiary;
    
    public ApiaryBeeListener(final IApiary apiary) {
        this.apiary = apiary;
    }
    
    @Override
    public void wearOutEquipment(final int amount) {
        final IApiaryInventory apiaryInventory = this.apiary.getApiaryInventory();
        apiaryInventory.wearOutFrames(this.apiary, amount);
    }
}
