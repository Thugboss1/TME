// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.network.packets;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import forestry.database.gui.ContainerDatabase;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketInsertItem extends ForestryPacket implements IForestryPacketServer
{
    private final boolean single;
    
    public PacketInsertItem(final boolean single) {
        this.single = single;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeBoolean(this.single);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.INSERT_ITEM;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final boolean single = data.readBoolean();
            final Container container = player.field_71070_bA;
            if (!(container instanceof ContainerDatabase)) {
                return;
            }
            final IItemHandler itemHandler = ((ContainerDatabase)container).getItemHandler();
            if (itemHandler == null) {
                return;
            }
            final ItemStack playerStack = player.field_71071_by.func_70445_o();
            final ItemStack itemStack = playerStack.func_77946_l();
            if (single) {
                itemStack.func_190920_e(1);
            }
            final ItemStack remaining = ItemHandlerHelper.insertItemStacked(itemHandler, itemStack, false);
            if (single && remaining.func_190926_b()) {
                playerStack.func_190918_g(1);
                if (playerStack.func_190926_b()) {
                    player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                }
            }
            else {
                player.field_71071_by.func_70437_b(remaining);
            }
            if (container instanceof ContainerDatabase) {
                ((ContainerDatabase)container).sendContainerToListeners();
            }
        }
    }
}
