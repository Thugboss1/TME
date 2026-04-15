// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.watchers;

import net.minecraft.entity.player.EntityPlayer;

public class FakeSlotPickupWatcher implements ISlotPickupWatcher
{
    public static final FakeSlotPickupWatcher instance;
    
    private FakeSlotPickupWatcher() {
    }
    
    @Override
    public void onTake(final int slotIndex, final EntityPlayer player) {
    }
    
    static {
        instance = new FakeSlotPickupWatcher();
    }
}
