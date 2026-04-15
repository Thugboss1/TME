// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.block.states.BlockStateTransmitter;

public class TileEntityRestrictiveTransporter extends TileEntityLogisticalTransporter
{
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.RESTRICTIVE_TRANSPORTER;
    }
    
    @Override
    public double getCost() {
        return 1000.0;
    }
    
    @Override
    protected EnumActionResult onConfigure(final EntityPlayer player, final int part, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
}
