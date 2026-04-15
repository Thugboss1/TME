// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;

public class PacketToggleEnergyLimit extends TrashCanPacket<PacketToggleEnergyLimit>
{
    public PacketToggleEnergyLimit(final BlockPos pos) {
        super(pos);
    }
    
    public PacketToggleEnergyLimit() {
    }
    
    @Override
    protected void handle(final PacketToggleEnergyLimit message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.energy) {
            tile.useEnergyLimit = !tile.useEnergyLimit;
            tile.dataChanged();
        }
    }
}
