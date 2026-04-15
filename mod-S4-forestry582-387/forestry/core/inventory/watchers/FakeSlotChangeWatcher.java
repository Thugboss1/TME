// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.watchers;

import net.minecraft.inventory.IInventory;

public class FakeSlotChangeWatcher implements ISlotChangeWatcher
{
    public static final FakeSlotChangeWatcher instance;
    
    private FakeSlotChangeWatcher() {
    }
    
    @Override
    public void onSlotChanged(final IInventory inventory, final int slot) {
    }
    
    static {
        instance = new FakeSlotChangeWatcher();
    }
}
