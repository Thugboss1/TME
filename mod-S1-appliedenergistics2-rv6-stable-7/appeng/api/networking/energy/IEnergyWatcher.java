// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import javax.annotation.Nonnegative;

public interface IEnergyWatcher
{
    boolean add(@Nonnegative final double p0);
    
    boolean remove(@Nonnegative final double p0);
    
    void reset();
}
