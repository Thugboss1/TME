// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;

public class PacketChangeItemFilter extends TrashCanPacket<PacketChangeItemFilter>
{
    private int filterSlot;
    private ItemStack stack;
    
    public PacketChangeItemFilter(final BlockPos pos, final int filterSlot, final ItemStack stack) {
        super(pos);
        this.filterSlot = filterSlot;
        this.stack = stack;
    }
    
    public PacketChangeItemFilter() {
    }
    
    @Override
    public void encode(final ByteBuf buffer) {
        super.encode(buffer);
        buffer.writeInt(this.filterSlot);
        ByteBufUtils.writeItemStack(buffer, this.stack);
    }
    
    @Override
    protected void decodeBuffer(final ByteBuf buffer) {
        super.decodeBuffer(buffer);
        this.filterSlot = buffer.readInt();
        this.stack = ByteBufUtils.readItemStack(buffer);
    }
    
    @Override
    protected void handle(final PacketChangeItemFilter message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.items) {
            tile.itemFilter.set(this.filterSlot, this.stack);
            tile.dataChanged();
        }
    }
}
