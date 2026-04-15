// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import io.netty.channel.ChannelHandler;

@ChannelHandler.Sharable
@SideOnly(Side.CLIENT)
public class PacketHandlerClient extends PacketHandler
{
    @Override
    protected void channelRead0(final ChannelHandlerContext ctx, final XUPacketBase msg) throws Exception {
        final Side side = FMLCommonHandler.instance().getEffectiveSide();
        LogHelper.oneTimeInfo("Handle Packet: " + msg.getClass().getName() + " : " + side);
        msg.loadAdditonalData(side, ctx);
        if (side == Side.SERVER) {
            final Runnable runnableToSchedule = msg.doStuffServer();
            if (runnableToSchedule != null) {
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(runnableToSchedule);
            }
        }
        else {
            final Runnable runnable = msg.doStuffClient();
            if (runnable != null) {
                Minecraft.func_71410_x().func_152344_a(runnable);
            }
        }
    }
}
