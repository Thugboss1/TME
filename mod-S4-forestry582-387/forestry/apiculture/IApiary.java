// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.apiculture.inventory.IApiaryInventory;
import forestry.api.apiculture.IBeeHousing;

public interface IApiary extends IBeeHousing
{
    IApiaryInventory getApiaryInventory();
}
