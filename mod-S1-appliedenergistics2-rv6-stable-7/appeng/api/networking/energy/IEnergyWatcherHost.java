// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import javax.annotation.Nonnull;

public interface IEnergyWatcherHost
{
    void updateWatcher(@Nonnull final IEnergyWatcher p0);
    
    void onThresholdPass(@Nonnull final IEnergyGrid p0);
}
