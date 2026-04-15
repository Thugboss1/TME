// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.xalcon.energyconverters.EnergyConverters;
import net.xalcon.energyconverters.common.init.ModBlocks;
import net.minecraft.util.EnumFacing;
import java.lang.ref.WeakReference;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityConverterBase extends TileEntity
{
    private WeakReference<TileEntityEnergyBridge> cachedEnergyBridge;
    
    public TileEntityConverterBase() {
        this.cachedEnergyBridge = new WeakReference<TileEntityEnergyBridge>(null);
    }
    
    TileEntityEnergyBridge getEnergyBridge() {
        TileEntityEnergyBridge energyBridge = this.cachedEnergyBridge.get();
        if (energyBridge == null || energyBridge.func_145837_r()) {
            energyBridge = null;
            for (final EnumFacing direction : EnumFacing.field_82609_l) {
                final BlockPos pos = this.field_174879_c.func_177972_a(direction);
                final IBlockState blockState = this.func_145831_w().func_180495_p(pos);
                if (blockState.func_177230_c() == ModBlocks.getEnergyBridge()) {
                    final TileEntity te = this.func_145831_w().func_175625_s(pos);
                    if (te == null || !(te instanceof TileEntityEnergyBridge)) {
                        EnergyConverters.Log.error("Expected TileEntityEnergyBridge @ " + pos + " but found " + te + ". Try replacing the affected block");
                    }
                    else if (!te.func_145837_r()) {
                        energyBridge = (TileEntityEnergyBridge)te;
                        this.cachedEnergyBridge = new WeakReference<TileEntityEnergyBridge>(energyBridge);
                    }
                }
            }
        }
        return energyBridge;
    }
}
