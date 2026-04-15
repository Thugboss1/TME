// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.api;

import net.minecraft.util.EnumFacing;

public interface IEnergyReceiver extends IEnergyHandler
{
    int receiveEnergy(final EnumFacing p0, final int p1, final boolean p2);
}
