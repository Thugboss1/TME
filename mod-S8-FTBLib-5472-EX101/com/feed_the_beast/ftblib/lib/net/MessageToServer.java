// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.ChannelFutureListener;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraftforge.fml.relauncher.Side;

public abstract class MessageToServer extends MessageBase
{
    public final void sendToServer() {
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.CLIENT);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public void onMessage(final EntityPlayerMP player) {
    }
}
