// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityWardedTile
{
    @CapabilityInject(IWardedTile.class)
    public static final Capability<IWardedTile> WARDED_TILE;
    
    private CapabilityWardedTile() {
    }
    
    static {
        WARDED_TILE = null;
    }
}
