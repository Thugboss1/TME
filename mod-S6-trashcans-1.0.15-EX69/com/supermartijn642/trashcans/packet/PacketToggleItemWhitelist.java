// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;

public class PacketToggleItemWhitelist extends TrashCanPacket<PacketToggleItemWhitelist>
{
    public PacketToggleItemWhitelist(final BlockPos pos) {
        super(pos);
    }
    
    public PacketToggleItemWhitelist() {
    }
    
    @Override
    protected void handle(final PacketToggleItemWhitelist message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.items) {
            tile.itemFilterWhitelist = !tile.itemFilterWhitelist;
            tile.dataChanged();
        }
    }
}
