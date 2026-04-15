// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.items.ItemIEShield;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageMagnetEquip implements IMessage
{
    int fetchSlot;
    
    public MessageMagnetEquip(final int fetch) {
        this.fetchSlot = fetch;
    }
    
    public MessageMagnetEquip() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.fetchSlot = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.fetchSlot);
    }
    
    public static class Handler implements IMessageHandler<MessageMagnetEquip, IMessage>
    {
        public IMessage onMessage(final MessageMagnetEquip message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                final ItemStack held = player.func_184586_b(EnumHand.OFF_HAND);
                if (message.fetchSlot >= 0) {
                    final ItemStack s = (ItemStack)player.field_71071_by.field_70462_a.get(message.fetchSlot);
                    if (!s.func_190926_b() && s.func_77973_b() instanceof ItemIEShield && ((ItemIEShield)s.func_77973_b()).getUpgrades(s).func_74767_n("magnet")) {
                        ((ItemIEShield)s.func_77973_b()).getUpgrades(s).func_74768_a("prevSlot", message.fetchSlot);
                        player.field_71071_by.field_70462_a.set(message.fetchSlot, (Object)held);
                        player.func_184611_a(EnumHand.OFF_HAND, s);
                    }
                }
                else {
                    final int prevSlot = ((ItemIEShield)held.func_77973_b()).getUpgrades(held).func_74762_e("prevSlot");
                    final ItemStack s2 = (ItemStack)player.field_71071_by.field_70462_a.get(prevSlot);
                    player.field_71071_by.field_70462_a.set(prevSlot, (Object)held);
                    player.func_184611_a(EnumHand.OFF_HAND, s2);
                    ((ItemIEShield)held.func_77973_b()).getUpgrades(held).func_82580_o("prevSlot");
                }
                return;
            });
            return null;
        }
    }
}
