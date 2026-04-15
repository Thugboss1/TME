// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.api;

import net.minecraft.util.EnumFacing;

public interface IEnergyHandler extends IEnergyConnection
{
    int getEnergyStored(final EnumFacing p0);
    
    int getMaxEnergyStored(final EnumFacing p0);
}
