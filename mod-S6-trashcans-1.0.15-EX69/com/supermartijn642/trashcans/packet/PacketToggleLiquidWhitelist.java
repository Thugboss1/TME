// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;

public class PacketToggleLiquidWhitelist extends TrashCanPacket<PacketToggleLiquidWhitelist>
{
    public PacketToggleLiquidWhitelist(final BlockPos pos) {
        super(pos);
    }
    
    public PacketToggleLiquidWhitelist() {
    }
    
    @Override
    protected void handle(final PacketToggleLiquidWhitelist message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.liquids) {
            tile.liquidFilterWhitelist = !tile.liquidFilterWhitelist;
            tile.dataChanged();
        }
    }
}
