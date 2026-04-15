// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.immersiveflux;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public interface IFluxProvider extends IFluxConnection
{
    int extractEnergy(@Nullable final EnumFacing p0, final int p1, final boolean p2);
    
    int getEnergyStored(@Nullable final EnumFacing p0);
    
    int getMaxEnergyStored(@Nullable final EnumFacing p0);
}
