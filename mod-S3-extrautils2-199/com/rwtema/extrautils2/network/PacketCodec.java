// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.network.INetHandler;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import com.rwtema.extrautils2.utils.LogHelper;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.FMLIndexedMessageToMessageCodec;

@ChannelHandler.Sharable
public class PacketCodec extends FMLIndexedMessageToMessageCodec<XUPacketBase>
{
    public static HashMap<String, Class<? extends XUPacketBase>> classes;
    
    public PacketCodec() {
        final ArrayList<String> t = new ArrayList<String>(PacketCodec.classes.keySet());
        Collections.sort(t);
        for (int i = 0; i < t.size(); ++i) {
            LogHelper.fine("Registering Packet class " + t.get(i) + " with discriminator: " + i, new Object[0]);
            this.addDiscriminator(i, (Class)PacketCodec.classes.get(t.get(i)));
        }
    }
    
    public static void addClass(final Class clazz) {
        PacketCodec.classes.put(clazz.getSimpleName(), clazz);
    }
    
    public void encodeInto(final ChannelHandlerContext ctx, final XUPacketBase msg, final ByteBuf target) throws Exception {
        LogHelper.oneTimeInfo("Encode Packet: " + msg.getClass().getName());
        final INetHandler netHandler = (INetHandler)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get();
        msg.data = target;
        msg.writeData();
        msg.data = null;
    }
    
    public void decodeInto(final ChannelHandlerContext ctx, final ByteBuf source, final XUPacketBase msg) {
        LogHelper.oneTimeInfo("Decode Packet: " + msg.getClass().getName());
        final INetHandler netHandler = (INetHandler)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get();
        final EntityPlayer player = ExtraUtils2.proxy.getPlayerFromNetHandler(netHandler);
        msg.data = source;
        if (PlayerHelper.isThisPlayerACheatyBastardOfCheatBastardness(player)) {
            msg.callback = player;
        }
        msg.readData(player);
        msg.data = null;
    }
    
    static {
        PacketCodec.classes = new HashMap<String, Class<? extends XUPacketBase>>();
    }
}
