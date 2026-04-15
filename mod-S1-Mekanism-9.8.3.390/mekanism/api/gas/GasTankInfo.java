// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import javax.annotation.Nullable;

public interface GasTankInfo
{
    @Nullable
    GasStack getGas();
    
    int getStored();
    
    int getMaxGas();
}
