// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor.tileentity;

import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import cofh.redstoneflux.api.IEnergyProvider;

public class TileReactorStabilizer extends TileReactorComponent implements IEnergyProvider, IMovableStructure
{
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final TileReactorCore tile = this.getCachedCore();
        if (tile != null && tile.reactorState.value == TileReactorCore.ReactorState.RUNNING) {
            final TileEntity output = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(((EnumFacing)this.facing.value).func_176734_d()));
            if (output != null && EnergyHelper.canReceiveEnergy(output, (EnumFacing)this.facing.value)) {
                final int sent = EnergyHelper.insertEnergy(output, tile.saturation.value, (EnumFacing)this.facing.value, false);
                final ManagedInt saturation = tile.saturation;
                saturation.value -= sent;
            }
        }
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return 0;
    }
}
