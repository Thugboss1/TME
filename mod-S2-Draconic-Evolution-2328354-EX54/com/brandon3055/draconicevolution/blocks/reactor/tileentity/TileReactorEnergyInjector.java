// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor.tileentity;

import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileReactorEnergyInjector extends TileReactorComponent implements IEnergyReceiver, IMovableStructure
{
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (simulate) {
            return maxReceive;
        }
        final TileReactorCore core = this.getCachedCore();
        if (core != null) {
            return core.injectEnergy(maxReceive);
        }
        return 0;
    }
}
