// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import appeng.api.util.AECableType;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import appeng.api.util.AEPartLocation;

public interface IGridHost
{
    @Nullable
    IGridNode getGridNode(@Nonnull final AEPartLocation p0);
    
    @Nonnull
    AECableType getCableConnectionType(@Nonnull final AEPartLocation p0);
    
    void securityBreak();
}
