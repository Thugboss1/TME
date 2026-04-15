// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketInvHeldUpdate implements IMessage
{
    public ItemStack stack;
    
    public PacketInvHeldUpdate() {
    }
    
    public PacketInvHeldUpdate(final ItemStack stack) {
        this.stack = stack;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.stack = ByteBufUtils.readItemStack(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeItemStack(buf, this.stack);
    }
    
    public static class Handler implements IMessageHandler<PacketInvHeldUpdate, IMessage>
    {
        public IMessage onMessage(final PacketInvHeldUpdate message, final MessageContext ctx) {
            Minecraft.func_71410_x().field_71439_g.field_71071_by.func_70437_b((message.stack != null) ? message.stack : ItemStack.field_190927_a);
            return null;
        }
    }
}
