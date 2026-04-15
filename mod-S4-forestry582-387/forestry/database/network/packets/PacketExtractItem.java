// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.network.packets;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import forestry.database.gui.ContainerDatabase;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketExtractItem extends ForestryPacket implements IForestryPacketServer
{
    public static final int HALF = 1;
    public static final int SHIFT = 2;
    public static final int CLONE = 4;
    private final int invIndex;
    private final byte flags;
    
    public PacketExtractItem(final int invIndex, final byte flags) {
        this.invIndex = invIndex;
        this.flags = flags;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeInt(this.invIndex);
        data.writeByte((int)this.flags);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.EXTRACT_ITEM;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final int invIndex = data.readInt();
            final byte flags = data.readByte();
            if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                return;
            }
            final Container container = player.field_71070_bA;
            if (!(container instanceof ContainerDatabase)) {
                return;
            }
            final IItemHandler itemHandler = ((ContainerDatabase)container).getItemHandler();
            if (itemHandler == null) {
                return;
            }
            final ItemStack itemStack = itemHandler.extractItem(invIndex, 64, true);
            if (itemStack.func_190926_b()) {
                return;
            }
            final int maxItemCount = itemStack.func_77973_b().getItemStackLimit(itemStack.func_77946_l());
            final int itemCount = itemStack.func_190916_E();
            if ((flags & 0x4) == 0x4) {
                final ItemStack extracted = itemStack.func_77946_l();
                extracted.func_190920_e(maxItemCount);
                player.field_71071_by.func_70437_b(extracted);
                if (container instanceof ContainerDatabase) {
                    ((ContainerDatabase)container).sendContainerToListeners();
                }
                return;
            }
            int count = 64;
            if ((flags & 0x1) == 0x1 && itemCount > 1) {
                count = itemCount / 2;
            }
            count = Math.min(count, maxItemCount);
            ItemStack extracted2 = itemHandler.extractItem(invIndex, count, true);
            if (!extracted2.func_190926_b()) {
                if ((flags & 0x2) == 0x2) {
                    final IItemHandler playerInv = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                    final ItemStack remaining = ItemHandlerHelper.insertItem(playerInv, extracted2, true);
                    if (remaining.func_190926_b()) {
                        extracted2 = itemHandler.extractItem(invIndex, count, false);
                        ItemHandlerHelper.insertItem(playerInv, extracted2, false);
                    }
                }
                else {
                    extracted2 = itemHandler.extractItem(invIndex, count, false);
                    player.field_71071_by.func_70437_b(extracted2);
                    player.func_71113_k();
                }
                if (container instanceof ContainerDatabase) {
                    ((ContainerDatabase)container).sendContainerToListeners();
                }
            }
        }
    }
}
