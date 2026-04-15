// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageRevolverRotate implements IMessage
{
    boolean forward;
    
    public MessageRevolverRotate(final boolean forward) {
        this.forward = forward;
    }
    
    public MessageRevolverRotate() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.forward = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.forward);
    }
    
    public static class Handler implements IMessageHandler<MessageRevolverRotate, IMessage>
    {
        public IMessage onMessage(final MessageRevolverRotate message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                final ItemStack equipped = player.func_184614_ca();
                if (equipped.func_77973_b() instanceof ItemRevolver) {
                    ((ItemRevolver)equipped.func_77973_b()).rotateCylinder(equipped, (EntityPlayer)player, message.forward);
                }
                return;
            });
            return null;
        }
    }
}
