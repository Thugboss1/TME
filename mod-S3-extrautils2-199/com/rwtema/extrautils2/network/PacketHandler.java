// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Throwables;
import net.minecraftforge.fml.relauncher.Side;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler;
import io.netty.channel.SimpleChannelInboundHandler;

@ChannelHandler.Sharable
public class PacketHandler extends SimpleChannelInboundHandler<XUPacketBase>
{
    protected void channelRead0(final ChannelHandlerContext ctx, final XUPacketBase msg) throws Exception {
        final Side effectiveSide = FMLCommonHandler.instance().getEffectiveSide();
        LogHelper.oneTimeInfo("Handle Packet: " + msg.getClass().getName() + " : " + effectiveSide);
        msg.loadAdditonalData(Side.SERVER, ctx);
        Runnable runnableToSchedule = null;
        final EntityPlayer callback = msg.callback;
        try {
            runnableToSchedule = msg.doStuffServer();
        }
        catch (final Throwable throwable) {
            LogHelper.oneTimeInfo("Error Packet: " + msg.getClass().getName() + " : " + effectiveSide);
            if (callback != null) {
                NetworkHandler.sendCrash(throwable, callback);
            }
            throw Throwables.propagate(throwable);
        }
        if (runnableToSchedule != null) {
            LogHelper.oneTimeInfo("Scheduling Packet: " + msg.getClass().getName() + " : " + effectiveSide);
            if (callback == null) {
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(runnableToSchedule);
            }
            else {
                LogHelper.oneTimeInfo("Scheduling Callback Packet: " + msg.getClass().getName() + " : " + effectiveSide);
                final Runnable finalRunnableToSchedule = runnableToSchedule;
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a((Runnable)new Runnable() {
                    @Override
                    public void run() {
                        try {
                            finalRunnableToSchedule.run();
                        }
                        catch (final Throwable throwable) {
                            NetworkHandler.sendCrash(throwable, callback);
                            throw Throwables.propagate(throwable);
                        }
                    }
                });
            }
        }
    }
}
