// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityWardedInventory
{
    @CapabilityInject(IWardedInventory.class)
    public static Capability<IWardedInventory> WARDED_INVENTORY;
    
    private CapabilityWardedInventory() {
    }
    
    static {
        CapabilityWardedInventory.WARDED_INVENTORY = null;
    }
}
