// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.common.network;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import org.rhino.fpg.common.network.message.MessageAlert;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkManager
{
    private SimpleNetworkWrapper channel;
    
    public void initialize() {
        (this.channel = NetworkRegistry.INSTANCE.newSimpleChannel("fpg")).registerMessage((IMessageHandler)createSyncHandler((net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<IMessage, IMessage>)this::handleAlert), (Class)MessageAlert.class, 0, Side.SERVER);
    }
    
    public SimpleNetworkWrapper getChannel() {
        return this.channel;
    }
    
    public IMessage handleAlert(final MessageAlert message, final MessageContext ctx) {
        return null;
    }
    
    private static <T extends IMessage> IMessageHandler<T, IMessage> createSyncHandler(final IMessageHandler<T, IMessage> handler) {
        return (IMessageHandler<T, IMessage>)new IMessageHandler<T, IMessage>() {
            public IMessage onMessage(final T message, final MessageContext ctx) {
                if (ctx.side == Side.CLIENT) {
                    this.onClientMessage(message, ctx);
                }
                else if (ctx.getServerHandler().field_147369_b != null && ctx.getServerHandler().field_147369_b.func_71121_q() != null) {
                    this.onServerMessage(message, ctx);
                }
                return null;
            }
            
            @SideOnly(Side.CLIENT)
            private void onClientMessage(final T message, final MessageContext ctx) {
                Minecraft.func_71410_x().func_152344_a(() -> this.invoke(message, ctx));
            }
            
            @SideOnly(Side.SERVER)
            private void onServerMessage(final T message, final MessageContext ctx) {
                ctx.getServerHandler().field_147369_b.func_71121_q().func_152344_a(() -> this.invoke(message, ctx));
            }
            
            private void invoke(final T message, final MessageContext ctx) {
                handler.onMessage((IMessage)message, ctx);
            }
        };
    }
}
