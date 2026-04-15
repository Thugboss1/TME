// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.network;

import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.util.Set;
import com.google.common.collect.Sets;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.network.INetHandler;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import gnu.trove.map.TObjectByteMap;
import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.relauncher.Side;
import io.netty.channel.ChannelHandler;
import io.netty.channel.SimpleChannelInboundHandler;

@ChannelHandler.Sharable
public class BNBSimpleChannelHandler extends SimpleChannelInboundHandler<ConsumableMessage>
{
    private final Side side;
    
    public BNBSimpleChannelHandler(final Side side) {
        this.side = side;
    }
    
    protected void channelRead0(final ChannelHandlerContext ctx, final ConsumableMessage message) throws Exception {
        if (message.isConsumed() || NetworkManager.INSTANCE.consumers.isEmpty()) {
            return;
        }
        final TObjectByteMap<Class<? extends ConsumableMessage>> map = NetworkManager.INSTANCE.discriminators.get(this.side);
        if (!map.containsKey((Object)message.getClass())) {
            BNBGamingLib.libInstance.getLog().warn("We received a message with no associated discriminator! Something went wrong during registration!");
            return;
        }
        final BNBMessageContext context = new BNBMessageContext((INetHandler)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get(), this.side);
        final byte disc = map.get((Object)message.getClass());
        final Set<IMessage> returns = Sets.newHashSet();
        for (final MessageConsumer consumer : NetworkManager.INSTANCE.consumers.get(this.side)) {
            returns.add(consumer.consume(message, disc, context));
            if (message.isConsumed()) {
                break;
            }
        }
        if (this.side == Side.CLIENT) {
            for (final IMessage mess : returns) {
                if (mess != null) {
                    NetworkManager.INSTANCE.sendToServer(mess);
                }
            }
        }
        else {
            for (final IMessage mess : returns) {
                if (mess != null) {
                    NetworkManager.INSTANCE.sendToClient(mess, context.getServerHandler().field_147369_b);
                }
            }
        }
    }
}
