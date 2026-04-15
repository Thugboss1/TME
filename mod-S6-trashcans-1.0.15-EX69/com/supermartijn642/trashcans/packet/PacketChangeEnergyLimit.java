// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;

public class PacketChangeEnergyLimit extends TrashCanPacket<PacketChangeEnergyLimit>
{
    private int amount;
    
    public PacketChangeEnergyLimit(final BlockPos pos, final int amount) {
        super(pos);
        this.amount = amount;
    }
    
    public PacketChangeEnergyLimit() {
    }
    
    @Override
    public void encode(final ByteBuf buffer) {
        super.encode(buffer);
        buffer.writeInt(this.amount);
    }
    
    @Override
    protected void decodeBuffer(final ByteBuf buffer) {
        super.decodeBuffer(buffer);
        this.amount = buffer.readInt();
    }
    
    @Override
    protected void handle(final PacketChangeEnergyLimit message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.energy && Math.abs(this.amount) >= 1 && Math.abs(this.amount) <= 10000) {
            final int amount = (tile.energyLimit == 1 && this.amount > 1) ? this.amount : (tile.energyLimit + this.amount);
            final int limit = Math.min(Math.max(amount, 1), 10000000);
            if (tile.energyLimit != limit) {
                tile.energyLimit = limit;
                tile.dataChanged();
            }
        }
    }
}
