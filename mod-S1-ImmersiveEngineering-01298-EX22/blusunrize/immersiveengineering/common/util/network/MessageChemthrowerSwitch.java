// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.items.ItemChemthrower;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageChemthrowerSwitch implements IMessage
{
    boolean forward;
    
    public MessageChemthrowerSwitch(final boolean forward) {
        this.forward = forward;
    }
    
    public MessageChemthrowerSwitch() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.forward = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.forward);
    }
    
    public static class Handler implements IMessageHandler<MessageChemthrowerSwitch, IMessage>
    {
        public IMessage onMessage(final MessageChemthrowerSwitch message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                final ItemStack equipped = player.func_184586_b(EnumHand.MAIN_HAND);
                if (equipped.func_77973_b() instanceof ItemChemthrower && ((ItemChemthrower)equipped.func_77973_b()).getUpgrades(equipped).func_74767_n("multitank")) {
                    ((ItemChemthrower)equipped.func_77973_b()).switchTank(equipped, message.forward);
                }
                return;
            });
            return null;
        }
    }
}
