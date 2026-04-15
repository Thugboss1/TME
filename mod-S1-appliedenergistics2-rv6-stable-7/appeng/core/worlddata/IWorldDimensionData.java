// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import javax.annotation.Nullable;
import net.minecraft.network.NetworkManager;
import appeng.api.util.WorldCoord;

public interface IWorldDimensionData
{
    void addStorageCell(final int p0);
    
    WorldCoord getStoredSize(final int p0);
    
    void setStoredSize(final int p0, final int p1, final int p2, final int p3);
    
    void sendToPlayer(@Nullable final NetworkManager p0);
}
