// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.network.PacketBuffer;
import mezz.jei.network.PacketIdServer;
import mezz.jei.network.IPacketId;
import net.minecraft.item.ItemStack;

public class PacketDeletePlayerItem extends PacketJei
{
    private final ItemStack itemStack;
    
    public PacketDeletePlayerItem(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    @Override
    public IPacketId getPacketId() {
        return PacketIdServer.DELETE_ITEM;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
        final int itemId = Item.func_150891_b(this.itemStack.func_77973_b());
        buf.writeShort(itemId);
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) {
        final int itemId = buf.readShort();
        final Item item = Item.func_150899_d(itemId);
        final ItemStack playerItem = player.field_71071_by.func_70445_o();
        if (!playerItem.func_190926_b() && playerItem.func_77973_b() == item) {
            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
        }
    }
}
