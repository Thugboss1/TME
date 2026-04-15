// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network.packet;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import thelm.packagedauto.slot.SlotFalseCopy;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketSetItemStack implements ISelfHandleMessage<IMessage>
{
    private short containerSlot;
    private ItemStack stack;
    
    public PacketSetItemStack() {
    }
    
    public PacketSetItemStack(final short containerSlot, final ItemStack stack) {
        this.containerSlot = containerSlot;
        this.stack = stack;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeShort((int)this.containerSlot);
        ByteBufUtils.writeItemStack(buf, this.stack);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.containerSlot = buf.readShort();
        this.stack = ByteBufUtils.readItemStack(buf);
    }
    
    @Override
    public IMessage onMessage(final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        final WorldServer world = player.func_71121_q();
        world.func_152344_a(() -> {
            final Container container = player.field_71070_bA;
            if (container != null && this.containerSlot >= 0 && this.containerSlot < container.field_75151_b.size()) {
                final Slot slot = container.func_75139_a((int)this.containerSlot);
                if (slot instanceof SlotFalseCopy) {
                    final IInventory inventory = ((SlotFalseCopy)slot).inventory;
                    inventory.func_70299_a(slot.getSlotIndex(), this.stack);
                }
            }
            return;
        });
        return null;
    }
}
