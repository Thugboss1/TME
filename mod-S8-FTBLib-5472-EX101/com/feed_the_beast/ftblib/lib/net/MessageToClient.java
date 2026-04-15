// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.ChannelFutureListener;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraftforge.fml.relauncher.Side;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import net.minecraft.entity.player.EntityPlayerMP;

public abstract class MessageToClient extends MessageBase
{
    public final void sendTo(final EntityPlayerMP player) {
        if (ServerUtils.isFake(player)) {
            return;
        }
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.SERVER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public final void sendTo(final Iterable<EntityPlayerMP> players) {
        for (final EntityPlayerMP playerMP : players) {
            this.sendTo(playerMP);
        }
    }
    
    public final void sendToAll() {
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.SERVER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALL);
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public final void sendToDimension(final int dim) {
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.SERVER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.DIMENSION);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)dim);
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public final void sendToAllAround(final int dim, final BlockPos pos, final double range) {
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.SERVER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)new NetworkRegistry.TargetPoint(dim, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, range));
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public final void sendToAllTracking(final NetworkRegistry.TargetPoint pos) {
        final FMLEmbeddedChannel channel = this.getWrapper().getChannel(Side.SERVER);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TRACKING_POINT);
        channel.attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)pos);
        channel.writeAndFlush((Object)this).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public final void sendToAllTracking(final int dim, final double x, final double y, final double z) {
        this.sendToAllTracking(new NetworkRegistry.TargetPoint(dim, x, y, z, 0.0));
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
    }
}
