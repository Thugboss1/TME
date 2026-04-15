// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;

public interface IGasHandler
{
    public static final GasTankInfo[] NONE = new GasTankInfo[0];
    
    int receiveGas(final EnumFacing p0, final GasStack p1, final boolean p2);
    
    GasStack drawGas(final EnumFacing p0, final int p1, final boolean p2);
    
    boolean canReceiveGas(final EnumFacing p0, final Gas p1);
    
    boolean canDrawGas(final EnumFacing p0, final Gas p1);
    
    @Nonnull
    default GasTankInfo[] getTankInfo() {
        return IGasHandler.NONE;
    }
}
