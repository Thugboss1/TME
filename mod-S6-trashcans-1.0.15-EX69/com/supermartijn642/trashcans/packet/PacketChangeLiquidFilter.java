// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import com.supermartijn642.trashcans.filter.ItemFilter;

public class PacketChangeLiquidFilter extends TrashCanPacket<PacketChangeLiquidFilter>
{
    private int filterSlot;
    private ItemFilter filter;
    
    public PacketChangeLiquidFilter(final BlockPos pos, final int filterSlot, final ItemFilter filter) {
        super(pos);
        this.filterSlot = filterSlot;
        this.filter = filter;
    }
    
    public PacketChangeLiquidFilter() {
    }
    
    @Override
    public void encode(final ByteBuf buffer) {
        super.encode(buffer);
        buffer.writeInt(this.filterSlot);
        ByteBufUtils.writeTag(buffer, LiquidTrashCanFilters.write(this.filter));
    }
    
    @Override
    protected void decodeBuffer(final ByteBuf buffer) {
        super.decodeBuffer(buffer);
        this.filterSlot = buffer.readInt();
        this.filter = LiquidTrashCanFilters.read(ByteBufUtils.readTag(buffer));
    }
    
    @Override
    protected void handle(final PacketChangeLiquidFilter message, final EntityPlayer player, final World world, final TrashCanTile tile) {
        if (tile.liquids) {
            tile.liquidFilter.set(this.filterSlot, this.filter);
            tile.dataChanged();
        }
    }
}
