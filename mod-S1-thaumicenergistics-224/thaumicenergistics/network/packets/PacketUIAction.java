// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import thaumicenergistics.container.ContainerBase;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import appeng.api.storage.IStorageChannel;
import java.io.IOException;
import thaumicenergistics.util.ThELog;
import appeng.api.AEApi;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.container.ActionType;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketUIAction implements IMessage
{
    public ActionType action;
    public IAEStack requestedStack;
    
    public PacketUIAction() {
    }
    
    public PacketUIAction(final ActionType action) {
        this.action = action;
    }
    
    public PacketUIAction(final ActionType action, final IAEStack stack) {
        this(action);
        this.requestedStack = stack;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.action = ActionType.values()[buf.readByte()];
        if (buf.readableBytes() > 0) {
            final String channelClass = ByteBufUtils.readUTF8String(buf);
            AEApi.instance().storage().storageChannels().forEach(channel -> {
                if (channel.getClass().getSimpleName().equalsIgnoreCase(channelClass)) {
                    try {
                        this.requestedStack = channel.readFromPacket(buf);
                    }
                    catch (final Throwable ignored) {
                        ThELog.error("Failed to read stack from packet, {}", channel.getClass().getSimpleName());
                    }
                }
            });
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.action.ordinal());
        try {
            if (this.requestedStack != null) {
                ByteBufUtils.writeUTF8String(buf, this.requestedStack.getChannel().getClass().getSimpleName());
                this.requestedStack.writeToPacket(buf);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static class Handler implements IMessageHandler<PacketUIAction, IMessage>
    {
        public IMessage onMessage(final PacketUIAction message, final MessageContext ctx) {
            final NetHandlerPlayServer handler = ctx.getServerHandler();
            final EntityPlayerMP player = handler.field_147369_b;
            final IThreadListener thread = (IThreadListener)player.field_70170_p;
            thread.func_152344_a(() -> {
                if (player.field_71070_bA instanceof ContainerBase) {
                    ((ContainerBase)player.field_71070_bA).onAction(player, message);
                }
                return;
            });
            return null;
        }
    }
}
